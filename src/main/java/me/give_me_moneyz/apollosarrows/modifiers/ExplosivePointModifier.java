package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

public class ExplosivePointModifier implements IArrowModifier {
    @Override
    public boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        var pos = hit.getBlockPos();
        arrow.level().explode(arrow, pos.getX(), pos.getY(), pos.getZ(), 5, Level.ExplosionInteraction.MOB);
        return false;
    }

    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        arrow.discard();
        return true;
    }
}
