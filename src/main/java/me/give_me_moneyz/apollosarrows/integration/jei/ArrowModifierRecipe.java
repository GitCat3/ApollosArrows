package me.give_me_moneyz.apollosarrows.integration.jei;

import net.minecraft.world.item.ItemStack;

public record ArrowModifierRecipe(
        ItemStack fletching,
        ItemStack shaft,
        ItemStack point,
        ItemStack effect
) {}