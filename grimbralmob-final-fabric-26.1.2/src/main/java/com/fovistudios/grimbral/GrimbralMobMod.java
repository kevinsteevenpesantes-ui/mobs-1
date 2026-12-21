package com.fovistudios.grimbral;

import com.fovistudios.grimbral.command.GrimbralMobCommand;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import com.fovistudios.grimbral.world.GrimbralSpawns;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public class GrimbralMobMod implements ModInitializer {
    public static final String MOD_ID = "grimbralmob";

    @Override
    public void onInitialize() {
        GrimbralSpawnConfig.load();
        GrimbralHorrorNetworking.initServer();
        GrimbralEntities.registerAll();
        GrimbralSpawns.register();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                GrimbralMobCommand.register(dispatcher));
    }
}
