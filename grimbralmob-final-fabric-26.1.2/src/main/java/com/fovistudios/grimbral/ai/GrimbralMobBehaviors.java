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
    private static final Map<UUID, Integer> DOOR_HITS = new HashMap<>();
    private static final Map<UUID, Integer> BLOOD_STACKS = new HashMap<>();
    private static final Map<UUID, Long> BLOOD_EXPIRY = new HashMap<>();
    private static final Map<UUID, Long> KNOCKDOWN_UNTIL = new HashMap<>();
    private static final Map<UUID, Float> LAST_RAGE_STAGE = new HashMap<>();

    private GrimbralMobBehaviors() {}

    public static void tickDesollado(ServerLevel level, PathfinderMob mob) {
        long tick = level.getGameTime();
        if (BLOOD_EXPIRY.getOrDefault(mob.getUUID(), 0L) < tick) {
            BLOOD_STACKS.remove(mob.getUUID());
        }

        // Rastro de brasas en bloques inflamables
        BlockPos feet = mob.blockPosition();
        BlockState below = level.getBlockState(feet.below());
        if (below.ignitedByLava() && level.getBlockState(feet).isAir()) {
            level.setBlockAndUpdate(feet, Blocks.FIRE.defaultBlockState());
        }

        // Romper puertas tras 4 golpes
        BlockPos front = feet.relative(mob.getDirection());
        if (level.getBlockState(front).getBlock() instanceof DoorBlock && tick % 15L == 0L) {
            int hits = DOOR_HITS.merge(mob.getUUID(), 1, Integer::sum);
            if (hits >= 4) {
                level.destroyBlock(front, true);
                DOOR_HITS.remove(mob.getUUID());
            }
        }

        // Salto de presa a 4-8 bloques
        LivingEntity target = mob.getTarget();
        if (target != null && mob.onGround() && tick % 40L == 0L) {
            double dist = mob.distanceTo(target);
            if (dist >= 4.0 && dist <= 8.0) {
                Vec3 dir = target.position().subtract(mob.position()).normalize();
                mob.setDeltaMovement(dir.x * 1.15, 0.55, dir.z * 1.15);
                mob.hurtMarked = true;
                if (target instanceof Player p) {
                    p.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 2));
                    KNOCKDOWN_UNTIL.put(p.getUUID(), tick + 40L);
                }
            }
        }
    }

    public static void onDesolladoHit(ServerLevel level, PathfinderMob mob, LivingEntity target) {
        long tick = level.getGameTime();
        int stacks = Math.min(3, BLOOD_STACKS.getOrDefault(mob.getUUID(), 0) + 1);
        BLOOD_STACKS.put(mob.getUUID(), stacks);
        BLOOD_EXPIRY.put(mob.getUUID(), tick + 100L);
        mob.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, stacks - 1));
    }

    public static void tickVigia(ServerLevel level, PathfinderMob mob) {
        int light = level.getMaxLocalRawBrightness(mob.blockPosition());
        boolean lit = light >= 12;
        mob.setInvisible(!lit);
        if (lit) {
            mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 30, 1, false, false));
        }

        // Apagaluces en radio de 8 bloques
        if (level.getGameTime() % 20L == 0L) {
            BlockPos center = mob.blockPosition();
            for (BlockPos p : BlockPos.betweenClosed(center.offset(-8, -3, -8), center.offset(8, 3, 8))) {
                BlockState s = level.getBlockState(p);
                if (s.is(Blocks.TORCH) || s.is(Blocks.WALL_TORCH) || s.is(Blocks.LANTERN)) {
                    level.destroyBlock(p, true);
                }
            }
        }

        // Si el jugador lo mira, retrocede en vez de congelarse
        List<Player> players = level.getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(14.0));
        for (Player player : players) {
            Vec3 toMob = mob.position().subtract(player.getEyePosition()).normalize();
            if (player.getLookAngle().dot(toMob) > 0.92) {
                Vec3 away = mob.position().subtract(player.position()).normalize();
                mob.getNavigation().moveTo(mob.getX() + away.x * 8.0, mob.getY(), mob.getZ() + away.z * 8.0, 1.35);
            }
        }

        // Huida si < 30% de vida
        if (mob.getHealth() < mob.getMaxHealth() * 0.30f && level.getGameTime() % 40L == 0L) {
            mob.heal(1.0f);
        }
    }

    public static void tickCampanero(ServerLevel level, PathfinderMob mob) {
        if (level.getGameTime() % 160L == 0L) {
            List<LivingEntity> nearby = level.getEntitiesOfClass(LivingEntity.class, mob.getBoundingBox().inflate(12.0), e -> e != mob);
            for (LivingEntity e : nearby) {
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, false, false));
            }
        }
    }

    public static float modifyIncomingDamage(ServerLevel level, PathfinderMob mob, LivingEntity attacker, float amount, boolean isDevorador, boolean isVigia) {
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
