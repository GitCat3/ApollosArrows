package me.give_me_moneyz.apollosarrows.client;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.client.render.*;
import me.give_me_moneyz.apollosarrows.registry.ModEntityType;
import me.give_me_moneyz.apollosarrows.registry.ModItems;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = ApollosArrows.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void doSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntityType.DYNAMIC_ARROW.get(), DynamicArrowRenderer::new);
        event.enqueueWork(() -> {
            ItemProperties.register(ModItems.DYNAMIC_ARROW.get(), new ResourceLocation(ApollosArrows.MODID, "arrow_type"), (pStack, pLevel, pEntity, pSeed) -> {
                int fletching = pStack.getOrCreateTag().getInt("fletching");
                int shaft = pStack.getOrCreateTag().getInt("shaft");
                int point = pStack.getOrCreateTag().getInt("point");
                int cantor1 = (int) (0.5*(fletching+shaft)*(fletching+shaft+1)+shaft);
                int cantor2 = (int) (0.5*(point+cantor1)*(point+cantor1+1)+cantor1);
                return (float) cantor2;
            });
        });
    }
}