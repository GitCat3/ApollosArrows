package me.give_me_moneyz.apollosarrows.entities;

import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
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

    String fletching;
    String shaft;
    String point;
    IArrowModifier fletchingmod = null;
    IArrowModifier shaftmod = null;
    IArrowModifier pointmod = null;

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, double x, double y, double z, Level world) {
        super(entityType, x, y, z, world);
    }

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, LivingEntity shooter, Level world, String fletching, String shaft, String point) {
        super(entityType, shooter, world);
        this.fletching = fletching;
        this.shaft = shaft;
        this.point = point;
        this.fletchingmod = ArrowModifierRegistry.from(fletching);
        this.shaftmod = ArrowModifierRegistry.from(shaft);
        this.pointmod = ArrowModifierRegistry.from(point);
    }

    @Override
    protected ItemStack getPickupItem() {
        CompoundTag tag = new CompoundTag();
        tag.putString("fletching", this.fletching);
        tag.putString("shaft", this.shaft);
        tag.putString("point", this.point);
        ItemStack stack = new ItemStack(ModItems.DYNAMIC_ARROW.get());
        stack.setTag(tag);
        return stack;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    public void setDeltaMovement(Vec3 pDeltaMovement) {
        super.setDeltaMovement(pDeltaMovement);
    }

    @Override
    public void setBaseDamage(double pBaseDamage) {
        super.setBaseDamage(pBaseDamage);
    }

    @Override
    public void setKnockback(int pKnockback) {
        super.setKnockback(pKnockback);
    }

    @Override
    public void setNoGravity(boolean pNoGravity) {
        super.setNoGravity(pNoGravity);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    protected void tickDespawn() {
        super.tickDespawn();
    }
}