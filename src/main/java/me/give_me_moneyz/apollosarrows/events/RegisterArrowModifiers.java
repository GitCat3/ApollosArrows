package me.give_me_moneyz.apollosarrows.events;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.api.ArrowModifierRegistry;
import me.give_me_moneyz.apollosarrows.api.ModifierTypes;
import me.give_me_moneyz.apollosarrows.modifiers.*;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber(modid = ApollosArrows.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class RegisterArrowModifiers {
    @SubscribeEvent
    public static void registerArrowModifiers(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ArrowModifierRegistry.register(PrismarinePointModifier::new, ApollosArrows.MODID, "prismarine", () -> Items.PRISMARINE_SHARD,
                    ModifierTypes.POINT);
            ArrowModifierRegistry.register(SlimeEffectModifier::new, ApollosArrows.MODID, "slime", () -> Items.SLIME_BALL,
                    ModifierTypes.EFFECT);
            ArrowModifierRegistry.register(CarrotPointModifier::new, ApollosArrows.MODID, "carrot", () -> Items.CARROT,
                    ModifierTypes.POINT);
            ArrowModifierRegistry.register(AmethystPointModifier::new, ApollosArrows.MODID, "amethyst", () -> Items.AMETHYST_SHARD,
                    ModifierTypes.POINT);
            ArrowModifierRegistry.register(BlazeShaftModifier::new, ApollosArrows.MODID, "blaze", () -> Items.BLAZE_ROD,
                    ModifierTypes.SHAFT);
            ArrowModifierRegistry.register(PhantomFletchingModifier::new, ApollosArrows.MODID, "phantom", () -> Items.PHANTOM_MEMBRANE,
                    ModifierTypes.FLETCHING);
            ArrowModifierRegistry.register(EndRodShaftModifier::new, ApollosArrows.MODID, "end_rod", () -> Items.END_ROD,
                    ModifierTypes.SHAFT);
            ArrowModifierRegistry.register(ExplosivePointModifier::new, ApollosArrows.MODID, "explosive", () -> Items.FIRE_CHARGE,
                    ModifierTypes.POINT);
            ArrowModifierRegistry.register(EnderPointModifier::new, ApollosArrows.MODID, "ender", () -> Items.ENDER_PEARL,
                    ModifierTypes.POINT);
            ArrowModifierRegistry.register(EnderEyePointModifier::new, ApollosArrows.MODID, "ender_eye", () -> Items.ENDER_EYE,
                    ModifierTypes.POINT);
            ArrowModifierRegistry.register(ChorusFruitEffectModifier::new, ApollosArrows.MODID, "chorus_fruit", () -> Items.CHORUS_FRUIT,
                    ModifierTypes.EFFECT);

            ArrowModifierRegistry.register(BasicArrowModifier::new, ApollosArrows.MODID, "basic_fletching", () -> Items.FEATHER,
                    ModifierTypes.FLETCHING);
            ArrowModifierRegistry.register(BasicArrowModifier::new, ApollosArrows.MODID, "basic_shaft", () -> Items.STICK,
                    ModifierTypes.SHAFT);
            ArrowModifierRegistry.register(BasicArrowModifier::new, ApollosArrows.MODID, "basic_point", () -> Items.FLINT,
                    ModifierTypes.POINT);
        });
    }
}
