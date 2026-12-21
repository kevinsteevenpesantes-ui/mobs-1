package com.fovistudios.grimbral.network;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
public final class GrimbralHorrorNetworking {
  public static void registerServer(){PayloadTypeRegistry.playS2C().register(HorrorCuePayload.ID,HorrorCuePayload.CODEC);}
  public static void sendCueNear(ServerWorld w,double x,double y,double z,double r,String cue,float i,int t){
    if(!GrimbralSpawnConfig.isHorrorCuesEnabled())return;
    HorrorCuePayload p=new HorrorCuePayload(cue,i,t); double r2=r*r;
    for(ServerPlayerEntity sp:w.getPlayers())if(sp.squaredDistanceTo(x,y,z)<=r2)ServerPlayNetworking.send(sp,p);
  }
}
