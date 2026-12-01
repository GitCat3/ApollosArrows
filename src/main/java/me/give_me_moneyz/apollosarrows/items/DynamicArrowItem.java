package me.give_me_moneyz.apollosarrows.items;

import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import me.give_me_moneyz.apollosarrows.registry.ModEntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DynamicArrowItem extends ArrowItem {
    public DynamicArrowItem(Properties props) {
        super(props);
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack ammoStack, LivingEntity shooter) {
        int fletching = ammoStack.getOrCreateTag().getInt("fletching");
        int shaft = ammoStack.getOrCreateTag().getInt("shaft");
        int point = ammoStack.getOrCreateTag().getInt("point");
        return new DynamicArrowEntity(ModEntityType.DYNAMIC_ARROW.get(), shooter, world, fletching, shaft, point);
    }
}