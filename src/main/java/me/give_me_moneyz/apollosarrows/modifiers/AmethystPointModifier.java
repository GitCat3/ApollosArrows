package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class AmethystPointModifier implements IArrowModifier {
    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        arrow.discard();
        return true;
    }

    @Override
    public boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        AABB aabb = new AABB(arrow.getX() - 5, arrow.getY() - 5, arrow.getZ() -5, arrow.getX() + 5, arrow.getY() + 5,
                arrow.getZ() + 5);
        var entities = arrow.level().getEntities(arrow, aabb);
        for (Entity entity: entities) {
            entity.hurt(new DamageSource(arrow.damageSources().arrow(arrow, arrow.getOwner()).typeHolder()), (float) arrow.getBaseDamage());
        }
        return false;
    }

    @Override
    public boolean onHitEntity(DynamicArrowEntity arrow, EntityHitResult hit) {
        AABB aabb = new AABB(arrow.getX() - 5, arrow.getY() - 5, arrow.getZ() -5, arrow.getX() + 5, arrow.getY() + 5,
                arrow.getZ() + 5);
        var entities = arrow.level().getEntities(arrow, aabb);
        for (Entity entity: entities) {
            entity.hurt(new DamageSource(arrow.damageSources().arrow(arrow, arrow.getOwner()).typeHolder()), (float) arrow.getBaseDamage());
        }
        arrow.discard();
        return true;
    }
}
