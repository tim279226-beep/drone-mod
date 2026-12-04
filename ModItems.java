package com.example.dronemod.init;

import com.example.dronemod.DroneMod;
import com.example.dronemod.item.DroneSpawnerItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DroneMod.MODID);

    public static final RegistryObject<Item> FPV_ITEM = ITEMS.register("fpv_drone_item",
            () -> new DroneSpawnerItem(new Item.Properties().stacksTo(1), ModEntities.FPV_DRONE));

    public static final RegistryObject<Item> FP1_ITEM = ITEMS.register("fp1_drone_item",
            () -> new DroneSpawnerItem(new Item.Properties().stacksTo(1), ModEntities.FP1_DRONE));

    public static final RegistryObject<Item> LYUTYI_ITEM = ITEMS.register("lyutyi_drone_item",
            () -> new DroneSpawnerItem(new Item.Properties().stacksTo(1), ModEntities.LYUTYI_DRONE));

    public static final RegistryObject<Item> SHAHED_ITEM = ITEMS.register("shahed_drone_item",
            () -> new DroneSpawnerItem(new Item.Properties().stacksTo(1), ModEntities.SHAHED_DRONE));
}
