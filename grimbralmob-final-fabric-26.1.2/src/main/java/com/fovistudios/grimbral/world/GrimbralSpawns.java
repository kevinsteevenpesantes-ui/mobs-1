package com.fovistudios.grimbral.world;

import com.fovistudios.grimbral.ai.GrimbralAlertSystem;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class GrimbralSpawns {
    private static final Map<UUID, Long> LAST_SPAWN_TICK = new HashMap<>();
    private static final Map<Long, Integer> LAST_HORDE_NIGHT = new HashMap<>();

    private GrimbralSpawns() {}

    public static void register() {
    }

    public static void onServerTick(ServerLevel level) {
        if (level.isClientSide()) return;
        long gameTime = level.getGameTime();
        RandomSource random = level.getRandom();

        if (gameTime % 20L == 0L) {
            GrimbralAlertSystem.decayAll(gameTime);
        }

        int night = GrimbralAlertSystem.currentNight(level);
        long dimKey = level.dimension().hashCode();
        boolean isNight = level.isDarkOutside();

        if (isNight && night > 0 && night % 3 == 0 && LAST_HORDE_NIGHT.getOrDefault(dimKey, -1) != night) {
            for (ServerPlayer player : level.players()) {
                spawnHordeNear(level, player, night);
            }
            LAST_HORDE_NIGHT.put(dimKey, night);
        }

        if (gameTime % 100L != 0L) return;
        for (ServerPlayer player : level.players()) {
            long last = LAST_SPAWN_TICK.getOrDefault(player.getUUID(), -999999L);
            if (gameTime - last < 4200L) continue;

            BlockPos candidate = findRecurrentSpawnPos(level, player);
            if (candidate == null) continue;

            var noise = GrimbralAlertSystem.getNoise(player);
            float noiseBonus = noise == null ? 0f : Math.min(0.35f, noise.level() * 0.008f);
            float chance = (isNight ? 0.35f : 0.14f) + noiseBonus;

            if (random.nextFloat() <= chance) {
                EntityType<?> chosen = pickRecurrentMob(candidate, level);
                spawnScaled(level, chosen, candidate, EntitySpawnReason.NATURAL);
                if (random.nextFloat() < 0.45f) {
                    spawnScaled(level, GrimbralEntities.DESOLLADO, candidate.east(), EntitySpawnReason.NATURAL);
                }
                LAST_SPAWN_TICK.put(player.getUUID(), gameTime);
            }
        }
    }

    private static void spawnHordeNear(ServerLevel level, ServerPlayer player, int night) {
        BlockPos base = findRingPos(level, player.blockPosition(), 34, 52);
        if (base == null) return;

        RandomSource random = level.getRandom();
        spawnScaled(level, GrimbralEntities.DEVORADOR, base, EntitySpawnReason.EVENT);
        int runners = 3 + Math.min(6, night / 3);
        for (int i = 0; i < runners; i++) {
            BlockPos p = base.offset(random.nextInt(9) - 4, 0, random.nextInt(9) - 4);
            spawnScaled(level, GrimbralEntities.DESOLLADO, p, EntitySpawnReason.EVENT);
        }
    }

    private static void spawnScaled(ServerLevel level, EntityType<?> type, BlockPos pos, EntitySpawnReason reason) {
        Entity entity = type.spawn(level, pos, reason);
        if (entity instanceof PathfinderMob mob) {
            GrimbralAlertSystem.applyNightScaling(level, mob);
        }
    }

    private static BlockPos findRecurrentSpawnPos(ServerLevel level, ServerPlayer player) {
        BlockPos pos = findRingPos(level, player.blockPosition(), 20, 38);
        if (pos == null) return null;

        int skyLight = level.getBrightness(LightLayer.SKY, pos);
        int blockLight = level.getBrightness(LightLayer.BLOCK, pos);
        if (skyLight > 4 || blockLight > 2) return null;
        return pos;
    }

    private static BlockPos findRingPos(ServerLevel level, BlockPos origin, int minR, int maxR) {
        RandomSource random = level.getRandom();
        for (int attempt = 0; attempt < 12; attempt++) {
            double angle = random.nextDouble() * Math.PI * 2.0;
            int dist = minR + random.nextInt(Math.max(1, maxR - minR));
            int x = origin.getX() + (int) Math.round(Math.cos(angle) * dist);
            int z = origin.getZ() + (int) Math.round(Math.sin(angle) * dist);
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            BlockPos ground = new BlockPos(x, y - 1, z);
            BlockPos above = new BlockPos(x, y, z);
            if (level.getBlockState(ground).isSolid()
                    && level.getBlockState(above).isAir()
                    && !level.getBlockState(ground).is(Blocks.WATER)) {
                return above;
            }
        }
        return null;
    }

    private static EntityType<?> pickRecurrentMob(BlockPos pos, ServerLevel level) {
        if (pos.getY() < 40) {
            return level.getRandom().nextBoolean() ? GrimbralEntities.CAMPANERO_CIEGO : GrimbralEntities.VIGIA;
        }
        float r = level.getRandom().nextFloat();
        if (r < 0.35f) return GrimbralEntities.DESOLLADO;
        if (r < 0.65f) return GrimbralEntities.VIGIA;
        if (r < 0.88f) return GrimbralEntities.CAMPANERO_CIEGO;
        return GrimbralEntities.FERMENTADO;
    }
}
