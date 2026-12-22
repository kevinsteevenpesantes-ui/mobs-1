package com.fovistudios.grimbral.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class GrimbralAlertSystem {
    public enum AlertState { PATROL, SUSPECT, HUNT, FRENZY }

    public record PlayerNoise(float level, BlockPos lastPos, long lastTick) {}
    public record MobAlertState(AlertState state, BlockPos lastKnownPos, long lastSeenTick) {}
    public record SoundSource(BlockPos pos, float level, long tick) {}

    public static final float NOISE_RUN = 8f;
    public static final float NOISE_JUMP = 6f;
    public static final float NOISE_BREAK = 10f;
    public static final float NOISE_CHEST = 12f;
    public static final float NOISE_SHOT = 15f;
    public static final float NOISE_EXPLOSION = 40f;

    private static final Map<UUID, PlayerNoise> NOISE_BY_PLAYER = new HashMap<>();
    private static final Map<UUID, MobAlertState> MOB_STATES = new HashMap<>();
    private static final Map<Long, SoundSource> SOUND_SOURCES = new HashMap<>();
    private static long soundSeq = 0L;

    private GrimbralAlertSystem() {}

    public static void addNoise(Player player, float baseAmount, BlockPos pos) {
        if (player.level().isClientSide()) return;
        float amount = player.isShiftKeyDown() ? baseAmount * 0.5f : baseAmount;
        long tick = player.level().getGameTime();
        PlayerNoise prev = NOISE_BY_PLAYER.get(player.getUUID());
        float decayed = prev == null ? 0f : Math.max(0f, prev.level() - (tick - prev.lastTick()) * 0.4f);
        NOISE_BY_PLAYER.put(player.getUUID(), new PlayerNoise(Math.min(120f, decayed + amount), pos.immutable(), tick));
    }

    public static PlayerNoise getNoise(Player player) {
        PlayerNoise prev = NOISE_BY_PLAYER.get(player.getUUID());
        if (prev == null) return null;
        long tick = player.level().getGameTime();
        float current = Math.max(0f, prev.level() - (tick - prev.lastTick()) * 0.4f);
        return current <= 0.05f ? null : new PlayerNoise(current, prev.lastPos(), prev.lastTick());
    }

    public static void decayAll(long currentTick) {
        NOISE_BY_PLAYER.entrySet().removeIf(e ->
                Math.max(0f, e.getValue().level() - (currentTick - e.getValue().lastTick()) * 0.4f) <= 0.05f);
        SOUND_SOURCES.entrySet().removeIf(e -> currentTick - e.getValue().tick() > 240L);
    }

    public static void addSoundSource(BlockPos pos, float level, long tick) {
        SOUND_SOURCES.put(++soundSeq, new SoundSource(pos.immutable(), level, tick));
        if (SOUND_SOURCES.size() > 128) {
            long cutoff = tick - 400L;
            SOUND_SOURCES.entrySet().removeIf(e -> e.getValue().tick() < cutoff);
        }
    }

    public static SoundSource findNearestSound(BlockPos origin, double radius, long currentTick) {
        SoundSource best = null;
        double bestDistSq = radius * radius;
        for (SoundSource s : SOUND_SOURCES.values()) {
            if (currentTick - s.tick() > 240L) continue;
            double dSq = origin.distSqr(s.pos());
            if (dSq <= bestDistSq) {
                bestDistSq = dSq;
                best = s;
            }
        }
        return best;
    }

    public static void tickMobState(ServerLevel level, PathfinderMob mob, double baseHearing) {
        long tick = level.getGameTime();
        MobAlertState current = MOB_STATES.getOrDefault(mob.getUUID(), new MobAlertState(AlertState.PATROL, mob.blockPosition(), tick));
        LivingEntity target = mob.getTarget();

        if (target != null && target.isAlive() && mob.hasLineOfSight(target)) {
            AlertState next = mob.getHealth() < mob.getMaxHealth() * 0.5f ? AlertState.FRENZY : AlertState.HUNT;
            current = new MobAlertState(next, target.blockPosition(), tick);
            MOB_STATES.put(mob.getUUID(), current);
            return;
        }

        if (current.state() == AlertState.HUNT || current.state() == AlertState.FRENZY) {
            if (tick - current.lastSeenTick() >= 300L) {
                current = new MobAlertState(AlertState.SUSPECT, current.lastKnownPos(), tick);
                MOB_STATES.put(mob.getUUID(), current);
                mob.getNavigation().moveTo(current.lastKnownPos().getX(), current.lastKnownPos().getY(), current.lastKnownPos().getZ(), 1.0);
            }
            return;
        }

        Player closestLoudPlayer = null;
        double bestDist = Double.MAX_VALUE;
        for (Player player : level.players()) {
            PlayerNoise noise = getNoise(player);
            if (noise == null) continue;
            double radius = baseHearing * (1.0 + noise.level() * 0.08);
            double dist = mob.distanceToSqr(noise.lastPos().getX(), noise.lastPos().getY(), noise.lastPos().getZ());
            if (dist <= radius * radius && dist < bestDist) {
                bestDist = dist;
                closestLoudPlayer = player;
            }
        }

        if (closestLoudPlayer != null) {
            PlayerNoise noise = getNoise(closestLoudPlayer);
            current = new MobAlertState(AlertState.SUSPECT, noise.lastPos(), tick);
            MOB_STATES.put(mob.getUUID(), current);
            mob.getNavigation().moveTo(noise.lastPos().getX(), noise.lastPos().getY(), noise.lastPos().getZ(), 1.05);
        } else if (current.state() == AlertState.SUSPECT && mob.getNavigation().isDone()) {
            MOB_STATES.put(mob.getUUID(), new MobAlertState(AlertState.PATROL, mob.blockPosition(), tick));
        }
    }

    public static void broadcastRoleAlert(ServerLevel level, PathfinderMob source, LivingEntity target, double radius) {
        List<PathfinderMob> allies = level.getEntitiesOfClass(
                PathfinderMob.class,
                source.getBoundingBox().inflate(radius),
                m -> m.isAlive() && m != source && m.getType().builtInRegistryHolder().key().identifier().getNamespace().equals("grimbralmob")
        );
        for (int i = 0; i < allies.size(); i++) {
            PathfinderMob ally = allies.get(i);
            ally.setTarget(target);
            String path = ally.getType().builtInRegistryHolder().key().identifier().getPath();
            double angle = (i % 2 == 0 ? 1 : -1) * (Math.PI / 3.0);
            double ox = target.getX() + Math.cos(angle) * 3.0;
            double oz = target.getZ() + Math.sin(angle) * 3.0;

            if (path.contains("desollado")) {
                ally.getNavigation().moveTo(ox, target.getY(), oz, 1.35);
            } else if (path.contains("vigia")) {
                double bx = target.getX() - target.getLookAngle().x * 4.0;
                double bz = target.getZ() - target.getLookAngle().z * 4.0;
                ally.getNavigation().moveTo(bx, target.getY(), bz, 1.3);
            } else if (path.contains("campanero")) {
                ally.getNavigation().stop();
            } else {
                ally.getNavigation().moveTo(target, 1.2);
            }
        }
    }

    public static int currentNight(ServerLevel level) {
        return (int) Math.max(0L, level.getGameTime() / 24000L);
    }

    public static void applyNightScaling(ServerLevel level, PathfinderMob mob) {
        int nights = currentNight(level);
        if (nights <= 0) return;
        float hpMult = 1.0f + Math.min(2.0f, nights * 0.10f);
        double speedMult = 1.0 + Math.min(0.20, nights * 0.02);
        var maxHp = mob.getAttribute(Attributes.MAX_HEALTH);
        if (maxHp != null) {
            maxHp.setBaseValue(maxHp.getBaseValue() * hpMult);
            mob.setHealth(mob.getMaxHealth());
        }
        var speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) {
            speed.setBaseValue(Math.min(0.36, speed.getBaseValue() * speedMult));
        }
    }
}
