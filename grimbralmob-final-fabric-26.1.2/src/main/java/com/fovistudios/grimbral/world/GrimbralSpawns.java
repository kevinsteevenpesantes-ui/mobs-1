package com.fovistudios.grimbral.world;

import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig.MobSpawnKey;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.entity.MobCategory;

public class GrimbralSpawns {
    public static void register() {
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld().and(ctx -> GrimbralSpawnConfig.isEnabled(MobSpawnKey.DEVORADOR)),
                MobCategory.MONSTER, GrimbralEntities.DEVORADOR, 55, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld().and(ctx -> GrimbralSpawnConfig.isEnabled(MobSpawnKey.DESOLLADO)),
                MobCategory.MONSTER, GrimbralEntities.DESOLLADO, 55, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld().and(ctx -> GrimbralSpawnConfig.isEnabled(MobSpawnKey.VIGIA)),
                MobCategory.MONSTER, GrimbralEntities.VIGIA, 60, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld().and(ctx -> GrimbralSpawnConfig.isEnabled(MobSpawnKey.CAMPANERO)),
                MobCategory.MONSTER, GrimbralEntities.CAMPANERO_CIEGO, 70, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld().and(ctx -> GrimbralSpawnConfig.isEnabled(MobSpawnKey.FERMENTADO)),
                MobCategory.MONSTER, GrimbralEntities.FERMENTADO, 50, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld().and(ctx -> GrimbralSpawnConfig.isEnabled(MobSpawnKey.ADOSADO)),
                MobCategory.MONSTER, GrimbralEntities.ADOSADO, 65, 1, 3
        );
    }
}
