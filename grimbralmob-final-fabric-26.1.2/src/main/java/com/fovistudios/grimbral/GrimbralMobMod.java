package com.fovistudios.grimbral;

import com.fovistudios.grimbral.ai.GrimbralAlertSystem;
import com.fovistudios.grimbral.command.GrimbralMobCommand;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import com.fovistudios.grimbral.world.GrimbralSpawns;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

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

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerLevel level : server.getAllLevels()) {
                GrimbralSpawns.onServerTick(level);
                for (ServerPlayer player : level.players()) {
                    if (player.isSprinting()) {
                        GrimbralAlertSystem.addNoise(player, 0.5f, player.blockPosition());
                    }
                    if (!player.onGround() && player.getDeltaMovement().y > 0.05) {
                        GrimbralAlertSystem.addNoise(player, 0.4f, player.blockPosition());
                    }
                }
            }
        });

        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world instanceof ServerLevel) {
                GrimbralAlertSystem.addNoise(player, 10f, pos);
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((LivingEntity entity, DamageSource source) -> {
            if (!(entity instanceof ServerPlayer deadPlayer)) return;
            if (!(deadPlayer.level() instanceof ServerLevel level)) return;
            Entity attacker = source.getEntity();
            if (attacker == null) return;

            EntityType<?> type = attacker.getType();
            if (!type.builtInRegistryHolder().key().location().getNamespace().equals(MOD_ID)) return;

            type.spawn(level, deadPlayer.blockPosition(), EntitySpawnReason.MOB_SUMMONED);
        });
    }
}
