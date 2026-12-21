package com.fovistudios.grimbral.client.model;
// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class fermentado<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "fermentado"), "main");
	private final ModelPart root;
	private final ModelPart pelvis;
	private final ModelPart torso;
	private final ModelPart cabeza;
	private final ModelPart mandibula;
	private final ModelPart brazo_derecho;
	private final ModelPart brazo_izquierdo;
	private final ModelPart saco_espalda;
	private final ModelPart saco_hombro;
	private final ModelPart pierna_derecha;
	private final ModelPart pierna_izquierda;

	public fermentado(ModelPart root) {
		this.root = root.getChild("root");
		this.pelvis = this.root.getChild("pelvis");
		this.torso = this.pelvis.getChild("torso");
		this.cabeza = this.torso.getChild("cabeza");
		this.mandibula = this.cabeza.getChild("mandibula");
		this.brazo_derecho = this.torso.getChild("brazo_derecho");
		this.brazo_izquierdo = this.torso.getChild("brazo_izquierdo");
		this.saco_espalda = this.torso.getChild("saco_espalda");
		this.saco_hombro = this.torso.getChild("saco_hombro");
		this.pierna_derecha = this.root.getChild("pierna_derecha");
		this.pierna_izquierda = this.root.getChild("pierna_izquierda");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition pelvis = root.addOrReplaceChild("pelvis", CubeListBuilder.create().texOffs(68, 32).addBox(-5.0F, -3.0F, -3.0F, 10.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.0F, 1.0F));

		PartDefinition torso = pelvis.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(100, 32).addBox(-4.0F, -5.0F, -3.0F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(36, 0).addBox(-7.0F, -13.0F, -4.0F, 14.0F, 9.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(60, 43).addBox(1.0F, -10.0F, -5.0F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 32).addBox(-5.0F, -16.0F, 1.0F, 10.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 60).addBox(-7.0F, -8.0F, -6.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.3142F, 0.0F, 0.0F));

		PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create().texOffs(0, 18).addBox(-4.0F, -8.0F, -5.0F, 8.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(24, 53).addBox(-6.0F, -7.0F, -7.0F, 7.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(74, 43).addBox(-6.0F, -10.0F, -5.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(46, 53).addBox(-5.0F, -13.0F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(10, 60).addBox(-3.0F, -1.0F, -5.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, -2.0F, -0.2443F, 0.0F, 0.1396F));

		PartDefinition mandibula = cabeza.addOrReplaceChild("mandibula", CubeListBuilder.create().texOffs(98, 43).addBox(-3.0F, 2.0F, -4.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(24, 60).addBox(-3.0F, 1.0F, -4.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, -2.0F, -0.384F, 0.0F, 0.0F));

		PartDefinition brazo_derecho = torso.addOrReplaceChild("brazo_derecho", CubeListBuilder.create().texOffs(86, 18).addBox(-5.0F, -2.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(80, 0).addBox(-5.0F, 4.0F, -3.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-7.0F, 14.0F, -5.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(58, 53).addBox(-9.0F, 9.0F, -2.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(112, 53).addBox(-8.0F, 5.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(76, 53).addBox(-5.0F, 17.0F, -7.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -10.0F, -1.0F, -0.2793F, 0.0F, 0.1222F));

		PartDefinition brazo_izquierdo = torso.addOrReplaceChild("brazo_izquierdo", CubeListBuilder.create().texOffs(30, 18).addBox(0.0F, -1.0F, -1.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(42, 18).addBox(0.0F, 9.0F, -2.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(88, 53).addBox(3.0F, 19.0F, -2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(92, 53).addBox(1.0F, 19.0F, -2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(96, 53).addBox(-1.0F, 19.0F, -2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -10.0F, -1.0F, -0.3491F, 0.0F, -0.0873F));

		PartDefinition saco_espalda = torso.addOrReplaceChild("saco_espalda", CubeListBuilder.create().texOffs(46, 32).addBox(-3.0F, -3.0F, 0.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 53).addBox(-6.0F, -6.0F, 1.0F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 4.0F));

		PartDefinition saco_hombro = torso.addOrReplaceChild("saco_hombro", CubeListBuilder.create().texOffs(0, 43).addBox(-2.0F, -5.0F, -3.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(100, 53).addBox(-3.0F, -7.0F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -12.0F, 0.0F));

		PartDefinition pierna_derecha = root.addOrReplaceChild("pierna_derecha", CubeListBuilder.create().texOffs(54, 18).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(110, 18).addBox(-2.0F, 7.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(20, 43).addBox(-2.0F, 13.0F, -4.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(14, 53).addBox(-3.0F, 1.0F, -1.0F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -15.0F, 1.0F));

		PartDefinition pierna_izquierda = root.addOrReplaceChild("pierna_izquierda", CubeListBuilder.create().texOffs(70, 18).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 32).addBox(-2.0F, 7.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(40, 43).addBox(-2.0F, 13.0F, -4.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -15.0F, 1.0F, 0.0F, -0.1396F, -0.0524F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
