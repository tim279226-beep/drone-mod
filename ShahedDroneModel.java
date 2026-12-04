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

public class ShahedDroneModel extends EntityModel<BaseDroneEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(DroneMod.MODID, "shahed_drone"), "main");

    private final ModelPart root;
    private final ModelPart propeller;

    public ShahedDroneModel(ModelPart root) {
        this.root = root;
        this.propeller = root.getChild("propeller");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Центральный фюзеляж дельта-крыла
        partdefinition.addOrReplaceChild("fuselage", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, -2.5F, -14.0F, 5.0F, 4.0F, 26.0F)
                .texOffs(0, 30).addBox(-1.5F, -1.8F, -18.0F, 3.0F, 2.5F, 4.0F),
                PartPose.ZERO);

        // Треугольное крыло (ступенчатые секции дельта-крыла)
        partdefinition.addOrReplaceChild("wing_inner", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-8.0F, -1.0F, -4.0F, 16.0F, 1.2F, 15.0F),
                PartPose.ZERO);

        partdefinition.addOrReplaceChild("wing_mid", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-14.0F, -1.0F, 1.0F, 28.0F, 1.0F, 10.0F),
                PartPose.ZERO);

        partdefinition.addOrReplaceChild("wing_outer", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-19.0F, -1.0F, 5.0F, 38.0F, 0.8F, 6.0F),
                PartPose.ZERO);

        // Законцовки крыльев (винглеты)
        partdefinition.addOrReplaceChild("winglet_l", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-19.5F, -4.5F, 5.0F, 0.8F, 6.0F, 6.0F),
                PartPose.ZERO);
        partdefinition.addOrReplaceChild("winglet_r", CubeListBuilder.create()
                .texOffs(36, 0).addBox(18.7F, -4.5F, 5.0F, 0.8F, 6.0F, 6.0F),
                PartPose.ZERO);

        // Толкающий винт сзади
        partdefinition.addOrReplaceChild("propeller", CubeListBuilder.create()
                .texOffs(0, 56).addBox(-4.5F, -0.5F, -0.3F, 9.0F, 1.0F, 0.6F),
                PartPose.offset(0.0F, -0.5F, 12.5F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(BaseDroneEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.propeller.zRot = ageInTicks * 1.5F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float r, float g, float b, float a) {
        root.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
    }
}
