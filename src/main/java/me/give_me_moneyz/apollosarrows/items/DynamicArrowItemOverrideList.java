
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

        int fletching = pStack.getOrCreateTag().getInt("fletching");
        int shaft = pStack.getOrCreateTag().getInt("shaft");
        int point = pStack.getOrCreateTag().getInt("point");

        return new DynamicArrowFinalizedModel(
                pModel,
                fletching,
                shaft,
                point
        );
    }
}
