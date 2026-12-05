package me.give_me_moneyz.apollosarrows.api;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.phys.Vec3;

public final class ArrowState {
    public Vec3 deltaMovement;
    public double baseDamage;
    public int knockback;

    public boolean noGravity;
    public boolean ignoreWater;


    public ArrowState(DynamicArrowEntity arrow) {
        this.deltaMovement = arrow.getDeltaMovement();
        this.baseDamage    = arrow.getBaseDamage();
        this.knockback     = arrow.getKnockback();
        this.noGravity     = arrow.isNoGravity();
        this.ignoreWater   = false;
    }
}