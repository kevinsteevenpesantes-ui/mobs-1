package com.fovistudios.grimbral.client;

import com.fovistudios.grimbral.network.HorrorCuePayload;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

public class GrimbralMobClient implements ClientModInitializer {
    private static int activeCueTicks = 0;
    private static float activeIntensity = 0f;

    @Override
    public void onInitializeClient() {
        registerSimpleRenderer(GrimbralEntities.DEVORADOR, "textures/entity/devorador.png", 64, 64);
        registerSimpleRenderer(GrimbralEntities.DESOLLADO, "textures/entity/desollado.png", 64, 64);
        registerSimpleRenderer(GrimbralEntities.VIGIA, "textures/entity/vigia.png", 64, 64);
        registerSimpleRenderer(GrimbralEntities.CAMPANERO_CIEGO, "textures/entity/campanero_ciego.png", 64, 64);
        registerSimpleRenderer(GrimbralEntities.FERMENTADO, "textures/entity/fermentado.png", 64, 64);
        registerSimpleRenderer(GrimbralEntities.REY_RATA, "textures/entity/rey_rata.png", 128, 128);
        registerSimpleRenderer(GrimbralEntities.ADOSADO, "textures/entity/adosado.png", 64, 64);

        ClientPlayNetworking.registerGlobalReceiver(HorrorCuePayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                activeCueTicks = Math.max(activeCueTicks, payload.durationTicks());
                activeIntensity = Math.max(activeIntensity, payload.intensity());
            });
        });
    }

    private static <T extends Mob> void registerSimpleRenderer(EntityType<T> type, String texturePath, int texW, int texH) {
        Identifier texture = Identifier.fromNamespaceAndPath("grimbralmob", texturePath);

        EntityRendererRegistry.register(type, ctx -> {
            ModelPart root = createPlaceholderRoot(texW, texH);
            EntityModel<LivingEntityRenderState> model = new EntityModel<>(root) {};

            return new MobRenderer<T, LivingEntityRenderState, EntityModel<LivingEntityRenderState>>(ctx, model, 0.5f) {
                @Override
                public LivingEntityRenderState createRenderState() {
                    return new LivingEntityRenderState();
                }

                @Override
                public void extractRenderState(T entity, LivingEntityRenderState state, float partialTick) {
                    super.extractRenderState(entity, state, partialTick);
                }

                @Override
                public Identifier getTextureLocation(LivingEntityRenderState state) {
                    return texture;
                }
            };
        });
    }

    private static ModelPart createPlaceholderRoot(int texW, int texH) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f),
                PartPose.offset(0.0f, 24.0f, 0.0f)
        );
        return LayerDefinition.create(mesh, texW, texH).bakeRoot();
    }
}
