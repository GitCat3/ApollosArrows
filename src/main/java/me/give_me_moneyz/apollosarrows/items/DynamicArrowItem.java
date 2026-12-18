package me.give_me_moneyz.apollosarrows.items;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import me.give_me_moneyz.apollosarrows.registry.ModEntityType;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;

public class DynamicArrowItem extends ArrowItem {
    public DynamicArrowItem(Properties props) {
        super(props);
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack ammoStack, LivingEntity shooter) {
        String fletching = ammoStack.getOrCreateTag().getString("fletching");
        String shaft = ammoStack.getOrCreateTag().getString("shaft");
        String point = ammoStack.getOrCreateTag().getString("point");
        String effect = ammoStack.getOrCreateTag().getString("effect");
        return new DynamicArrowEntity(ModEntityType.DYNAMIC_ARROW.get(), shooter, world, fletching, shaft, point, effect);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        if (Screen.hasShiftDown()) {
            CompoundTag tag = pStack.getOrCreateTag();
            pTooltipComponents.add(Component.translatable(tag.getString("fletching")));
            pTooltipComponents.add(Component.translatable(tag.getString("shaft")));
            pTooltipComponents.add(Component.translatable(tag.getString("point")));
            if (tag.contains("effect")) pTooltipComponents.add(Component.translatable(tag.getString("effect")));
        }
        else {
            pTooltipComponents.add(Component.literal("§7Hold Shift to See Modifiers"));
        }
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }
}