package me.give_me_moneyz.apollosarrows.api;

import net.minecraft.world.item.Item;
import java.util.function.Supplier;

public record ModifierRecord(Supplier<IArrowModifier> factory, Supplier<Item> item, ModifierTypes type) {
}
