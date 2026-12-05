package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.level.Level;

public class PrismarinePointModifier implements IArrowModifier {
    @Override
    public boolean tickDespawn(DynamicArrowEntity dynamicArrowEntity) {
        if (dynamicArrowEntity.getInGroundTime() > 80) {
            dynamicArrowEntity.level().explode(dynamicArrowEntity, dynamicArrowEntity.getX(), dynamicArrowEntity.getY(),
                    dynamicArrowEntity.getZ(), 10, Level.ExplosionInteraction.MOB);
            dynamicArrowEntity.discard();
        }
        return true;
    }
}
