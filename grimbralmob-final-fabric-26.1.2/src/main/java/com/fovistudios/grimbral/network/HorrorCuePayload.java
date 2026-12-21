package com.fovistudios.grimbral.network;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
public record HorrorCuePayload(String cue, float intensity, int durationTicks) implements CustomPayload {
  public static final Id<HorrorCuePayload> ID = new Id<>(Identifier.of("grimbralmob","horror_cue"));
  public static final PacketCodec<PacketByteBuf,HorrorCuePayload> CODEC = PacketCodec.of((v,b)->{b.writeString(v.cue);b.writeFloat(v.intensity);b.writeVarInt(v.durationTicks);},b->new HorrorCuePayload(b.readString(),b.readFloat(),b.readVarInt()));
  @Override public Id<? extends CustomPayload> getId(){return ID;}
}
