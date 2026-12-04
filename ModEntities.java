package com.example.dronemod.init;

import com.example.dronemod.DroneMod;
import com.example.dronemod.entity.BaseDroneEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DroneMod.MODID);

    public static final RegistryObject<EntityType<BaseDroneEntity>> FPV_DRONE = ENTITIES.register("fpv_drone",
            () -> EntityType.Builder.<BaseDroneEntity>of((type, level) -> new BaseDroneEntity(type, level, 0.90f, 3.0f, 2400, "fpv"), MobCategory.MISC)
                    .sized(0.6f, 0.35f)
                    .clientTrackingRange(16)
                    .updateInterval(1)
                    .build("fpv_drone"));

    public static final RegistryObject<EntityType<BaseDroneEntity>> FP1_DRONE = ENTITIES.register("fp1_drone",
            () -> EntityType.Builder.<BaseDroneEntity>of((type, level) -> new BaseDroneEntity(type, level, 0.65f, 7.0f, 12000, "fp1"), MobCategory.MISC)
                    .sized(1.6f, 0.6f)
                    .clientTrackingRange(24)
                    .updateInterval(1)
                    .build("fp1_drone"));

    public static final RegistryObject<EntityType<BaseDroneEntity>> LYUTYI_DRONE = ENTITIES.register("lyutyi_drone",
            () -> EntityType.Builder.<BaseDroneEntity>of((type, level) -> new BaseDroneEntity(type, level, 0.70f, 8.5f, 15000, "lyutyi"), MobCategory.MISC)
                    .sized(2.1f, 0.75f)
                    .clientTrackingRange(24)
                    .updateInterval(1)
                    .build("lyutyi_drone"));

    public static final RegistryObject<EntityType<BaseDroneEntity>> SHAHED_DRONE = ENTITIES.register("shahed_drone",
            () -> EntityType.Builder.<BaseDroneEntity>of((type, level) -> new BaseDroneEntity(type, level, 0.78f, 8.0f, 15000, "shahed"), MobCategory.MISC)
                    .sized(1.9f, 0.65f)
                    .clientTrackingRange(24)
                    .updateInterval(1)
                    .build("shahed_drone"));
}
