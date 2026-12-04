package com.example.dronemod.client;

import com.example.dronemod.DroneMod;
import com.example.dronemod.client.model.FixedWingUavModel;
import com.example.dronemod.client.model.FpvDroneModel;
import com.example.dronemod.client.model.ShahedDroneModel;
import com.example.dronemod.entity.BaseDroneEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class Drone3DRenderer extends EntityRenderer<BaseDroneEntity> {
    private final EntityModel<BaseDroneEntity> model;
    private final ResourceLocation texture;
    private final float scale;

    public Drone3DRenderer(EntityRendererProvider.Context context, EntityModel<BaseDroneEntity> model, String textureName, float scale) {
        super(context);
        this.model = model;
        this.texture = new ResourceLocation(DroneMod.MODID, "textures/entity/" + textureName + ".png");
        this.scale = scale;
    }

    @Override
    public void render(BaseDroneEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.25D, 0.0D);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(entity.getXRot()));
        poseStack.scale(-this.scale, -this.scale, this.scale);

        this.model.setupAnim(entity, 0.0F, 0.0F, entity.tickCount + partialTicks, 0.0F, 0.0F);
        VertexConsumer vertexConsumer = buffer.getBuffer(this.model.renderType(this.texture));
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BaseDroneEntity entity) {
        return this.texture;
    }
}
