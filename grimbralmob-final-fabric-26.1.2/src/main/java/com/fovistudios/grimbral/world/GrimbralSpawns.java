package com.fovistudios.grimbral.world;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig.MobSpawnKey;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.fabricmc.fabric.api.biome.v1.*;
import net.minecraft.entity.SpawnGroup;
public final class GrimbralSpawns {
  public static void register(){
    BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(c->GrimbralSpawnConfig.isEnabled(MobSpawnKey.DEVORADOR)),SpawnGroup.MONSTER,GrimbralEntities.DEVORADOR,55,1,2);
    BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(c->GrimbralSpawnConfig.isEnabled(MobSpawnKey.DESOLLADO)),SpawnGroup.MONSTER,GrimbralEntities.DESOLLADO,55,1,2);
    BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(c->GrimbralSpawnConfig.isEnabled(MobSpawnKey.VIGIA)),SpawnGroup.MONSTER,GrimbralEntities.VIGIA,60,1,2);
    BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(c->GrimbralSpawnConfig.isEnabled(MobSpawnKey.CAMPANERO)),SpawnGroup.MONSTER,GrimbralEntities.CAMPANERO_CIEGO,70,1,2);
    BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(c->GrimbralSpawnConfig.isEnabled(MobSpawnKey.FERMENTADO)),SpawnGroup.MONSTER,GrimbralEntities.FERMENTADO,45,1,1);
  }
}
