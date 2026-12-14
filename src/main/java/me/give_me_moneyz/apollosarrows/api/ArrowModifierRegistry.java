package me.give_me_moneyz.apollosarrows.api;

import net.minecraft.world.item.Item;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public class ArrowModifierRegistry {
    private static final Map<String, ModifierRecord> records = new ConcurrentHashMap<>();

    public static void register(Supplier<IArrowModifier> factory, String modid, String location, Supplier<Item> item, ModifierTypes type) {
        records.put(modid+":"+location, new ModifierRecord(factory, item, type));
    }

    public static IArrowModifier from(String location) {
        if (location == null || location.isEmpty()) return IArrowModifier.NOOP;
        Supplier<IArrowModifier> f = records.get(location).factory();
        return f == null ? IArrowModifier.NOOP : f.get();
    }

    public static Item getItemFromLocation(String location) {
        if (location == null || location.isEmpty()) throw new RuntimeException("no location specified!");
        Supplier<Item> item = records.get(location).item();
        if (item == null) {
            throw new RuntimeException("no item is registered at location " + location);
        }
        return item.get();
    }

    public static Map<String, ModifierRecord> getRecords() {
        return records;
    }
}