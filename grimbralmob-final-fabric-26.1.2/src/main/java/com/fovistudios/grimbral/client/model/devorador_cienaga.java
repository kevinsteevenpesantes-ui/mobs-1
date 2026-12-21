package com.fovistudios.grimbral.client.model;
// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class devorador_cienaga<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "devorador_cienaga"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	private final ModelPart roots;

	public devorador_cienaga(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.right_arm = root.getChild("right_arm");
		this.left_arm = root.getChild("left_arm");
		this.right_leg = root.getChild("right_leg");
		this.left_leg = root.getChild("left_leg");
		this.roots = root.getChild("roots");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -19.0F, -6.0F, 20.0F, 19.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(118, 32).addBox(-8.0F, -16.0F, -7.0F, 16.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 32).addBox(-12.0F, -23.0F, -5.0F, 24.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(38, 55).addBox(5.0F, -16.0F, -8.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(90, 55).addBox(5.0F, -5.0F, -8.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(46, 55).addBox(2.0F, -16.0F, -8.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(98, 55).addBox(2.0F, -5.0F, -8.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(54, 55).addBox(-1.0F, -16.0F, -8.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(106, 55).addBox(-1.0F, -5.0F, -8.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(62, 55).addBox(-4.0F, -16.0F, -8.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(114, 55).addBox(-4.0F, -5.0F, -8.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(70, 55).addBox(-7.0F, -16.0F, -8.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(122, 55).addBox(-7.0F, -5.0F, -8.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(152, 32).addBox(-4.0F, -5.0F, -7.0F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 55).addBox(-3.0F, 3.0F, -7.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(130, 55).addBox(4.0F, -5.0F, -5.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(194, 32).addBox(10.0F, -14.0F, -5.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(146, 55).addBox(12.0F, -12.0F, -5.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(156, 55).addBox(-10.0F, -5.0F, -5.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(202, 32).addBox(-12.0F, -14.0F, -5.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(172, 55).addBox(-15.0F, -12.0F, -5.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, -5.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(66, 0).addBox(-2.0F, -2.0F, -3.0F, 6.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(94, 0).addBox(-3.0F, 14.0F, -5.0F, 8.0F, 13.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(22, 55).addBox(2.0F, 27.0F, -5.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(230, 32).addBox(-1.0F, 27.0F, -5.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(78, 55).addBox(-3.0F, 27.0F, -5.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, -9.0F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(132, 0).addBox(-4.0F, -2.0F, -3.0F, 6.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(160, 0).addBox(-5.0F, 14.0F, -5.0F, 8.0F, 13.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(30, 55).addBox(-4.0F, 27.0F, -5.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(238, 32).addBox(-1.0F, 27.0F, -5.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(84, 55).addBox(2.0F, 27.0F, -5.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, -9.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(198, 0).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 14.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, 10.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 14.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, 10.0F, 0.0F));

		PartDefinition roots = partdefinition.addOrReplaceChild("roots", CubeListBuilder.create().texOffs(106, 32).addBox(5.0F, -17.0F, -3.0F, 3.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(182, 55).addBox(8.0F, -16.0F, -3.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(182, 32).addBox(-8.0F, -14.0F, -4.0F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(196, 55).addBox(-13.0F, -14.0F, -4.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 32).addBox(-2.0F, -3.0F, 0.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 7.0F));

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
		roots.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
