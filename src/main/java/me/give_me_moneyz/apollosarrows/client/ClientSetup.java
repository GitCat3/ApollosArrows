package me.give_me_moneyz.apollosarrows.client;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.client.model.DynamicArrowModel;
import me.give_me_moneyz.apollosarrows.client.render.*;
import me.give_me_moneyz.apollosarrows.client.screen.FletchingScreen;
import me.give_me_moneyz.apollosarrows.gui.FletchingMenu;
import me.give_me_moneyz.apollosarrows.registry.ModEntityType;
import me.give_me_moneyz.apollosarrows.registry.ModMenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import static me.give_me_moneyz.apollosarrows.ApollosArrows.LOGGER;

@Mod.EventBusSubscriber(modid = ApollosArrows.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void doSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntityType.DYNAMIC_ARROW.get(), DynamicArrowRenderer::new);
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenuTypes.FLETCHING_MENU.get(), FletchingScreen::new);
        });
    }

    @SubscribeEvent
    public static void onModelBakeEvent(ModelEvent.ModifyBakingResult event) {

        var modelResourceLocation = DynamicArrowModel.modelResourceLocation;

        BakedModel existingModel =
                event.getModels().get(modelResourceLocation);

        if (existingModel == null) {
            LOGGER.warn("Did not find the expected vanilla baked model for DynamicArrowModel in registry");

        } else if (existingModel instanceof DynamicArrowModel) {
            LOGGER.warn("Tried to replace DynamicArrowModel twice");

        } else {
            DynamicArrowModel customModel = new DynamicArrowModel(existingModel);

            event.getModels().put(modelResourceLocation, customModel);
        }
    }
}