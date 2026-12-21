package com.fovistudios.grimbral.client.renderer;

import com.fovistudios.grimbral.client.model.campanero_ciego;
import com.fovistudios.grimbral.entity.CampaneroCiegoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CampaneroCiegoRenderer extends MobRenderer<CampaneroCiegoEntity, campanero_ciego<CampaneroCiegoEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("grimbralmob", "textures/entity/campanero_ciego.png");

    public CampaneroCiegoRenderer(EntityRendererProvider.Context context) {
        super(context, new campanero_ciego<>(context.bakeLayer(campanero_ciego.LAYER_LOCATION)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(CampaneroCiegoEntity entity) {
        return TEXTURE;
    }
}
