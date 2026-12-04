package com.bleedthrough.meatscape.client.model;

import com.bleedthrough.meatscape.ecology.MawGrazer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Abyssal Maw Grazer, body-horror pass: a huge near-ground belly maw with a
 * pulsing purple core, ribs breaking through the flanks, feeler tendrils under
 * the maw rim, ivory mandibles on the one-eyed head, and one swollen
 * asymmetric front leg. UV layout matches entity/maw_grazer.png exactly.
 */
public class MawGrazerModel<T extends MawGrazer> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart legFrontLeft;
    private final ModelPart legFrontRight;
    private final ModelPart legBackLeft;
    private final ModelPart legBackRight;

    public MawGrazerModel(ModelPart root) {
        this.root = root;
        ModelPart body = root.getChild("body");
        this.head = body.getChild("head");
        this.legFrontLeft = body.getChild("leg_front_left");
        this.legFrontRight = body.getChild("leg_front_right");
        this.legBackLeft = body.getChild("leg_back_left");
        this.legBackRight = body.getChild("leg_back_right");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        // torso
                        .texOffs(0, 0).addBox(-6.0F, -8.0F, -9.0F, 12.0F, 8.0F, 18.0F)
                        // huge belly maw, nearly touching the ground
                        .texOffs(0, 26).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 5.0F, 14.0F)
                        // dorsal spines
                        .texOffs(48, 45).addBox(-1.0F, -11.0F, -5.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(48, 45).addBox(-1.0F, -11.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                        .texOffs(48, 45).addBox(-1.0F, -11.0F, 3.0F, 2.0F, 3.0F, 2.0F)
                        // ribs breaking through both flanks
                        .texOffs(58, 36).addBox(-7.0F, -6.0F, -4.0F, 1.0F, 4.0F, 2.0F)
                        .texOffs(58, 36).addBox(-7.0F, -6.0F, 1.0F, 1.0F, 4.0F, 2.0F)
                        .texOffs(58, 36).addBox(6.0F, -6.0F, -4.0F, 1.0F, 4.0F, 2.0F)
                        .texOffs(58, 36).addBox(6.0F, -6.0F, 1.0F, 1.0F, 4.0F, 2.0F)
                        // feelers under the maw rim, tips at ground level
                        .texOffs(58, 43).addBox(-4.0F, 4.0F, -7.0F, 1.0F, 2.0F, 1.0F)
                        .texOffs(58, 43).addBox(3.0F, 4.0F, -7.0F, 1.0F, 2.0F, 1.0F)
                        .texOffs(58, 43).addBox(-4.0F, 4.0F, 6.0F, 1.0F, 2.0F, 1.0F)
                        .texOffs(58, 43).addBox(3.0F, 4.0F, 6.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, 18.0F, 0.0F));
        body.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(16, 45)
                        .addBox(-3.0F, -6.0F, -8.0F, 6.0F, 6.0F, 8.0F)
                        // ivory mandibles flanking the vestigial mouth
                        .texOffs(44, 50).addBox(-2.5F, -2.0F, -9.0F, 1.0F, 3.0F, 1.0F)
                        .texOffs(44, 50).addBox(1.5F, -2.0F, -9.0F, 1.0F, 3.0F, 1.0F),
                PartPose.offset(0.0F, -2.0F, -9.0F));
        // swollen asymmetric front-left limb; the rest are standard
        body.addOrReplaceChild("leg_front_left",
                CubeListBuilder.create().texOffs(0, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
                PartPose.offset(-4.0F, 0.0F, -6.0F));
        body.addOrReplaceChild("leg_front_right",
                CubeListBuilder.create().texOffs(52, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                PartPose.offset(4.0F, 0.0F, -6.0F));
        body.addOrReplaceChild("leg_back_left",
                CubeListBuilder.create().texOffs(52, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                PartPose.offset(-4.0F, 0.0F, 6.0F));
        body.addOrReplaceChild("leg_back_right",
                CubeListBuilder.create().texOffs(52, 26).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                PartPose.offset(4.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);
        float swing = limbSwing * 0.6662F;
        this.legFrontLeft.xRot = (float) Math.cos(swing) * 1.2F * limbSwingAmount;
        this.legFrontRight.xRot = (float) Math.cos(swing + (float) Math.PI) * 1.2F * limbSwingAmount;
        this.legBackLeft.xRot = (float) Math.cos(swing + (float) Math.PI) * 1.2F * limbSwingAmount;
        this.legBackRight.xRot = (float) Math.cos(swing) * 1.2F * limbSwingAmount;
        // slow breathing: the belly maw slightly flexes
        this.root.z = (float) Math.sin(ageInTicks * 0.06F) * 0.2F * limbSwingAmount;
    }
}
