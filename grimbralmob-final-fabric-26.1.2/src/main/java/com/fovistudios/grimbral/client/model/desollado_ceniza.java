package com.fovistudios.grimbral.client.model;
// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class desollado_ceniza<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "desollado_ceniza"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	public desollado_ceniza(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.right_arm = root.getChild("right_arm");
		this.left_arm = root.getChild("left_arm");
		this.right_leg = root.getChild("right_leg");
		this.left_leg = root.getChild("left_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(168, 0).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 7.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(32, 0).addBox(-6.0F, -16.0F, -6.0F, 12.0F, 10.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(44, 18).addBox(-1.0F, -20.0F, -3.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 18).addBox(-1.0F, -17.0F, 1.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(84, 18).addBox(-1.0F, -10.0F, 1.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(102, 0).addBox(-4.0F, -5.0F, -7.0F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(230, 0).addBox(-3.0F, 4.0F, -6.0F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(222, 0).addBox(3.0F, -10.0F, -3.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(12, 18).addBox(-5.0F, -8.0F, -3.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -6.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(70, 0).addBox(-1.0F, 11.0F, -5.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(20, 18).addBox(2.0F, 24.0F, -6.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 18).addBox(0.0F, 24.0F, -6.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 18).addBox(-2.0F, 24.0F, -6.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -4.0F, -3.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 0).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(86, 0).addBox(-3.0F, 11.0F, -5.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(32, 18).addBox(1.0F, 24.0F, -6.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 18).addBox(-1.0F, 24.0F, -6.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 18).addBox(-3.0F, 24.0F, -6.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -4.0F, -3.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(132, 0).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(194, 0).addBox(-2.0F, 7.0F, 0.0F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(52, 18).addBox(-2.0F, 12.0F, -4.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 10.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(150, 0).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(208, 0).addBox(-2.0F, 7.0F, 0.0F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(68, 18).addBox(-2.0F, 12.0F, -4.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 10.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
