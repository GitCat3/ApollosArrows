package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.phys.EntityHitResult;

public class ChorusFruitEffectModifier implements IArrowModifier {
    @Override
    public boolean onHitEntity(DynamicArrowEntity arrow, EntityHitResult hit) {
        if (arrow.level().isClientSide) return false;
        if (hit.getEntity() instanceof LivingEntity livingEntity) {
            var d0 = livingEntity.getX();
            var d1 = livingEntity.getY();
            var d2 = livingEntity.getZ();
            for(int i = 0; i < 16; ++i) {
                double d3 = livingEntity.getX() + (livingEntity.getRandom().nextDouble() - 0.5D) * 16.0D;
                double d4 = Mth.clamp(livingEntity.getY() + (double)(livingEntity.getRandom().nextInt(16) - 8),
                        arrow.level().getMinBuildHeight(), arrow.level().getMinBuildHeight() + ((ServerLevel)arrow.level()).getLogicalHeight() - 1);
                double d5 = livingEntity.getZ() + (livingEntity.getRandom().nextDouble() - 0.5D) * 16.0D;

                if (livingEntity.randomTeleport(d3, d4, d5, true)) {
                    SoundEvent soundevent = livingEntity instanceof Fox ? SoundEvents.FOX_TELEPORT : SoundEvents.CHORUS_FRUIT_TELEPORT;
                    arrow.level().playSound(null, d0, d1, d2, soundevent, SoundSource.PLAYERS, 1.0F, 1.0F);
                    livingEntity.playSound(soundevent, 1.0F, 1.0F);
                    break;
                }
            }
        }
        arrow.discard();
        return false;
    }
}
