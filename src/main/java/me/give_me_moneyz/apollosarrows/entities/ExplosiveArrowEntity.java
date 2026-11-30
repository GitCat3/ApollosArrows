package me.give_me_moneyz.apollosarrows.entities;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.registry.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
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
        return new ItemStack(ModItems.EXPLOSIVE_ARROW.get(), 1, tag);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    protected void tickDespawn() {
        if (this.inGroundTime > 60) {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), 5.0f, false,
                    Level.ExplosionInteraction.MOB);
            this.discard();
        }
    }
}