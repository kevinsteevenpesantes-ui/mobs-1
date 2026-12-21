package com.fovistudios.grimbral.client;

import com.fovistudios.grimbral.network.HorrorCuePayload;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

public class GrimbralMobClient implements ClientModInitializer {
    private static int activeCueTicks = 0;
    private static float activeIntensity = 0f;

    @Override
    public void onInitializeClient() {
        registerSimpleRenderer(GrimbralEntities.DEVORADOR, "textures/entity/devorador.png");
        registerSimpleRenderer(GrimbralEntities.DESOLLADO, "textures/entity/desollado.png");
        registerSimpleRenderer(GrimbralEntities.VIGIA, "textures/entity/vigia.png");
        registerSimpleRenderer(GrimbralEntities.CAMPANERO_CIEGO, "textures/entity/campanero_ciego.png");
        registerSimpleRenderer(GrimbralEntities.FERMENTADO, "textures/entity/fermentado.png");
        registerSimpleRenderer(GrimbralEntities.REY_RATA, "textures/entity/rey_rata.png");
        registerSimpleRenderer(GrimbralEntities.ADOSADO, "textures/entity/adosado.png");

        ClientPlayNetworking.registerGlobalReceiver(HorrorCuePayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                activeCueTicks = Math.max(activeCueTicks, payload.durationTicks());
                activeIntensity = Math.max(activeIntensity, payload.intensity());
            });
        });
    }

    private static <T extends Mob> void registerSimpleRenderer(net.minecraft.world.entity.EntityType<T> type, String texturePath) {
        Identifier texture = Identifier.fromNamespaceAndPath("grimbralmob", texturePath);
        EntityRendererRegistry.register(type, ctx -> new MobRenderer<>(ctx, null, 0.5f) {
            @Override
            public LivingEntityRenderState createRenderState() {
                return new LivingEntityRenderState();
            }

            @Override
            public Identifier getTextureLocation(LivingEntityRenderState state) {
                return texture;
            }
        });
    }
}
