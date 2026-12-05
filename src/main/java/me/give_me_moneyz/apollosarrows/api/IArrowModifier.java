package me.give_me_moneyz.apollosarrows.api;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.phys.BlockHitResult;

public interface IArrowModifier {
    IArrowModifier NOOP = new IArrowModifier() {};

    default void modify(ArrowState state, DynamicArrowEntity arrow) {}

    default void tick(DynamicArrowEntity arrow) {}
    default boolean tickDespawn(DynamicArrowEntity arrow) {
        return false;
    }
    default boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        return false;
    }
}