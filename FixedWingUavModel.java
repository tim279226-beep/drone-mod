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

/**
 * Самолётная 3D-модель с двухбалочным хвостовым оперением (для БПЛА Лютый и FP-1)
 */
public class FixedWingUavModel extends EntityModel<BaseDroneEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(DroneMod.MODID, "fixed_wing_uav"), "main");

    private final ModelPart root;
    private final ModelPart propeller;

    public FixedWingUavModel(ModelPart root) {
        this.root = root;
        this.propeller = root.getChild("propeller");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Гондола фюзеляжа
        partdefinition.addOrReplaceChild("fuselage", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, -3.0F, -11.0F, 5.0F, 4.5F, 18.0F)
                .texOffs(0, 23).addBox(-1.8F, -2.2F, -14.5F, 3.6F, 3.2F, 3.5F),
                PartPose.ZERO);

        // Прямое крыло большого размаха
        partdefinition.addOrReplaceChild("main_wing", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-22.0F, -2.5F, -5.0F, 44.0F, 1.0F, 6.0F),
                PartPose.ZERO);

        // Две хвостовые балки
        partdefinition.addOrReplaceChild("boom_l", CubeListBuilder.create()
                .texOffs(0, 42).addBox(-6.5F, -2.2F, 0.0F, 1.0F, 1.0F, 15.0F),
                PartPose.ZERO);
        partdefinition.addOrReplaceChild("boom_r", CubeListBuilder.create()
                .texOffs(0, 42).addBox(5.5F, -2.2F, 0.0F, 1.0F, 1.0F, 15.0F),
                PartPose.ZERO);

        // Хвостовой стабилизатор и кили
        partdefinition.addOrReplaceChild("tail_plane", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-7.5F, -2.2F, 13.0F, 15.0F, 0.8F, 2.5F)
                .texOffs(36, 42).addBox(-6.5F, -5.5F, 12.5F, 0.8F, 4.5F, 3.0F)
                .texOffs(36, 42).addBox(5.7F, -5.5F, 12.5F, 0.8F, 4.5F, 3.0F),
                PartPose.ZERO);

        // Толкающий винт за гондолой
        partdefinition.addOrReplaceChild("propeller", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-4.5F, -0.5F, -0.3F, 9.0F, 1.0F, 0.6F),
                PartPose.offset(0.0F, -0.8F, 7.5F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(BaseDroneEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.propeller.zRot = ageInTicks * 1.4F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float r, float g, float b, float a) {
        root.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
    }
}
