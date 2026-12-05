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

    String fletching = "";
    String shaft = "";
    String point = "";
    IArrowModifier fletchingmod = IArrowModifier.NOOP;
    IArrowModifier shaftmod = IArrowModifier.NOOP;
    IArrowModifier pointmod = IArrowModifier.NOOP;
    boolean modifiersApplied = false;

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
        this.fletchingmod = ArrowModifierRegistry.from(this.fletching);
        this.shaftmod = ArrowModifierRegistry.from(this.shaft);
        this.pointmod = ArrowModifierRegistry.from(this.point);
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

    private Vec3 applyDeltaMovement(Vec3 v) {
        v = this.fletchingmod.modifyDeltaMovement(v);
        v = this.shaftmod.modifyDeltaMovement(v);
        v = this.pointmod.modifyDeltaMovement(v);
        return v;
    }

    private double applyBaseDamage(double d) {
        d = this.fletchingmod.modifyBaseDamage(d);
        d = this.shaftmod.modifyBaseDamage(d);
        d = this.pointmod.modifyBaseDamage(d);
        return d;
    }

    private int applyKnockback(int k) {
        k = this.fletchingmod.modifyKnockback(k);
        k = this.shaftmod.modifyKnockback(k);
        k = this.pointmod.modifyKnockback(k);
        return k;
    }

    private boolean applyNoGravity(boolean v) {
        return this.fletchingmod.setNoGravity(v)
                || this.shaftmod.setNoGravity(v)
                || this.pointmod.setNoGravity(v);
    }

    @Override
    public void tick() {
        if (!this.modifiersApplied && !level().isClientSide) {
            this.modifiersApplied = true;
            setDeltaMovement(applyDeltaMovement(getDeltaMovement()));
            setBaseDamage(applyBaseDamage(getBaseDamage()));
            setKnockback(applyKnockback(getKnockback()));
            super.setNoGravity(applyNoGravity(super.isNoGravity()));
        }

        if (!isRemoved()) {
            if (!level().isClientSide) {
                this.fletchingmod.tick(this);
                this.shaftmod.tick(this);
                this.pointmod.tick(this);
            }
        }
        super.tick();
    }

    @Override
    protected void tickDespawn() {
        boolean shouldCancel = fletchingmod.tickDespawn(this);
        shouldCancel = shouldCancel || shaftmod.tickDespawn(this);
        shouldCancel = shouldCancel || pointmod.tickDespawn(this);
        if (!shouldCancel) {
            super.tickDespawn();
        }
    }

    public int getInGroundTime() {
        return this.inGroundTime;
    }
}