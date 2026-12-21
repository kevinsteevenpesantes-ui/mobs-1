package com.fovistudios.grimbral.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public class GrimbralHorrorNetworking {
    public static void initServer() {
        PayloadTypeRegistry.clientboundPlay().register(HorrorCuePayload.ID, HorrorCuePayload.CODEC);
    }

    public static void sendCueNear(ServerLevel level, double x, double y, double z, double radius, String cue, float intensity, int durationTicks) {
        double r2 = radius * radius;
        HorrorCuePayload payload = new HorrorCuePayload(cue, intensity, durationTicks);
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(x, y, z) <= r2) {
                ServerPlayNetworking.send(player, payload);
            }
        }
    }
}
