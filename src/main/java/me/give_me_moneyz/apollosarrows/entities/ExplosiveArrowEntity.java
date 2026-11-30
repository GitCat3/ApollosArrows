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

public class ExplosiveArrowEntity extends AbstractArrow {

    int feather;
    int shaft;
    int head;

    public ExplosiveArrowEntity(EntityType<ExplosiveArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public ExplosiveArrowEntity(EntityType<ExplosiveArrowEntity> entityType, double x, double y, double z, Level world) {
        super(entityType, x, y, z, world);
    }

    public ExplosiveArrowEntity(EntityType<ExplosiveArrowEntity> entityType, LivingEntity shooter, Level world, int feather, int shaft, int head) {
        super(entityType, shooter, world);
        this.feather = feather;
        this.shaft = shaft;
        this.head = head;
    }

    @Override
    protected ItemStack getPickupItem() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("feather", this.feather);
        tag.putInt("shaft", this.shaft);
        tag.putInt("head", this.head);
        ItemStack stack = new ItemStack(ModItems.EXPLOSIVE_ARROW.get());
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
        if (this.feather == 1) {
            super.setDeltaMovement(pDeltaMovement.scale(1.1));
        }
        else {
            super.setDeltaMovement(pDeltaMovement);
        }
    }
}