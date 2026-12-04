package com.example.dronemod.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SetCameraS2CPacket {
    private final int entityId;

    public SetCameraS2CPacket(int entityId) {
        this.entityId = entityId;
    }

    public SetCameraS2CPacket(FriendlyByteBuf buf) {
        this.entityId = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(this.entityId);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return;
            if (this.entityId < 0) {
                mc.setCameraEntity(mc.player);
            } else {
                Entity target = mc.level.getEntity(this.entityId);
                if (target != null) {
                    mc.setCameraEntity(target);
                }
            }
        }));
        return true;
    }
}
