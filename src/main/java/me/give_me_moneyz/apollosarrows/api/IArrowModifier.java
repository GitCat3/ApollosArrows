package me.give_me_moneyz.apollosarrows.api;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.phys.Vec3;

public interface IArrowModifier {

    IArrowModifier NOOP = new IArrowModifier() {};

    default Vec3 modifyDeltaMovement(Vec3 pDeltaMovement) {
        return pDeltaMovement;
    }

    default double modifyBaseDamage(double pBaseDamage) {
        return pBaseDamage;
    }

    default int modifyKnockback(int pKnockback) {
        return pKnockback;
    }

    default boolean setNoGravity(boolean pNoGravity) {
        return pNoGravity;
    }

    default void tick(DynamicArrowEntity dynamicArrowEntity) {

    }

    default boolean tickDespawn(DynamicArrowEntity dynamicArrowEntity) {
        return false;
    }
}
