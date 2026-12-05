package me.give_me_moneyz.apollosarrows.api;

import java.util.Hashtable;
import java.util.Map;

public class ArrowModifierRegistry {

    private static final Map<String, IArrowModifier> modifiers = new Hashtable<>();

    public static void register(IArrowModifier modifier, String modid, String location) {
        modifiers.put(modid+":"+location, modifier);
    }

    public static IArrowModifier from(String location) {
        return modifiers.getOrDefault(location, IArrowModifier.NOOP);
    }
}
