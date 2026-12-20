package me.give_me_moneyz.apollosarrows.entities;

import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.api.ArrowState;
import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.registry.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.entity.IEntityAdditionalSpawnData;
import net.minecraftforge.network.NetworkHooks;

public class DynamicArrowEntity extends AbstractArrow implements IEntityAdditionalSpawnData {

    String fletching = "";
    String shaft = "";
    String point = "";
    String effect = "";
    IArrowModifier fletchingmod = IArrowModifier.NOOP;
    IArrowModifier shaftmod = IArrowModifier.NOOP;
    IArrowModifier pointmod = IArrowModifier.NOOP;
    IArrowModifier effectmod = IArrowModifier.NOOP;
    boolean modifiersApplied = false;
    ArrowState state;

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, double x, double y, double z, Level world) {
        super(entityType, x, y, z, world);
    }

    public DynamicArrowEntity(EntityType<DynamicArrowEntity> entityType, LivingEntity shooter, Level world, String fletching, String shaft, String point, String effect) {
        super(entityType, shooter, world);
        this.fletching = fletching;
        this.shaft = shaft;
        this.point = point;
        this.effect = effect;
        this.fletchingmod = ArrowModifierRegistry.from(this.fletching);
        this.shaftmod = ArrowModifierRegistry.from(this.shaft);
        this.pointmod = ArrowModifierRegistry.from(this.point);
        this.effectmod = ArrowModifierRegistry.from(this.effect);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putString("fletching", this.fletching);
        pCompound.putString("shaft", this.shaft);
        pCompound.putString("point", this.point);
        pCompound.putString("effect", this.effect);
        pCompound.putBoolean("modifiersapplied", this.modifiersApplied);
        pCompound.put("fletchingtag", this.fletchingmod.serialize());
        pCompound.put("shafttag", this.shaftmod.serialize());
        pCompound.put("pointtag", this.pointmod.serialize());
        pCompound.put("effecttag", this.effectmod.serialize());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.fletching = pCompound.getString("fletching");
        this.shaft = pCompound.getString("shaft");
        this.point = pCompound.getString("point");
        this.effect = pCompound.getString("effect");
        this.fletchingmod = ArrowModifierRegistry.from(this.fletching);
        this.shaftmod = ArrowModifierRegistry.from(this.shaft);
        this.pointmod = ArrowModifierRegistry.from(this.point);
        this.effectmod = ArrowModifierRegistry.from(this.effect);
        this.modifiersApplied = pCompound.getBoolean("modifiersapplied");
        this.fletchingmod.deserialize(pCompound.getCompound("fletchingtag"));
        this.shaftmod.deserialize(pCompound.getCompound("shafttag"));
        this.pointmod.deserialize(pCompound.getCompound("pointtag"));
        this.effectmod.deserialize(pCompound.getCompound("effecttag"));
    }

    @Override
    protected ItemStack getPickupItem() {
        CompoundTag tag = new CompoundTag();
        tag.putString("fletching", this.fletching);
        tag.putString("shaft", this.shaft);
        tag.putString("point", this.point);
        if (!this.effect.isEmpty()) tag.putString("effect", this.effect);
        ItemStack stack = new ItemStack(ModItems.DYNAMIC_ARROW.get());
        stack.setTag(tag);
        return stack;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    public void tick() {
        if (!level().isClientSide) {
            this.state = buildState();
            if (!this.modifiersApplied) {
                this.modifiersApplied = true;
                setDeltaMovement(this.state.deltaMovement);
                setBaseDamage(this.state.baseDamage);
                setKnockback(this.state.knockback);
                super.setNoGravity(this.state.noGravity);
            }
            this.fletchingmod.tick(this);
            this.shaftmod.tick(this);
            this.pointmod.tick(this);
            this.effectmod.tick(this);
        }
        else {
            this.fletchingmod.clientTick(this);
            this.shaftmod.clientTick(this);
            this.pointmod.clientTick(this);
            this.effectmod.clientTick(this);
        }
        super.tick();
    }

    @Override
    protected void tickDespawn() {
        boolean shouldCancel = this.fletchingmod.tickDespawn(this);
        shouldCancel |= this.shaftmod.tickDespawn(this);
        shouldCancel |= this.pointmod.tickDespawn(this);
        shouldCancel |= this.effectmod.tickDespawn(this);
        if (!shouldCancel) {
            super.tickDespawn();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult pResult) {
        boolean shouldCancel = this.fletchingmod.onHitBlock(this, pResult);
        shouldCancel |= this.shaftmod.onHitBlock(this, pResult);
        shouldCancel |= this.pointmod.onHitBlock(this, pResult);
        shouldCancel |= this.effectmod.onHitBlock(this, pResult);
        if (!shouldCancel) {
            super.onHitBlock(pResult);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult pResult) {
        boolean shouldCancel = this.fletchingmod.onHitEntity(this, pResult);
        shouldCancel |= this.shaftmod.onHitEntity(this, pResult);
        shouldCancel |= this.pointmod.onHitEntity(this, pResult);
        shouldCancel |= this.effectmod.onHitEntity(this, pResult);
        if (!shouldCancel) {
            super.onHitEntity(pResult);
        }
    }

    @Override
    protected void onHit(HitResult pResult) {
        boolean shouldCancel = this.fletchingmod.onHit(this, pResult);
        shouldCancel |= this.shaftmod.onHit(this, pResult);
        shouldCancel |= this.pointmod.onHit(this, pResult);
        shouldCancel |= this.effectmod.onHit(this, pResult);
        if (!shouldCancel) {
            super.onHit(pResult);
        }
    }

    @Override
    public boolean isInWater() {
        return (this.state == null || !this.state.ignoreWater) && super.isInWater();
    }

    public IArrowModifier getFletchingMod() {
        return this.fletchingmod;
    }
    public IArrowModifier getShaftMod() {
        return this.shaftmod;
    }
    public IArrowModifier getPointMod() {
        return this.pointmod;
    }
    public IArrowModifier getEffectMod() {
        return this.effectmod;
    }

    public String getFletching() {
        return this.fletching;
    }
    public String getShaft() {
        return this.shaft;
    }
    public String getPoint() {
        return this.point;
    }

    private ArrowState buildState() {
        ArrowState s = new ArrowState(this);
        this.fletchingmod.modify(s, this);
        this.shaftmod.modify(s, this);
        this.pointmod.modify(s, this);
        this.effectmod.modify(s, this);
        return s;
    }

    public int getInGroundTime() {
        return this.inGroundTime;
    }

    public boolean getInGround() {
        return this.inGround;
    }

    @Override
    public void writeSpawnData(FriendlyByteBuf buffer) {
        buffer.writeUtf(this.fletching);
        buffer.writeUtf(this.shaft);
        buffer.writeUtf(this.point);
        buffer.writeUtf(this.effect);
        buffer.writeBoolean(this.modifiersApplied);
        buffer.writeNbt(this.fletchingmod.serialize());
        buffer.writeNbt(this.shaftmod.serialize());
        buffer.writeNbt(this.pointmod.serialize());
        buffer.writeNbt(this.effectmod.serialize());
    }

    @Override
    public void readSpawnData(FriendlyByteBuf additionalData) {
        this.fletching = additionalData.readUtf();
        this.shaft = additionalData.readUtf();
        this.point = additionalData.readUtf();
        this.effect = additionalData.readUtf();
        this.fletchingmod = ArrowModifierRegistry.from(this.fletching);
        this.shaftmod = ArrowModifierRegistry.from(this.shaft);
        this.pointmod = ArrowModifierRegistry.from(this.point);
        this.effectmod = ArrowModifierRegistry.from(this.effect);
        this.modifiersApplied = additionalData.readBoolean();
        this.fletchingmod.deserialize(additionalData.readNbt());
        this.shaftmod.deserialize(additionalData.readNbt());
        this.pointmod.deserialize(additionalData.readNbt());
        this.effectmod.deserialize(additionalData.readNbt());
    }
}