package me.give_me_moneyz.apollosarrows.registry;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.gui.FletchingMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_REGISTER = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ApollosArrows.MODID);

    public static final RegistryObject<MenuType<FletchingMenu>> FLETCHING_MENU = MENU_REGISTER.register("fletching_menu", () ->
            new MenuType(FletchingMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
