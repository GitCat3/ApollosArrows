package me.give_me_moneyz.apollosarrows.api;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public interface IArrowModifier {
    IArrowModifier NOOP = new IArrowModifier() {};

    default void modify(ArrowState state, DynamicArrowEntity arrow) {}

    default void tick(DynamicArrowEntity arrow) {}
    default void clientTick(DynamicArrowEntity arrow) {}

    default boolean tickDespawn(DynamicArrowEntity arrow) {
        return false;
    }
    default boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        return false;
    }
    default boolean onHitEntity(DynamicArrowEntity arrow, EntityHitResult hit) {
        return false;
    }

    default CompoundTag serialize() {
        return new CompoundTag();
    }

    default void deserialize(CompoundTag tag) {}
}