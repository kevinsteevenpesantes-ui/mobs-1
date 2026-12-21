package com.fovistudios.grimbral.client.model;
// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class rey_rata<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "rey_rata"), "main");
	private final ModelPart root;
	private final ModelPart cuerpo;
	private final ModelPart cabeza;
	private final ModelPart mandibula;
	private final ModelPart cabeza_dos;
	private final ModelPart cabeza_tres;
	private final ModelPart brazo_derecho;
	private final ModelPart brazo_izquierdo;
	private final ModelPart adosado;
	private final ModelPart saco_espalda;
	private final ModelPart saco_pecho;
	private final ModelPart pierna_derecha;
	private final ModelPart pierna_izquierda;

	public rey_rata(ModelPart root) {
		this.root = root.getChild("root");
		this.cuerpo = this.root.getChild("cuerpo");
		this.cabeza = this.cuerpo.getChild("cabeza");
		this.mandibula = this.cabeza.getChild("mandibula");
		this.cabeza_dos = this.cuerpo.getChild("cabeza_dos");
		this.cabeza_tres = this.cuerpo.getChild("cabeza_tres");
		this.brazo_derecho = this.cuerpo.getChild("brazo_derecho");
		this.brazo_izquierdo = this.cuerpo.getChild("brazo_izquierdo");
		this.adosado = this.cuerpo.getChild("adosado");
		this.saco_espalda = this.cuerpo.getChild("saco_espalda");
		this.saco_pecho = this.cuerpo.getChild("saco_pecho");
		this.pierna_derecha = this.root.getChild("pierna_derecha");
		this.pierna_izquierda = this.root.getChild("pierna_izquierda");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cuerpo = root.addOrReplaceChild("cuerpo", CubeListBuilder.create().texOffs(106, 28).addBox(-10.0F, -4.0F, -5.0F, 20.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(146, 0).addBox(-9.0F, -11.0F, -9.0F, 18.0F, 9.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-14.0F, -21.0F, -11.0F, 28.0F, 11.0F, 17.0F, new CubeDeformation(0.0F))
		.texOffs(34, 50).addBox(-9.0F, -26.0F, -4.0F, 18.0F, 6.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 82).addBox(11.0F, -20.0F, -2.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(28, 82).addBox(-18.0F, -24.0F, -1.0F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(196, 50).addBox(-13.0F, -10.0F, -12.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(58, 82).addBox(4.0F, -5.0F, -14.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.0F, 4.0F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cabeza = cuerpo.addOrReplaceChild("cabeza", CubeListBuilder.create().texOffs(170, 28).addBox(-5.0F, -8.0F, -8.0F, 10.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(184, 82).addBox(-4.0F, 1.0F, -8.0F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(76, 82).addBox(-6.0F, -10.0F, -6.0F, 12.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(114, 82).addBox(3.0F, -16.0F, -4.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(156, 68).addBox(-1.0F, -19.0F, -4.0F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(158, 82).addBox(-6.0F, -15.0F, -4.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, -10.0F, -0.1745F, 0.0F, 0.1047F));

		PartDefinition mandibula = cabeza.addOrReplaceChild("mandibula", CubeListBuilder.create().texOffs(192, 68).addBox(-4.0F, 2.0F, -6.0F, 8.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(202, 82).addBox(-4.0F, 1.0F, -6.0F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, -0.4189F, 0.0F, 0.0F));

		PartDefinition cabeza_dos = cuerpo.addOrReplaceChild("cabeza_dos", CubeListBuilder.create().texOffs(128, 50).addBox(-3.0F, -7.0F, -7.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, -11.0F, -8.0F, -0.1396F, -0.4189F, -0.4887F));

		PartDefinition cabeza_tres = cuerpo.addOrReplaceChild("cabeza_tres", CubeListBuilder.create().texOffs(100, 68).addBox(-4.0F, -3.0F, -7.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -6.0F, -11.0F, -0.3491F, 0.4887F, 0.5585F));

		PartDefinition brazo_derecho = cuerpo.addOrReplaceChild("brazo_derecho", CubeListBuilder.create().texOffs(208, 28).addBox(-7.0F, -3.0F, -4.0F, 8.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(90, 0).addBox(-8.0F, 5.0F, -5.0F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(208, 0).addBox(-10.0F, 20.0F, -8.0F, 10.0F, 11.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(170, 82).addBox(-8.0F, 23.0F, -10.0F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, -14.0F, -4.0F, -0.2094F, 0.0F, 0.1745F));

		PartDefinition brazo_izquierdo = cuerpo.addOrReplaceChild("brazo_izquierdo", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -3.0F, -4.0F, 8.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(118, 0).addBox(1.0F, 5.0F, -5.0F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 28).addBox(0.0F, 20.0F, -8.0F, 10.0F, 11.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(126, 82).addBox(7.0F, 29.0F, -9.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(134, 82).addBox(4.0F, 29.0F, -9.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(142, 82).addBox(1.0F, 29.0F, -9.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(150, 82).addBox(-2.0F, 29.0F, -9.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, -14.0F, -4.0F, -0.2094F, 0.0F, -0.1745F));

		PartDefinition adosado = cuerpo.addOrReplaceChild("adosado", CubeListBuilder.create().texOffs(160, 50).addBox(-4.0F, -11.0F, -1.0F, 7.0F, 11.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(128, 68).addBox(-4.0F, -18.0F, -2.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(184, 50).addBox(-7.0F, -10.0F, 0.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -16.0F, 4.0F, 0.4189F, 0.0F, -0.2443F));

		PartDefinition saco_espalda = cuerpo.addOrReplaceChild("saco_espalda", CubeListBuilder.create().texOffs(92, 50).addBox(-4.0F, -8.0F, -1.0F, 12.0F, 11.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(168, 68).addBox(-14.0F, 1.0F, -1.0F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -12.0F, 6.0F));

		PartDefinition saco_pecho = cuerpo.addOrReplaceChild("saco_pecho", CubeListBuilder.create().texOffs(224, 68).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, -11.0F));

		PartDefinition pierna_derecha = root.addOrReplaceChild("pierna_derecha", CubeListBuilder.create().texOffs(42, 28).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 13.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(212, 50).addBox(-3.0F, 10.0F, -3.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 68).addBox(-4.0F, 17.0F, -7.0F, 8.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -20.0F, 6.0F, 0.0F, 0.1396F, 0.0F));

		PartDefinition pierna_izquierda = root.addOrReplaceChild("pierna_izquierda", CubeListBuilder.create().texOffs(74, 28).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 13.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(38, 68).addBox(-3.0F, 10.0F, -3.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(62, 68).addBox(-4.0F, 17.0F, -7.0F, 8.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -20.0F, 6.0F, 0.0F, -0.1396F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
