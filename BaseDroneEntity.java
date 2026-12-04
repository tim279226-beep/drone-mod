package com.example.dronemod.entity;

import com.example.dronemod.network.ModMessages;
import com.example.dronemod.network.SetCameraS2CPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

import java.util.UUID;

public class BaseDroneEntity extends Entity {
    private final float speed;
    private final float explosionRadius;
    private final int maxFuelTicks;
    private final String variant;
    private int currentFuel;
    private UUID ownerUUID;

    public BaseDroneEntity(EntityType<?> type, Level level, float speed, float explosionRadius, int maxFuelTicks, String variant) {
        super(type, level);
        this.speed = speed;
        this.explosionRadius = explosionRadius;
        this.maxFuelTicks = maxFuelTicks;
        this.variant = variant;
        this.currentFuel = maxFuelTicks;
        this.noCulling = true;
    }

    public String getVariant() {
        return this.variant;
    }

    public void setOwner(Player player) {
        this.ownerUUID = player.getUUID();
    }

    public Player getOwner() {
        if (this.ownerUUID == null) return null;
        return this.level().getPlayerByUUID(this.ownerUUID);
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide) {
            currentFuel--;
            if (currentFuel <= 0) {
                detonate();
                return;
            }

            Player owner = getOwner();
            if (owner != null && owner.isAlive()) {
                if (owner.isShiftKeyDown()) {
                    // Выход из камеры без подрыва
                    if (owner instanceof ServerPlayer sp) {
                        ModMessages.sendToPlayer(new SetCameraS2CPacket(-1), sp);
                    }
                    this.ownerUUID = null;
                } else {
                    this.setYRot(owner.getYRot());
                    this.setXRot(owner.getXRot());
                    Vec3 lookAngle = this.getLookAngle();
                    this.setDeltaMovement(lookAngle.scale(this.speed));
                }
            } else {
                this.setDeltaMovement(this.getDeltaMovement().add(0, -0.03, 0));
            }

            this.move(MoverType.SELF, this.getDeltaMovement());

            if (this.horizontalCollision || this.verticalCollision) {
                detonate();
            }
        } else {
            this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.1, this.getZ(), 0, 0, 0);
        }
    }

    public void detonate() {
        if (!this.level().isClientSide) {
            Player owner = getOwner();
            if (owner instanceof ServerPlayer sp) {
                ModMessages.sendToPlayer(new SetCameraS2CPacket(-1), sp);
            }
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), this.explosionRadius, Level.ExplosionInteraction.TNT);
            this.discard();
        }
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.hasUUID("Owner")) this.ownerUUID = tag.getUUID("Owner");
        if (tag.contains("Fuel")) this.currentFuel = tag.getInt("Fuel");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        if (this.ownerUUID != null) tag.putUUID("Owner", this.ownerUUID);
        tag.putInt("Fuel", this.currentFuel);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}
