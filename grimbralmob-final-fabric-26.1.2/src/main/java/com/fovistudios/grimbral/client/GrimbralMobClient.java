package com.fovistudios.grimbral.client;
import com.fovistudios.grimbral.network.HorrorCuePayload;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.entity.effect.*;
public class GrimbralMobClient implements ClientModInitializer {
  private static int shakeTicks = 0;
  private static float shakeAmp = 0.0f, prevYaw = 0.0f, prevPitch = 0.0f;
  @Override public void onInitializeClient() {
    EntityRendererRegistry.register(GrimbralEntities.DEVORADOR, ZombieEntityRenderer::new);
    EntityRendererRegistry.register(GrimbralEntities.DESOLLADO, ZombieEntityRenderer::new);
    EntityRendererRegistry.register(GrimbralEntities.VIGIA, ZombieEntityRenderer::new);
    EntityRendererRegistry.register(GrimbralEntities.CAMPANERO_CIEGO, ZombieEntityRenderer::new);
    EntityRendererRegistry.register(GrimbralEntities.FERMENTADO, ZombieEntityRenderer::new);
    EntityRendererRegistry.register(GrimbralEntities.REY_RATA, ZombieEntityRenderer::new);
    EntityRendererRegistry.register(GrimbralEntities.ADOSADO, ZombieEntityRenderer::new);
    ClientPlayNetworking.registerGlobalReceiver(HorrorCuePayload.ID, (p, ctx) -> ctx.client().execute(() -> {
      shakeTicks = Math.max(shakeTicks, p.durationTicks());
      shakeAmp = Math.max(shakeAmp, p.intensity());
      var pl = ctx.client().player;
      if (pl != null && ("BELL_PULSE".equals(p.cue()) || "BOSS_PHASE".equals(p.cue()))) {
        pl.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, Math.max(25, p.durationTicks()), 0, false, false));
      }
    }));
    ClientTickEvents.END_CLIENT_TICK.register(c -> {
      var pl = c.player;
      if (pl == null) return;
      if (shakeTicks <= 0) {
        if (prevYaw != 0f || prevPitch != 0f) { pl.setYaw(pl.getYaw() - prevYaw); pl.setPitch(pl.getPitch() - prevPitch); prevYaw = 0f; prevPitch = 0f; }
        shakeAmp = 0f; return;
      }
      shakeTicks--;
      float ty = (float)(Math.sin(shakeTicks * 1.9) * shakeAmp * 0.45);
      float tp = (float)(Math.cos(shakeTicks * 2.4) * shakeAmp * 0.25);
      pl.setYaw(pl.getYaw() + (ty - prevYaw));
      pl.setPitch(Math.max(-90f, Math.min(90f, pl.getPitch() + (tp - prevPitch))));
      prevYaw = ty; prevPitch = tp;
    });
  }
}
