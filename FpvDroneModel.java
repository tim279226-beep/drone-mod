package com.example.dronemod.client.model;

import com.example.dronemod.DroneMod;
import com.example.dronemod.entity.BaseDroneEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class FpvDroneModel extends EntityModel<BaseDroneEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(DroneMod.MODID, "fpv_drone"), "main");

    private final ModelPart root;
    private final ModelPart rotorFL;
    private final ModelPart rotorFR;
    private final ModelPart rotorBL;
    private final ModelPart rotorBR;

    public FpvDroneModel(ModelPart root) {
        this.root = root;
        this.rotorFL = root.getChild("rotor_fl");
        this.rotorFR = root.getChild("rotor_fr");
        this.rotorBL = root.getChild("rotor_bl");
        this.rotorBR = root.getChild("rotor_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Корпус и боевая часть
        partdefinition.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 2.0F, 8.0F)
                .texOffs(0, 10).addBox(-1.5F, -3.5F, -2.5F, 3.0F, 1.5F, 5.0F),
                PartPose.ZERO);

        // 4 луча квадрокоптера
        partdefinition.addOrReplaceChild("arm1", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-6.0F, -1.5F, -0.5F, 12.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

        partdefinition.addOrReplaceChild("arm2", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-6.0F, -1.5F, -0.5F, 12.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

        // 4 вращающихся пропеллера
        CubeListBuilder blade = CubeListBuilder.create().texOffs(0, 22).addBox(-2.5F, -0.2F, -0.4F, 5.0F, 0.4F, 0.8F);
        partdefinition.addOrReplaceChild("rotor_fl", blade, PartPose.offset(-4.2F, -1.8F, -4.2F));
        partdefinition.addOrReplaceChild("rotor_fr", blade, PartPose.offset(4.2F, -1.8F, -4.2F));
        partdefinition.addOrReplaceChild("rotor_bl", blade, PartPose.offset(-4.2F, -1.8F, 4.2F));
        partdefinition.addOrReplaceChild("rotor_br", blade, PartPose.offset(4.2F, -1.8F, 4.2F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(BaseDroneEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float spin = ageInTicks * 1.8F;
        this.rotorFL.yRot = spin;
        this.rotorFR.yRot = -spin;
        this.rotorBL.yRot = -spin;
        this.rotorBR.yRot = spin;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float r, float g, float b, float a) {
        root.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
    }
}
