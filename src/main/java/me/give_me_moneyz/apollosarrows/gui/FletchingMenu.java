package me.give_me_moneyz.apollosarrows.gui;

import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.api.ModifierTypes;
import me.give_me_moneyz.apollosarrows.registry.ModItems;
import me.give_me_moneyz.apollosarrows.registry.ModMenuTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

public class FletchingMenu extends AbstractContainerMenu {

    private final ContainerLevelAccess access;
    Inventory playerInventory;
    SimpleContainer container = new SimpleContainer(4);
    ResultContainer result = new ResultContainer();

    public FletchingMenu(int pContainerId, Inventory pPlayerInventory) {
        this(pContainerId, pPlayerInventory, ContainerLevelAccess.NULL);
    }

    public FletchingMenu(int pContainerId, Inventory pPlayerInventory, ContainerLevelAccess access) {
        super(ModMenuTypes.FLETCHING_MENU.get(), pContainerId);
        this.access = access;
        this.playerInventory = pPlayerInventory;

        // Player Inventory Builder
        int counter = 0;
        for (int i = 8;i<=152;i+=18) {
            this.addSlot(new Slot(this.playerInventory, counter, i, 142));
            counter++;
        }
        for (int i = 84; i <= 120; i += 18) {
            for (int j = 8;j<=152; j+=18) {
                this.addSlot(new Slot(this.playerInventory, counter, j, i));
                counter++;
            }
        }

        this.addSlot(new FletchingInputSlot(this.container, 0, 13, 33, ModifierTypes.FLETCHING));
        this.addSlot(new FletchingInputSlot(this.container, 1, 54, 33, ModifierTypes.SHAFT));
        this.addSlot(new FletchingInputSlot(this.container, 2, 95, 43, ModifierTypes.POINT));
        this.addSlot(new FletchingInputSlot(this.container, 3, 95, 24, ModifierTypes.EFFECT));
        this.addSlot(new FletchingResultSlot(this.result, this.container, 0, 147, 33));
        this.container.addListener((pListener) -> {
            for (int i = 0;i<3;i++) {
                if (pListener.getItem(i).isEmpty()) {
                    this.result.setItem(0, ItemStack.EMPTY);
                    return;
                }
            }
            if (pListener.getItem(3).isEmpty()) {
                ItemStack resultStack = new ItemStack(ModItems.DYNAMIC_ARROW.get());
                CompoundTag tag = new CompoundTag();
                tag.putString("fletching", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(0).getItem()));
                tag.putString("shaft", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(1).getItem()));
                tag.putString("point", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(2).getItem()));
                resultStack.setTag(tag);
                this.result.setItem(0, resultStack);
            }
            else {
                ItemStack resultStack = new ItemStack(ModItems.DYNAMIC_ARROW.get());
                CompoundTag tag = new CompoundTag();
                tag.putString("fletching", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(0).getItem()));
                tag.putString("shaft", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(1).getItem()));
                tag.putString("point", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(2).getItem()));
                tag.putString("effect", ArrowModifierRegistry.getLocationFromItem(pListener.getItem(3).getItem()));
                resultStack.setTag(tag);
                this.result.setItem(0, resultStack);
            }
        });
    }

    // this was a headache
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= this.slots.size()) {
            return ItemStack.EMPTY;
        }

        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();

            if (index == 40) {
                // Output -> Player inventory (main inventory first)
                if (!this.moveItemStackTo(itemstack1, 0, 36, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(itemstack1, itemstack);

            } else if (index >= 36 && index < 40) {
                // Input -> Main inventory first, then hotbar
                if (!this.moveItemStackTo(itemstack1, 9, 36, false)) {
                    if (!this.moveItemStackTo(itemstack1, 0, 9, false)) {
                        return ItemStack.EMPTY;
                    }
                }

            } else if (index >= 0 && index < 36) {
                // Player inventory -> Input slots first
                if (!this.moveItemStackTo(itemstack1, 36, 40, false)) {

                    // Main inventory -> Hotbar
                    if (index >= 9 && index < 36) {
                        if (!this.moveItemStackTo(itemstack1, 0, 9, false)) {
                            return ItemStack.EMPTY;
                        }
                    }
                    // Hotbar -> Main inventory
                    else if (!this.moveItemStackTo(itemstack1, 9, 36, false)) {
                        return ItemStack.EMPTY;
                    }
                }

            } else {
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemstack1);
        }

        return itemstack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return AbstractContainerMenu.stillValid(this.access, pPlayer, Blocks.FLETCHING_TABLE);
    }

    @Override
    public void removed(Player pPlayer) {
        super.removed(pPlayer);
        this.access.execute((level, blockPos) -> clearContainer(pPlayer, this.container));
    }
}
