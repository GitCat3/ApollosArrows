package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.ArrowState;
import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;

public class PhantomFletchingModifier implements IArrowModifier {
    @Override
    public void modify(ArrowState state, DynamicArrowEntity arrow) {
        state.deltaMovement = state.deltaMovement.scale(1.5);
    }
}
