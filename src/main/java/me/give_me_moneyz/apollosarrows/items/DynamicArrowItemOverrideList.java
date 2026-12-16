
package me.give_me_moneyz.apollosarrows.items;

import me.give_me_moneyz.apollosarrows.client.model.DynamicArrowFinalizedModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class DynamicArrowItemOverrideList extends ItemOverrides {

    public DynamicArrowItemOverrideList() {
        super();
    }

    @Override
    public @Nullable BakedModel resolve(
            BakedModel pModel,
            ItemStack pStack,
            @Nullable ClientLevel pLevel,
            @Nullable LivingEntity pEntity,
            int pSeed) {

        String fletching = pStack.getOrCreateTag().getString("fletching");
        String shaft = pStack.getOrCreateTag().getString("shaft");
        String point = pStack.getOrCreateTag().getString("point");
        String effect = pStack.getOrCreateTag().getString("effect");

        return new DynamicArrowFinalizedModel(
                pModel,
                fletching,
                shaft,
                point,
                effect
        );
    }
}
