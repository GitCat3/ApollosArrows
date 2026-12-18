package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;

public class EnderPointModifier implements IArrowModifier {
    RandomSource random = RandomSource.create();

    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        if (arrow.getOwner() != null) {
            arrow.getOwner().teleportTo(arrow.getX(), arrow.getY(), arrow.getZ());
            ServerLevel serverLevel = (ServerLevel) arrow.level();
            serverLevel.sendParticles(ParticleTypes.PORTAL, arrow.getX(), arrow.getY(), arrow.getZ(), 32, 0,
            0, 0, 10);
        }
        arrow.discard();
        return true;
    }
}
