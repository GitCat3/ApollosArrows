package me.give_me_moneyz.apollosarrows.integration.jei;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.registry.ModItems;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.constants.VanillaTypes;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class FletchingRecipeCategory implements IRecipeCategory<ArrowModifierRecipe> {

    public static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(ApollosArrows.MODID, "fletching");

    public static final RecipeType<ArrowModifierRecipe> RECIPE_TYPE =
            new RecipeType<>(UID, ArrowModifierRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;

    public FletchingRecipeCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(
                ResourceLocation.fromNamespaceAndPath(ApollosArrows.MODID, "textures/gui/container/fletching.png"),
                0, 0,
                176, 70
        );

        this.icon = guiHelper.createDrawableIngredient(
                VanillaTypes.ITEM_STACK,
                new ItemStack(Items.FLETCHING_TABLE)
        );
    }

    @Override
    public RecipeType<ArrowModifierRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.literal("Fletching");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(
            IRecipeLayoutBuilder builder,
            ArrowModifierRecipe recipe,
            IFocusGroup focuses
    ) {

        builder.addSlot(RecipeIngredientRole.INPUT, 13, 33)
                .addItemStack(recipe.fletching());


        builder.addSlot(RecipeIngredientRole.INPUT, 54, 33)
                .addItemStack(recipe.shaft());


        builder.addSlot(RecipeIngredientRole.INPUT, 95, 43)
                .addItemStack(recipe.point());


        builder.addSlot(RecipeIngredientRole.INPUT, 95, 24)
                .addItemStack(recipe.effect());


        builder.addSlot(RecipeIngredientRole.OUTPUT, 147, 33)
                .addItemStack(createArrow(recipe));
    }

    private ItemStack createArrow(ArrowModifierRecipe recipe) {
        ItemStack result = new ItemStack(ModItems.DYNAMIC_ARROW.get());

        var tag = result.getOrCreateTag();

        tag.putString("fletching",
                ArrowModifierRegistry.getLocationFromItem(
                        recipe.fletching().getItem()
                ));

        tag.putString("shaft",
                ArrowModifierRegistry.getLocationFromItem(
                        recipe.shaft().getItem()
                ));

        tag.putString("point",
                ArrowModifierRegistry.getLocationFromItem(
                        recipe.point().getItem()
                ));

        if (!recipe.effect().isEmpty()) {
            tag.putString("effect",
                    ArrowModifierRegistry.getLocationFromItem(
                            recipe.effect().getItem()
                    ));
        }

        return result;
    }
}