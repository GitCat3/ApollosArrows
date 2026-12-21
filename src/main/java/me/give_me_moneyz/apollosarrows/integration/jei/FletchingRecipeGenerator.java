package me.give_me_moneyz.apollosarrows.integration.jei;

import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.api.ModifierRecord;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FletchingRecipeGenerator {

    public static List<ArrowModifierRecipe> generate() {

        List<ItemStack> fletchings = new ArrayList<>();
        List<ItemStack> shafts = new ArrayList<>();
        List<ItemStack> points = new ArrayList<>();
        List<ItemStack> effects = new ArrayList<>();

        for (Map.Entry<String, ModifierRecord> entry
                : ArrowModifierRegistry.getRecords().entrySet()) {

            var record = entry.getValue();

            ItemStack stack = new ItemStack(record.item().get());

            switch (record.type()) {
                case FLETCHING -> fletchings.add(stack);
                case SHAFT -> shafts.add(stack);
                case POINT -> points.add(stack);
                case EFFECT -> effects.add(stack);
            }
        }

        effects.add(ItemStack.EMPTY);

        List<ArrowModifierRecipe> recipes = new ArrayList<>();

        // Generate every possible combination, this is probably super jank but I lowkey don't know how else to do it
        for (ItemStack fletching : fletchings) {
            for (ItemStack shaft : shafts) {
                for (ItemStack point : points) {
                    for (ItemStack effect : effects) {

                        recipes.add(new ArrowModifierRecipe(
                                fletching.copy(),
                                shaft.copy(),
                                point.copy(),
                                effect.copy()
                        ));

                    }
                }
            }
        }

        return recipes;
    }
}