package me.give_me_moneyz.apollosarrows.api;

import java.util.Dictionary;
import java.util.Hashtable;

public class ArrowModifierRegistry {

    private static final Dictionary<String, IArrowModifier> modifiers = new Hashtable<>();

    public static void register(IArrowModifier modifier, String location) {
        modifiers.put(location, modifier);
    }

    public static IArrowModifier from(String location) {
        return modifiers.get(location);
    }
}
