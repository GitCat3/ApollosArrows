package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class ExplosivePointModifier implements IArrowModifier {
    @Override
    public boolean onHit(DynamicArrowEntity arrow, HitResult hit) {
        if (arrow.level().isClientSide) return false;
        var pos = hit.getLocation();
        arrow.level().explode(arrow, pos.x, pos.y, pos.z, 3, Level.ExplosionInteraction.TNT);
        if (hit instanceof EntityHitResult) {
            arrow.discard();
            return true;
        }
        return false;
    }

    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        arrow.discard();
        return true;
    }
}
