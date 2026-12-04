package com.example.dronemod.client;

import com.example.dronemod.DroneMod;
import com.example.dronemod.client.model.FixedWingUavModel;
import com.example.dronemod.client.model.FpvDroneModel;
import com.example.dronemod.client.model.ShahedDroneModel;
import com.example.dronemod.init.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DroneMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FpvDroneModel.LAYER_LOCATION, FpvDroneModel::createBodyLayer);
        event.registerLayerDefinition(ShahedDroneModel.LAYER_LOCATION, ShahedDroneModel::createBodyLayer);
        event.registerLayerDefinition(FixedWingUavModel.LAYER_LOCATION, FixedWingUavModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FPV_DRONE.get(),
                ctx -> new Drone3DRenderer(ctx, new FpvDroneModel(ctx.bakeLayer(FpvDroneModel.LAYER_LOCATION)), "fpv_drone", 0.9F));
        event.registerEntityRenderer(ModEntities.FP1_DRONE.get(),
                ctx -> new Drone3DRenderer(ctx, new FixedWingUavModel(ctx.bakeLayer(FixedWingUavModel.LAYER_LOCATION)), "fp1_drone", 1.1F));
        event.registerEntityRenderer(ModEntities.LYUTYI_DRONE.get(),
                ctx -> new Drone3DRenderer(ctx, new FixedWingUavModel(ctx.bakeLayer(FixedWingUavModel.LAYER_LOCATION)), "lyutyi_drone", 1.35F));
        event.registerEntityRenderer(ModEntities.SHAHED_DRONE.get(),
                ctx -> new Drone3DRenderer(ctx, new ShahedDroneModel(ctx.bakeLayer(ShahedDroneModel.LAYER_LOCATION)), "shahed_drone", 1.25F));
    }
}
