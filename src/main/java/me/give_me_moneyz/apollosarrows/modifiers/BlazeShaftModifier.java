package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;

public class BlazeShaftModifier implements IArrowModifier {
    @Override
    public boolean onHit(DynamicArrowEntity arrow, HitResult hit) {
        if (arrow.getPointMod() instanceof ExplosivePointModifier) {
            BlockPos.betweenClosed((int)arrow.getX()-3, (int)arrow.getY()-3, (int)arrow.getZ()-3,
                    (int)arrow.getX()+3, (int)arrow.getY()+3, (int)arrow.getZ()+3).forEach((pos) -> {
                if (arrow.level().getBlockState(pos).is(Blocks.AIR) &&
                        !(arrow.level().getBlockState(pos.below()).is(Blocks.AIR) || arrow.level().getBlockState(pos.below()).is(Blocks.FIRE))) {
                    arrow.level().setBlockAndUpdate(pos, Blocks.FIRE.defaultBlockState());
                }
            });
        }
        else {
            BlockPos.betweenClosed((int)arrow.getX()-1, (int)arrow.getY()-1, (int)arrow.getZ()-1,
                    (int)arrow.getX()+1, (int)arrow.getY()+1, (int)arrow.getZ()+1).forEach((pos) -> {
                if (arrow.level().getBlockState(pos).is(Blocks.AIR) &&
                        !(arrow.level().getBlockState(pos.below()).is(Blocks.AIR) || arrow.level().getBlockState(pos.below()).is(Blocks.FIRE))) {
                    arrow.level().setBlockAndUpdate(pos, Blocks.FIRE.defaultBlockState());
                }
            });
        }
        return false;
    }

    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        arrow.discard();
        return true;
    }
}
