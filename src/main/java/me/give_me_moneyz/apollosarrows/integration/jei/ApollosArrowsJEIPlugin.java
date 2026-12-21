package me.give_me_moneyz.apollosarrows.integration.jei;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public class ApollosArrowsJEIPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(ApollosArrows.MODID, "apollosarrowsjei");
    }
}
