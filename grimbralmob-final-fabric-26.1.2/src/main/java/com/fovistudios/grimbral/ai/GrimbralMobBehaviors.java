package com.fovistudios.grimbral.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class GrimbralMobBehaviors {
    public record GrabState(UUID playerId, int ticksRemaining, boolean hitInHead) {}

    private static final Map<UUID, Integer> DOOR_HITS = new HashMap<>();
    private static final Map<UUID, Integer> BLOOD_STACKS = new HashMap<>();
    private static final Map<UUID, Long> BLOOD_EXPIRY = new HashMap<>();
    private static final Map<UUID, Long> KNOCKDOWN_UNTIL = new HashMap<>();
    private static final Map<UUID, Float> LAST_RAGE_STAGE = new HashMap<>();
    private static final Map<UUID, Integer> CHARGE_TICKS = new HashMap<>();
    private static final Map<UUID, Vec3> CHARGE_DIR = new HashMap<>();
    private static final Map<UUID, Integer> STUN_TICKS = new HashMap<>();
    private static final Map<UUID, GrabState> ACTIVE_GRABS = new HashMap<>();

    private GrimbralMobBehaviors() {}

    public static void tickDesollado(ServerLevel level, PathfinderMob mob) {
        long tick = level.getGameTime();
        GrimbralAlertSystem.tickMobState(level, mob, 16.0);

        if (BLOOD_EXPIRY.getOrDefault(mob.getUUID(), 0L) < tick) {
            BLOOD_STACKS.remove(mob.getUUID());
        }

        BlockPos feet = mob.blockPosition();
        BlockState below = level.getBlockState(feet.below());
        if (below.ignitedByLava() && level.getBlockState(feet).isAir() && !mob.isInWater()) {
            level.setBlockAndUpdate(feet, Blocks.FIRE.defaultBlockState());
        }

        BlockPos front = feet.relative(mob.getDirection());
        if (level.getBlockState(front).getBlock() instanceof DoorBlock && tick % 15L == 0L) {
            int hits = DOOR_HITS.merge(mob.getUUID(), 1, Integer::sum);
            if (hits >= 4) {
                level.destroyBlock(front, true);
                DOOR_HITS.remove(mob.getUUID());
            }
        }

        LivingEntity target = mob.getTarget();
        if (target != null && target.isAlive()) {
            if (tick % 40L == 0L) {
                GrimbralAlertSystem.broadcastRoleAlert(level, mob, target, 25.0);
            }
            double dist = mob.distanceTo(target);
            if (mob.onGround() && dist >= 4.0 && dist <= 8.0 && tick % 50L == 0L) {
                Vec3 dir = target.position().subtract(mob.position()).normalize();
                mob.setDeltaMovement(dir.x * 1.15, 0.55, dir.z * 1.15);
                mob.hurtMarked = true;
                target.hurtServer(level, level.damageSources().mobAttack(mob), 6.0f); // 3 corazones
                if (target instanceof Player p) {
                    p.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 2));
                    KNOCKDOWN_UNTIL.put(p.getUUID(), tick + 40L);
                }
            }
        }
    }

    public static void onDesolladoHit(ServerLevel level, PathfinderMob mob) {
        long tick = level.getGameTime();
        int stacks = Math.min(3, BLOOD_STACKS.getOrDefault(mob.getUUID(), 0) + 1);
        BLOOD_STACKS.put(mob.getUUID(), stacks);
        BLOOD_EXPIRY.put(mob.getUUID(), tick + 100L); // 5 s
        mob.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, stacks - 1));
    }

    public static void tickVigia(ServerLevel level, PathfinderMob mob) {
        GrimbralAlertSystem.tickMobState(level, mob, 14.0);
        int light = level.getMaxLocalRawBrightness(mob.blockPosition());
        boolean lit = light >= 12;
        mob.setInvisible(!lit);
        if (lit) {
            mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 30, 1, false, false));
        }

        if (level.getGameTime() % 20L == 0L) {
            BlockPos center = mob.blockPosition();
            for (BlockPos p : BlockPos.betweenClosed(center.offset(-8, -3, -8), center.offset(8, 3, 8))) {
                BlockState s = level.getBlockState(p);
                if (s.is(Blocks.TORCH) || s.is(Blocks.WALL_TORCH) || s.is(Blocks.LANTERN)) {
                    level.destroyBlock(p, true);
                }
            }
        }

        LivingEntity target = mob.getTarget();
        if (target != null && mob.distanceTo(target) < 10.0 && !lit) {
            mob.addEffect(new MobEffectInstance(MobEffects.SPEED, 20, 2, false, false));
        }

        List<Player> players = level.getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(14.0));
        for (Player player : players) {
            Vec3 toMob = mob.position().subtract(player.getEyePosition()).normalize();
            if (player.getLookAngle().dot(toMob) > 0.92) {
                Vec3 away = mob.position().subtract(player.position()).normalize();
                mob.getNavigation().moveTo(mob.getX() + away.x * 8.0, mob.getY(), mob.getZ() + away.z * 8.0, 1.35);
            }
        }

        if (mob.getHealth() < mob.getMaxHealth() * 0.30f && level.getGameTime() % 40L == 0L) {
            mob.heal(1.0f);
        }
    }

    public static void tickCampanero(ServerLevel level, PathfinderMob mob) {
        GrimbralAlertSystem.tickMobState(level, mob, 20.0);

        if (level.getGameTime() % 160L == 0L) { // 8 s
            List<LivingEntity> nearby = level.getEntitiesOfClass(LivingEntity.class, mob.getBoundingBox().inflate(12.0), e -> e != mob);
            for (LivingEntity e : nearby) {
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, false, false));
            }
        }

        // Detección de cofres a 30 bloques y agachado a 3 bloques
        for (Player player : level.players()) {
            double dist = mob.distanceTo(player);
            if (player.isShiftKeyDown() && dist > 3.0) continue;
            var noise = GrimbralAlertSystem.getNoise(player);
            if (noise != null && dist <= 30.0) {
                mob.getNavigation().moveTo(noise.lastPos().getX(), noise.lastPos().getY(), noise.lastPos().getZ(), 1.15);
            }
        }

        // Agarre mortal (3 s = 60 ticks, 8 corazones/s = 16 dmg/s)
        GrabState grab = ACTIVE_GRABS.get(mob.getUUID());
        if (grab != null) {
            if (grab.hitInHead()) {
                ACTIVE_GRABS.remove(mob.getUUID());
                STUN_TICKS.put(mob.getUUID(), 40);
                return;
            }
            Player victim = level.getPlayerByUUID(grab.playerId());
            if (victim == null || !victim.isAlive()) {
                ACTIVE_GRABS.remove(mob.getUUID());
                return;
            }
            victim.teleportTo(mob.getX() + mob.getLookAngle().x * 0.9, mob.getY(), mob.getZ() + mob.getLookAngle().z * 0.9);
            victim.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 10, 10, false, false));
            if (grab.ticksRemaining() % 20 == 0) {
                victim.hurtServer(level, level.damageSources().mobAttack(mob), 16.0f);
            }
            int next = grab.ticksRemaining() - 1;
            if (next <= 0) {
                ACTIVE_GRABS.remove(mob.getUUID());
            } else {
                ACTIVE_GRABS.put(mob.getUUID(), new GrabState(grab.playerId(), next, false));
            }
            return;
        }

        LivingEntity target = mob.getTarget();
        if (target instanceof Player player && mob.distanceTo(player) < 1.8) {
            Vec3 toMob = mob.position().subtract(player.position()).normalize();
            if (player.getLookAngle().dot(toMob) < -0.35 && STUN_TICKS.getOrDefault(mob.getUUID(), 0) <= 0) {
                ACTIVE_GRABS.put(mob.getUUID(), new GrabState(player.getUUID(), 60, false));
            }
        }
    }

    public static void tickDevorador(ServerLevel level, PathfinderMob mob) {
        GrimbralAlertSystem.tickMobState(level, mob, 18.0);
        int stun = STUN_TICKS.getOrDefault(mob.getUUID(), 0);
        if (stun > 0) {
            STUN_TICKS.put(mob.getUUID(), stun - 1);
            mob.getNavigation().stop();
            return;
        }

        int charge = CHARGE_TICKS.getOrDefault(mob.getUUID(), 0);
        if (charge > 0) {
            Vec3 dir = CHARGE_DIR.get(mob.getUUID());
            mob.setDeltaMovement(dir.x * 1.35, mob.getDeltaMovement().y, dir.z * 1.35);
            mob.hurtMarked = true;

            BlockPos front = mob.blockPosition().relative(mob.getDirection());
            BlockState state = level.getBlockState(front);
            if (!state.isAir() && state.getDestroySpeed(level, front) >= 0f && state.getDestroySpeed(level, front) < 1.0f) {
                level.destroyBlock(front, true);
            } else if (!state.isAir() && state.isSolid()) {
                CHARGE_TICKS.remove(mob.getUUID());
                STUN_TICKS.put(mob.getUUID(), 60); // 3 s aturdido
                return;
            }
            CHARGE_TICKS.put(mob.getUUID(), charge - 1);
            return;
        }

        LivingEntity target = mob.getTarget();
        if (target != null && target.isAlive()) {
            double dist = mob.distanceTo(target);
            if (dist >= 8.0 && dist <= 14.0 && level.getGameTime() % 80L == 0L) {
                Vec3 dir = target.position().subtract(mob.position()).normalize();
                CHARGE_DIR.put(mob.getUUID(), new Vec3(dir.x, 0, dir.z).normalize());
                CHARGE_TICKS.put(mob.getUUID(), 20);
            } else if (dist <= 7.0 && level.getGameTime() % 120L == 0L) {
                // Boca del vientre: arrastra 3 bloques y muerde por 6 corazones (12 dmg)
                Vec3 pull = mob.position().subtract(target.position()).normalize().scale(1.1);
                target.push(pull.x, 0.15, pull.z);
                target.hurtServer(level, level.damageSources().mobAttack(mob), 12.0f);
            }
        }
    }

    public static void notifyHeadHit(UUID mobId) {
        GrabState grab = ACTIVE_GRABS.get(mobId);
        if (grab != null) {
            ACTIVE_GRABS.put(mobId, new GrabState(grab.playerId(), grab.ticksRemaining(), true));
        }
    }

    public static float modifyIncomingDamage(ServerLevel level, PathfinderMob mob, LivingEntity attacker, float amount, boolean isDevorador, boolean isVigia, boolean isCampanero) {
        long tick = level.getGameTime();
        if (attacker != null && KNOCKDOWN_UNTIL.getOrDefault(attacker.getUUID(), 0L) >= tick) {
            KNOCKDOWN_UNTIL.remove(attacker.getUUID());
            amount *= 2.0f;
        }
        if (attacker == null) return amount;

        Vec3 toAttacker = attacker.position().subtract(mob.position()).normalize();
        double dot = mob.getLookAngle().dot(toAttacker);
        boolean fromBehind = dot < -0.35;

        if (isVigia && fromBehind) {
            attacker.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0));
            return amount * 2.0f;
        }
        if (isCampanero && fromBehind) {
            return amount * 1.6f;
        }
        if (isDevorador) {
            float stage = mob.getHealth() / Math.max(1f, mob.getMaxHealth());
            float prev = LAST_RAGE_STAGE.getOrDefault(mob.getUUID(), 1.0f);
            if (prev - stage >= 0.25f) {
                LAST_RAGE_STAGE.put(mob.getUUID(), stage);
                mob.addEffect(new MobEffectInstance(MobEffects.SPEED, 120, 1));
                for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, mob.getBoundingBox().inflate(6.0), x -> x != mob)) {
                    Vec3 push = e.position().subtract(mob.position()).normalize().scale(1.2);
                    e.push(push.x, 0.45, push.z);
                    e.hurtServer(level, level.damageSources().mobAttack(mob), 6.0f);
                }
            }
            return fromBehind ? amount * 2.0f : amount * 0.2f;
        }
        return amount;
    }
}
