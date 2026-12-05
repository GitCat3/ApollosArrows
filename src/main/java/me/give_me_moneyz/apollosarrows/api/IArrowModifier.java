package me.give_me_moneyz.apollosarrows.api;

import net.minecraft.world.phys.Vec3;

public interface IArrowModifier {

    default Vec3 modifyDeltaMovement(Vec3 pDeltaMovement) {
        return pDeltaMovement;
    }

    default double modifyBaseDamage(double pBaseDamage) {
        return pBaseDamage;
    }

    default int getPriority() {
        return 0;
    }
}
