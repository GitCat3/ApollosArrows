package me.give_me_moneyz.apollosarrows.events;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.gui.FletchingMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ApollosArrows.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class FletchingTableInputHandler {
    @SubscribeEvent
    public static void handleFletchingTable(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().getBlockState(event.getPos()).is(Blocks.FLETCHING_TABLE) &&
        !event.getEntity().isShiftKeyDown() || (event.getEntity().isShiftKeyDown() && event.getItemStack() == ItemStack.EMPTY)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
            if (event.getSide().isServer()) {
                event.getEntity().openMenu(new SimpleMenuProvider(
                        (pContainerId, pPlayerInventory, pPlayer) ->
                                new FletchingMenu(pContainerId, pPlayerInventory,
                                        ContainerLevelAccess.create(event.getLevel(), event.getPos())),
                        Component.translatable("menu.title.apollosarrows.fletchingmenu")));
            }
        }
    }
}
