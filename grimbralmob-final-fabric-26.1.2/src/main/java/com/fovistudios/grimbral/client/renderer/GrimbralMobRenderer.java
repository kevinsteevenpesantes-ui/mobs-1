package com.fovistudios.grimbral.client.renderer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

import java.util.function.Function;

public class GrimbralMobRenderer<T extends Mob, M extends EntityModel<LivingEntityRenderState>>
        extends MobRenderer<T, LivingEntityRenderState, M> {
    private final Identifier texture;

    public GrimbralMobRenderer(
            EntityRendererProvider.Context context,
            Function<ModelPart, M> modelFactory,
            ModelLayerLocation layerLocation,
            float shadowRadius,
            Identifier texture
    ) {
        super(context, modelFactory.apply(context.bakeLayer(layerLocation)), shadowRadius);
        this.texture = texture;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return texture;
    }
}
