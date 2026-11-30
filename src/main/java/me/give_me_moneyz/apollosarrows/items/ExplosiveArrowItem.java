package me.give_me_moneyz.apollosarrows.items;

import me.give_me_moneyz.apollosarrows.entities.ExplosiveArrowEntity;
import me.give_me_moneyz.apollosarrows.registry.ModEntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ExplosiveArrowItem extends ArrowItem {
    public ExplosiveArrowItem(Properties props) {
        super(props);
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack ammoStack, LivingEntity shooter) {
        int feather = ammoStack.getOrCreateTag().getInt("feather");
        int shaft = ammoStack.getOrCreateTag().getInt("shaft");
        int head = ammoStack.getOrCreateTag().getInt("head");
        return new ExplosiveArrowEntity(ModEntityType.EXPLOSIVE_ARROW.get(), shooter, world, feather, shaft, head);
    }
}