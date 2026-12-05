package me.give_me_moneyz.apollosarrows.api;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.function.Supplier;

public class ArrowModifierRegistry {
    private static final Dictionary<String, Supplier<IArrowModifier>> factories = new Hashtable<>();

    public static void register(Supplier<IArrowModifier> factory, String modid, String location) {
        factories.put(modid+":"+location, factory);
    }

    public static IArrowModifier from(String location) {
        if (location == null || location.isEmpty()) return IArrowModifier.NOOP;
        Supplier<IArrowModifier> f = factories.get(location);
        return f == null ? IArrowModifier.NOOP : f.get();
    }
}