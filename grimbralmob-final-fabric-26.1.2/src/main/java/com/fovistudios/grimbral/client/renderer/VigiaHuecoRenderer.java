package com.fovistudios.grimbral.client.renderer;

import com.fovistudios.grimbral.client.model.vigia_hueco;
import com.fovistudios.grimbral.entity.VigiaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class VigiaHuecoRenderer extends MobRenderer<VigiaEntity, vigia_hueco<VigiaEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("grimbralmob", "textures/entity/vigia.png");

    public VigiaHuecoRenderer(EntityRendererProvider.Context context) {
        super(context, new vigia_hueco<>(context.bakeLayer(vigia_hueco.LAYER_LOCATION)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(VigiaEntity entity) {
        return TEXTURE;
    }
}
