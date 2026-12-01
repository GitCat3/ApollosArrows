package me.give_me_moneyz.apollosarrows.entities;

import me.give_me_moneyz.apollosarrows.registry.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

public class DynamicArrowEntity extends AbstractArrow {

    int fletching;
    int shaft;
    int point;

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, double x, double y, double z, Level world) {
        super(entityType, x, y, z, world);
    }

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, LivingEntity shooter, Level world, int fletching, int shaft, int point) {
        super(entityType, shooter, world);
        this.fletching = fletching;
        this.shaft = shaft;
        this.point = point;
    }

    @Override
    protected ItemStack getPickupItem() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("fletching", this.fletching);
        tag.putInt("shaft", this.shaft);
        tag.putInt("point", this.point);
        ItemStack stack = new ItemStack(ModItems.DYNAMIC_ARROW.get());
        stack.setTag(tag);
        return stack;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    /*
    @Override
    protected void tickDespawn() {
        if (this.inGroundTime > 60) {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), 5.0f, false,
                    Level.ExplosionInteraction.MOB);
            this.discard();
        }
    }
     */

    @Override
    public void setDeltaMovement(Vec3 pDeltaMovement) {
        if (this.fletching == 1) {
            super.setDeltaMovement(pDeltaMovement.scale(1.1));
        }
        else {
            super.setDeltaMovement(pDeltaMovement);
        }
    }
}