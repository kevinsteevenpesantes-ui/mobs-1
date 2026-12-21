package com.fovistudios.grimbral.client.renderer;

import com.fovistudios.grimbral.client.model.rey_rata;
import com.fovistudios.grimbral.entity.ReyRataEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ReyRataRenderer extends MobRenderer<ReyRataEntity, rey_rata<ReyRataEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("grimbralmob", "textures/entity/rey_rata.png");

    public ReyRataRenderer(EntityRendererProvider.Context context) {
        super(context, new rey_rata<>(context.bakeLayer(rey_rata.LAYER_LOCATION)), 0.9F);
    }

    @Override
    public ResourceLocation getTextureLocation(ReyRataEntity entity) {
        return TEXTURE;
    }
}
