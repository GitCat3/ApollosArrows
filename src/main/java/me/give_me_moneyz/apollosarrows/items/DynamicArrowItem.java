package me.give_me_moneyz.apollosarrows.items;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import me.give_me_moneyz.apollosarrows.registry.ModEntityType;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class DynamicArrowItem extends ArrowItem {
    public DynamicArrowItem(Properties props) {
        super(props);
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack ammoStack, LivingEntity shooter) {
        String fletching = ammoStack.getOrCreateTag().getString("fletching");
        String shaft = ammoStack.getOrCreateTag().getString("shaft");
        String point = ammoStack.getOrCreateTag().getString("point");
        return new DynamicArrowEntity(ModEntityType.DYNAMIC_ARROW.get(), shooter, world, fletching, shaft, point);
    }
}