package me.give_me_moneyz.apollosarrows.gui;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FletchingResultSlot extends Slot {
    private final Container inputContainer;

    public FletchingResultSlot(Container pContainer, Container pInputContainer, int pSlot, int pX, int pY) {
        super(pContainer, pSlot, pX, pY);
        this.inputContainer = pInputContainer;
    }

    @Override
    public boolean mayPlace(ItemStack pStack) {
        return false;
    }

    @Override
    public void onTake(Player pPlayer, ItemStack pStack) {
        inputContainer.removeItem(0, 1);
        inputContainer.removeItem(1, 1);
        inputContainer.removeItem(2, 1);
        inputContainer.removeItem(3, 1);
        super.onTake(pPlayer, pStack);
    }
}
