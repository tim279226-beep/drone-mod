package com.example.dronemod.init;

import com.example.dronemod.DroneMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DroneMod.MODID);

    public static final RegistryObject<CreativeModeTab> DRONE_TAB = CREATIVE_MODE_TABS.register("drone_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.FPV_ITEM.get()))
                    .title(Component.translatable("creativetab.dronemod.drone_tab"))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.FPV_ITEM.get());
                        output.accept(ModItems.FP1_ITEM.get());
                        output.accept(ModItems.LYUTYI_ITEM.get());
                        output.accept(ModItems.SHAHED_ITEM.get());
                    })
                    .build());
}
