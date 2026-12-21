package com.fovistudios.grimbral.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record HorrorCuePayload(String cue, float intensity, int durationTicks) implements CustomPacketPayload {
    public static final Type<HorrorCuePayload> ID = new Type<>(Identifier.fromNamespaceAndPath("grimbralmob", "horror_cue"));

    public static final StreamCodec<FriendlyByteBuf, HorrorCuePayload> CODEC = StreamCodec.of(
            (buf, value) -> {
                buf.writeUtf(value.cue);
                buf.writeFloat(value.intensity);
                buf.writeVarInt(value.durationTicks);
            },
            buf -> new HorrorCuePayload(buf.readUtf(), buf.readFloat(), buf.readVarInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
