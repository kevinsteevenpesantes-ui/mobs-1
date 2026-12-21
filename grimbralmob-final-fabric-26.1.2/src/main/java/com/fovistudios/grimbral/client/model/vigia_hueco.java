package com.fovistudios.grimbral.client.model;
// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class vigia_hueco<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "vigia_hueco"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	public vigia_hueco(ModelPart root) {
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

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(96, 0).addBox(-4.0F, -19.0F, -2.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(122, 0).addBox(-2.0F, -10.0F, -1.0F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(178, 0).addBox(-4.0F, -1.0F, -2.0F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(226, 0).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(240, 0).addBox(-2.0F, -12.0F, -3.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(136, 0).addBox(5.0F, -26.0F, 2.0F, 2.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(156, 0).addBox(-7.0F, -24.0F, 2.0F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(72, 0).addBox(-3.0F, -9.0F, -3.0F, 6.0F, 9.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(142, 0).addBox(-3.0F, -10.0F, -4.0F, 6.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, 0.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 0).addBox(-1.0F, 15.0F, -2.0F, 3.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(170, 0).addBox(1.0F, 29.0F, -2.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(162, 0).addBox(-1.0F, 29.0F, -2.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -11.0F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(36, 0).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(60, 0).addBox(-2.0F, 15.0F, -2.0F, 3.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(174, 0).addBox(0.0F, 29.0F, -2.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(166, 0).addBox(-2.0F, 29.0F, -2.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -11.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 0.0F, -1.0F, 3.0F, 18.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(202, 0).addBox(-2.0F, 16.0F, -4.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 6.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(12, 0).addBox(-1.0F, 0.0F, -1.0F, 3.0F, 18.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(214, 0).addBox(-1.0F, 16.0F, -4.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 6.0F, 0.0F));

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
