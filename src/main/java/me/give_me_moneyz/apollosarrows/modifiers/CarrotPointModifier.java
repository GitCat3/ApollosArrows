package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.phys.EntityHitResult;

public class CarrotPointModifier implements IArrowModifier {
    @Override
    public boolean onHitEntity(DynamicArrowEntity arrow, EntityHitResult hit) {
        if (hit.getEntity() instanceof Rabbit) {
            hit.getEntity().kill();
            arrow.discard();
            return true;
        }
        return false;
    }
}
