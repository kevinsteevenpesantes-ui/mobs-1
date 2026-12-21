package com.fovistudios.grimbral;
import com.fovistudios.grimbral.command.GrimbralMobCommand;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import com.fovistudios.grimbral.world.GrimbralSpawns;
import net.fabricmc.api.ModInitializer;
public class GrimbralMobMod implements ModInitializer {
  @Override public void onInitialize(){
    GrimbralSpawnConfig.load();
    GrimbralHorrorNetworking.registerServer();
    GrimbralEntities.register();
    GrimbralSpawns.register();
    GrimbralMobCommand.register();
  }
}
