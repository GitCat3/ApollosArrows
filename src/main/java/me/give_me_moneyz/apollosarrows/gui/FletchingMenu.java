package me.give_me_moneyz.apollosarrows.gui;

import me.give_me_moneyz.apollosarrows.registry.ModMenuTypes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class FletchingMenu extends AbstractContainerMenu {

    ContainerLevelAccess access;
    Inventory playerInventory;

    public FletchingMenu(int pContainerId, Inventory pPlayerInventory) {
        this(pContainerId, pPlayerInventory, new ItemStackHandler(5), ContainerLevelAccess.NULL);
    }

    public FletchingMenu(int pContainerId, Inventory pPlayerInventory, IItemHandler dataInventory, ContainerLevelAccess access) {
        super(ModMenuTypes.FLETCHING_MENU.get(), pContainerId);
        this.access = access;
        this.playerInventory = pPlayerInventory;
        int counter = 0;
        for (int i = 8;i<=152;i+=18) {
            this.addSlot(new Slot(playerInventory, counter, i, 142));
            counter++;
        }
        for (int i = 84; i <= 120; i += 18) {
            for (int j = 8;j<=152; j+=18) {
                this.addSlot(new Slot(playerInventory, counter, j, i));
                counter++;
            }
        }
    }

    @Override
    public ItemStack quickMoveStack(Player pPlayer, int pIndex) {
        return null;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return AbstractContainerMenu.stillValid(this.access, pPlayer, Blocks.FLETCHING_TABLE);
    }
}
