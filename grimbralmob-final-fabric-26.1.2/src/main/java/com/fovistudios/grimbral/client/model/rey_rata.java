package com.fovistudios.grimbral.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class rey_rata extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("grimbralmob", "rey_rata"), "main");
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
		super(root);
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
}
```[cite: 1]

### 2. `fermentado.java`
```java
package com.fovistudios.grimbral.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class fermentado extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("grimbralmob", "fermentado"), "main");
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
		super(root);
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
}
```[cite: 2]

### 3. `campanero_ciego.java`
```java
package com.fovistudios.grimbral.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class campanero_ciego extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("grimbralmob", "campanero_ciego"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	public campanero_ciego(ModelPart root) {
		super(root);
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

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(232, 0).addBox(-3.0F, -9.0F, -2.0F, 6.0F, 9.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(64, 0).addBox(-6.0F, -18.0F, -4.0F, 12.0F, 9.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(174, 18).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(196, 18).addBox(-5.0F, -14.0F, -5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(218, 18).addBox(-5.0F, -17.0F, -5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 18).addBox(-7.0F, -18.0F, -5.0F, 14.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 18).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(144, 0).addBox(-5.0F, -8.0F, -5.0F, 10.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(184, 0).addBox(-6.0F, -3.0F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(128, 18).addBox(-1.0F, -2.0F, -7.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(136, 18).addBox(-2.0F, 2.0F, -8.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(166, 18).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(104, 0).addBox(-2.0F, 13.0F, -3.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(80, 18).addBox(-2.0F, 17.0F, -4.0F, 5.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(150, 18).addBox(0.0F, 25.0F, -3.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, -7.0F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(124, 0).addBox(-3.0F, 13.0F, -3.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(104, 18).addBox(-3.0F, 17.0F, -4.0F, 5.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(158, 18).addBox(-2.0F, 25.0F, -3.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -7.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 10.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(48, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 10.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}
}
```[cite: 3]

### 4. `vigia_hueco.java`
```java
package com.fovistudios.grimbral.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class vigia_hueco extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("grimbralmob", "vigia_hueco"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	public vigia_hueco(ModelPart root) {
		super(root);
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
}
```[cite: 4]

### 5. `desollado_ceniza.java`
```java
package com.fovistudios.grimbral.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class desollado_ceniza extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("grimbralmob", "desollado_ceniza"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	public desollado_ceniza(ModelPart root) {
		super(root);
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
}
```[cite: 5]

### 6. `devorador_cienaga.java`
```java
package com.fovistudios.grimbral.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class devorador_cienaga extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("grimbralmob", "devorador_cienaga"), "main");
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	private final ModelPart roots;

	public devorador_cienaga(ModelPart root) {
		super(root);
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
}
