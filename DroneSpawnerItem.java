package com.example.dronemod.item;

import com.example.dronemod.entity.BaseDroneEntity;
import com.example.dronemod.network.ModMessages;
import com.example.dronemod.network.SetCameraS2CPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.function.Supplier;

public class DroneSpawnerItem extends Item {
    private final Supplier<EntityType<BaseDroneEntity>> droneType;

    public DroneSpawnerItem(Properties properties, Supplier<EntityType<BaseDroneEntity>> droneType) {
        super(properties);
        this.droneType = droneType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            BaseDroneEntity drone = droneType.get().create(level);
            if (drone != null) {
                Vec3 look = player.getLookAngle();
                drone.moveTo(
                        player.getX() + look.x * 1.5,
                        player.getEyeY() + look.y * 1.5,
                        player.getZ() + look.z * 1.5,
                        player.getYRot(),
                        player.getXRot()
                );
                drone.setOwner(player);
                level.addFreshEntity(drone);

                if (player instanceof ServerPlayer serverPlayer) {
                    ModMessages.sendToPlayer(new SetCameraS2CPacket(drone.getId()), serverPlayer);
                }
            }
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
