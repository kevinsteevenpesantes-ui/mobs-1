package com.fovistudios.grimbral.client.renderer;

import com.fovistudios.grimbral.client.model.desollado_ceniza;
import com.fovistudios.grimbral.entity.DesolladoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DesolladoCenizaRenderer extends MobRenderer<DesolladoEntity, desollado_ceniza<DesolladoEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("grimbralmob", "textures/entity/desollado.png");

    public DesolladoCenizaRenderer(EntityRendererProvider.Context context) {
        super(context, new desollado_ceniza<>(context.bakeLayer(desollado_ceniza.LAYER_LOCATION)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(DesolladoEntity entity) {
        return TEXTURE;
    }
}
