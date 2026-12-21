package com.fovistudios.grimbral.client.renderer;

import com.fovistudios.grimbral.client.model.fermentado;
import com.fovistudios.grimbral.entity.FermentadoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FermentadoRenderer extends MobRenderer<FermentadoEntity, fermentado<FermentadoEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("grimbralmob", "textures/entity/fermentado.png");

    public FermentadoRenderer(EntityRendererProvider.Context context) {
        super(context, new fermentado<>(context.bakeLayer(fermentado.LAYER_LOCATION)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(FermentadoEntity entity) {
        return TEXTURE;
    }
}
