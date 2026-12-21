package com.fovistudios.grimbral.client;

import com.fovistudios.grimbral.client.model.campanero_ciego;
import com.fovistudios.grimbral.client.model.desollado_ceniza;
import com.fovistudios.grimbral.client.model.devorador_cienaga;
import com.fovistudios.grimbral.client.model.fermentado;
import com.fovistudios.grimbral.client.model.rey_rata;
import com.fovistudios.grimbral.client.model.vigia_hueco;
import com.fovistudios.grimbral.client.renderer.GrimbralMobRenderer;
import com.fovistudios.grimbral.network.HorrorCuePayload;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.resources.Identifier;

public class GrimbralMobClient implements ClientModInitializer {
    private static int activeCueTicks = 0;
    private static float activeIntensity = 0f;

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(rey_rata.LAYER_LOCATION, rey_rata::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(fermentado.LAYER_LOCATION, fermentado::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(campanero_ciego.LAYER_LOCATION, campanero_ciego::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(vigia_hueco.LAYER_LOCATION, vigia_hueco::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(desollado_ceniza.LAYER_LOCATION, desollado_ceniza::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(devorador_cienaga.LAYER_LOCATION, devorador_cienaga::createBodyLayer);

        EntityRendererRegistry.register(GrimbralEntities.REY_RATA, ctx ->
                new GrimbralMobRenderer<>(ctx, rey_rata::new, rey_rata.LAYER_LOCATION, 0.9f, tex("textures/entity/rey_rata.png")));
        EntityRendererRegistry.register(GrimbralEntities.FERMENTADO, ctx ->
                new GrimbralMobRenderer<>(ctx, fermentado::new, fermentado.LAYER_LOCATION, 0.6f, tex("textures/entity/fermentado.png")));
        EntityRendererRegistry.register(GrimbralEntities.CAMPANERO_CIEGO, ctx ->
                new GrimbralMobRenderer<>(ctx, campanero_ciego::new, campanero_ciego.LAYER_LOCATION, 0.7f, tex("textures/entity/campanero_ciego.png")));
        EntityRendererRegistry.register(GrimbralEntities.VIGIA, ctx ->
                new GrimbralMobRenderer<>(ctx, vigia_hueco::new, vigia_hueco.LAYER_LOCATION, 0.6f, tex("textures/entity/vigia.png")));
        EntityRendererRegistry.register(GrimbralEntities.DESOLLADO, ctx ->
                new GrimbralMobRenderer<>(ctx, desollado_ceniza::new, desollado_ceniza.LAYER_LOCATION, 0.7f, tex("textures/entity/desollado.png")));
        EntityRendererRegistry.register(GrimbralEntities.DEVORADOR, ctx ->
                new GrimbralMobRenderer<>(ctx, devorador_cienaga::new, devorador_cienaga.LAYER_LOCATION, 0.85f, tex("textures/entity/devorador.png")));

        ClientPlayNetworking.registerGlobalReceiver(HorrorCuePayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                activeCueTicks = Math.max(activeCueTicks, payload.durationTicks());
                activeIntensity = Math.max(activeIntensity, payload.intensity());
            });
        });
    }

    private static Identifier tex(String path) {
        return Identifier.fromNamespaceAndPath("grimbralmob", path);
    }
}
