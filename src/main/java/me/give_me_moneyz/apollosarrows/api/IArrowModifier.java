package me.give_me_moneyz.apollosarrows.api;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public interface IArrowModifier {
    IArrowModifier NOOP = new IArrowModifier() {};

    /*
    This function modifies certain arrow properties, such as being affected by water or gravity
    */
    default void modify(ArrowState state, DynamicArrowEntity arrow) {}

    /*
    This function runs once per arrow tick on the server side
    */
    default void tick(DynamicArrowEntity arrow) {}

    /*
    This function runs once per arrow tick on the client
    */
    default void clientTick(DynamicArrowEntity arrow) {}

    /*
    This function runs once per tick when the arrow is in the ground on the server only, return true to cancel the
    super.tickDespawn call
    */
    default boolean tickDespawn(DynamicArrowEntity arrow) {
        return false;
    }

    /*
    This function runs when the arrow hits a block, return true to cancel the super.onHitBlock call
    */
    default boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        return false;
    }

    /*
    This function runs when the arrow hits an entity, return true to cancel the super.onHitEntity call
    */
    default boolean onHitEntity(DynamicArrowEntity arrow, EntityHitResult hit) {
        return false;
    }

    /*
    this function runs when the arrow hits either a block or an entity, return true to cancel the super.onHit call
     */
    default boolean onHit(DynamicArrowEntity arrow, HitResult hit) {
        return false;
    }

    /*
    This function serializes any arrow-independent variables, such as a counter. When the server reloads or the
    arrow data is passed to the client, this function is called
    */
    default CompoundTag serialize() {
        return new CompoundTag();
    }

    /*
    This function deserializes any arrow-independent variables, such as a counter. When the server reloads or the
    arrow data is passed to the client, this function is called
    */
    default void deserialize(CompoundTag tag) {}
}