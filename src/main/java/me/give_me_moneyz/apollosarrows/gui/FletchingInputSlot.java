package me.give_me_moneyz.apollosarrows.gui;

import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.api.ModifierRecord;
import me.give_me_moneyz.apollosarrows.api.ModifierTypes;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FletchingInputSlot extends Slot {

    private final ModifierTypes type;

    public FletchingInputSlot(Container pContainer, int pSlot, int pX, int pY, ModifierTypes type) {
        super(pContainer, pSlot, pX, pY);
        this.type = type;
    }

    @Override
    public boolean mayPlace(ItemStack pStack) {
        for (ModifierRecord record: ArrowModifierRegistry.getRecords().values()) {
            if (record.type() == this.type && record.item().get() == pStack.getItem()) {
                return true;
            }
        }
        return false;
    }
}
