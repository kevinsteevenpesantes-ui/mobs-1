package com.fovistudios.grimbral.client.renderer;

import com.fovistudios.grimbral.client.model.devorador_cienaga;
import com.fovistudios.grimbral.entity.DevoradorEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DevoradorCienagaRenderer extends MobRenderer<DevoradorEntity, devorador_cienaga<DevoradorEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("grimbralmob", "textures/entity/devorador.png");

    public DevoradorCienagaRenderer(EntityRendererProvider.Context context) {
        super(context, new devorador_cienaga<>(context.bakeLayer(devorador_cienaga.LAYER_LOCATION)), 0.85F);
    }

    @Override
    public ResourceLocation getTextureLocation(DevoradorEntity entity) {
        return TEXTURE;
    }
}
