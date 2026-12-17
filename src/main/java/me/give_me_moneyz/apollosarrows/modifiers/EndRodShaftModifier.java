package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.ArrowState;
import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;

public class EndRodShaftModifier implements IArrowModifier {
    @Override
    public void modify(ArrowState state, DynamicArrowEntity arrow) {
        state.noGravity = true;
    }

    @Override
    public void tick(DynamicArrowEntity arrow) {
        if (arrow.tickCount >= 120) {
            arrow.discard();
        }
    }
}
