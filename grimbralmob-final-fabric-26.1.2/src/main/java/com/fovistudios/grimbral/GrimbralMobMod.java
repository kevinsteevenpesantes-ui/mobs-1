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
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.block.ChestBlock;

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

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (world instanceof ServerLevel level && entity instanceof PathfinderMob mob
                    && entity.getType().builtInRegistryHolder().key().identifier().getNamespace().equals(MOD_ID)) {
                GrimbralAlertSystem.applyNightScaling(level, mob);
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerLevel level : server.getAllLevels()) {
                GrimbralSpawns.onServerTick(level);
                for (ServerPlayer player : level.players()) {
                    if (player.isSprinting()) {
                        GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_RUN * 0.1f, player.blockPosition());
                    }
                    if (!player.onGround() && player.getDeltaMovement().y > 0.05) {
                        GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_JUMP * 0.1f, player.blockPosition());
                    }
                }
            }
        });

        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (world instanceof ServerLevel serverLevel) {
                BlockPos pos = hitResult.getBlockPos();
                if (serverLevel.getBlockState(pos).getBlock() instanceof ChestBlock) {
                    GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_CHEST, pos);
                    GrimbralAlertSystem.addSoundSource(pos, GrimbralAlertSystem.NOISE_CHEST, serverLevel.getGameTime());
                }
            }
            return InteractionResult.PASS;
        });

        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world instanceof ServerLevel serverLevel) {
                GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_BREAK, pos);
                GrimbralAlertSystem.addSoundSource(pos, GrimbralAlertSystem.NOISE_BREAK, serverLevel.getGameTime());
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((LivingEntity entity, DamageSource source) -> {
            if (!(entity instanceof ServerPlayer deadPlayer)) return;
            if (!(deadPlayer.level() instanceof ServerLevel level)) return;
            Entity attacker = source.getEntity();
            if (attacker == null) return;

            EntityType<?> type = attacker.getType();
            if (!type.builtInRegistryHolder().key().identifier().getNamespace().equals(MOD_ID)) return;

            Entity spawned = type.spawn(level, deadPlayer.blockPosition(), EntitySpawnReason.MOB_SUMMONED);
            if (spawned instanceof PathfinderMob mob) {
                GrimbralAlertSystem.applyNightScaling(level, mob);
            }
        });
    }
}
