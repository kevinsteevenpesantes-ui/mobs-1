package com.fovistudios.grimbral.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class GrimbralAlertSystem {
    public enum AlertState { PATROL, SUSPECT, HUNT, FRENZY }
    public enum Role { FLANKER, BACKSTABBER, LISTENER, BRUTE }

    public static final float NOISE_RUN = 8f;
    public static final float NOISE_JUMP = 6f;
    public static final float NOISE_BREAK = 10f;
    public static final float NOISE_CHEST = 12f;
    public static final float NOISE_SHOOT = 15f;
    public static final float NOISE_EXPLOSION = 40f;

    public record PlayerNoise(float level, BlockPos lastPos, long lastTick) {}
    public record MobMemory(AlertState state, Vec3 lastTrailPos, long lastSeenTick, long stateUntilTick) {}

    private static final Map<UUID, PlayerNoise> NOISE_BY_PLAYER = new HashMap<>();
    private static final Map<UUID, MobMemory> MOB_MEMORY = new HashMap<>();

    private GrimbralAlertSystem() {}

    public static void addNoise(Player player, float baseAmount, BlockPos pos) {
        if (player.level().isClientSide()) return;
        float amount = player.isShiftKeyDown() ? baseAmount * 0.5f : baseAmount;
        long tick = player.level().getGameTime();
        PlayerNoise prev = NOISE_BY_PLAYER.get(player.getUUID());
        float decayed = prev == null ? 0f : Math.max(0f, prev.level() - (tick - prev.lastTick()) * 0.45f);
        NOISE_BY_PLAYER.put(player.getUUID(), new PlayerNoise(Math.min(100f, decayed + amount), pos.immutable(), tick));
    }

    public static void addSoundPoint(ServerLevel level, BlockPos pos, float amount) {
        for (Player p : level.players()) {
            if (p.blockPosition().distSqr(pos) <= 32 * 32) {
                addNoise(p, amount, pos);
            }
        }
    }

    public static PlayerNoise getNoise(Player player) {
        PlayerNoise prev = NOISE_BY_PLAYER.get(player.getUUID());
        if (prev == null) return null;
        long tick = player.level().getGameTime();
        float current = Math.max(0f, prev.level() - (tick - prev.lastTick()) * 0.45f);
        return current <= 0.05f ? null : new PlayerNoise(current, prev.lastPos(), prev.lastTick());
    }

    public static void decayAll(long currentTick) {
        NOISE_BY_PLAYER.entrySet().removeIf(e ->
                Math.max(0f, e.getValue().level() - (currentTick - e.getValue().lastTick()) * 0.45f) <= 0.05f);
    }

    public static MobMemory getOrCreateMemory(PathfinderMob mob) {
        long tick = mob.level().getGameTime();
        return MOB_MEMORY.computeIfAbsent(mob.getUUID(),
                id -> new MobMemory(AlertState.PATROL, mob.position(), tick, tick));
    }

    public static void updateMobState(PathfinderMob mob, LivingEntity target, double hearRange) {
        if (!(mob.level() instanceof ServerLevel level)) return;
        long tick = level.getGameTime();
        MobMemory mem = getOrCreateMemory(mob);

        if (target != null && target.isAlive() && mob.hasLineOfSight(target)) {
            AlertState next = mob.getHealth() < mob.getMaxHealth() * 0.5f ? AlertState.FRENZY : AlertState.HUNT;
            MOB_MEMORY.put(mob.getUUID(), new MobMemory(next, target.position(), tick, tick + 300L));
            mob.getNavigation().moveTo(target, next == AlertState.FRENZY ? 1.45D : 1.25D);
            return;
        }

        // Escucha de ruido / objetos / cofres
        for (Player player : level.players()) {
            PlayerNoise noise = getNoise(player);
            if (noise == null) continue;
            double effectiveRange = hearRange * (1.0 + noise.level() * 0.06);
            if (mob.blockPosition().distSqr(noise.lastPos()) <= effectiveRange * effectiveRange) {
                MOB_MEMORY.put(mob.getUUID(), new MobMemory(AlertState.SUSPECT, Vec3.atCenterOf(noise.lastPos()), mem.lastSeenTick(), tick + 200L));
                mob.getNavigation().moveTo(noise.lastPos().getX(), noise.lastPos().getY(), noise.lastPos().getZ(), 1.05D);
                return;
            }
        }

        // Pérdida de rastro tras 15 s (300 ticks) -> sospecha hacia última posición
        if ((mem.state() == AlertState.HUNT || mem.state() == AlertState.FRENZY) && tick - mem.lastSeenTick() >= 300L) {
            MOB_MEMORY.put(mob.getUUID(), new MobMemory(AlertState.SUSPECT, mem.lastTrailPos(), mem.lastSeenTick(), tick + 240L));
            mob.getNavigation().moveTo(mem.lastTrailPos().x, mem.lastTrailPos().y, mem.lastTrailPos().z, 1.0D);
        } else if (mem.state() == AlertState.SUSPECT && tick > mem.stateUntilTick()) {
            MOB_MEMORY.put(mob.getUUID(), new MobMemory(AlertState.PATROL, mem.lastTrailPos(), mem.lastSeenTick(), tick));
        }
    }

    public static void broadcastRoleAlert(ServerLevel level, PathfinderMob source, LivingEntity target, double radius) {
        List<PathfinderMob> allies = level.getEntitiesOfClass(
                PathfinderMob.class,
                source.getBoundingBox().inflate(radius),
                m -> m.isAlive() && m != source && m.getType().builtInRegistryHolder().key().location().getNamespace().equals("grimbralmob")
        );
        int flankIndex = 0;
        for (PathfinderMob ally : allies) {
            String path = ally.getType().builtInRegistryHolder().key().location().getPath();
            ally.setTarget(target);
            if (path.contains("desollado")) {
                double angle = (flankIndex++ % 2 == 0 ? 1 : -1) * (Math.PI / 3.0);
                Vec3 offset = target.position().subtract(ally.position()).normalize().yRot((float) angle).scale(5.0);
                ally.getNavigation().moveTo(target.getX() + offset.x, target.getY(), target.getZ() + offset.z, 1.35D);
            } else if (path.contains("vigia")) {
                Vec3 behind = target.position().subtract(target.getLookAngle().scale(4.0));
                ally.getNavigation().moveTo(behind.x, behind.y, behind.z, 1.3D);
            } else if (path.contains("campanero")) {
                ally.getNavigation().stop();
            } else {
                ally.getNavigation().moveTo(target, 1.15D);
            }
        }
    }

    public static int currentNight(ServerLevel level) {
        return (int) Math.max(0L, level.getDayTime() / 24000L);
    }

    public static float nightHpMultiplier(ServerLevel level) {
        return 1.0f + 0.10f * currentNight(level);
    }

    public static double nightSpeedMultiplier(ServerLevel level) {
        return Math.min(1.85, 1.0 + 0.05 * currentNight(level));
    }
}
