package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;

public class AmethystPointModifier implements IArrowModifier {
    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        arrow.discard();
        return true;
    }

    @Override
    public boolean onHit(DynamicArrowEntity arrow, HitResult hit) {
        AABB aabb = new AABB(arrow.getX() - 5, arrow.getY() - 5, arrow.getZ() -5, arrow.getX() + 5, arrow.getY() + 5,
                arrow.getZ() + 5);
        var entities = arrow.level().getEntities(arrow, aabb);
        for (Entity entity: entities) {
            if (entity instanceof WitherBoss) {
                if (((WitherBoss) entity).isPowered()) {
                    continue;
                }
            }
            if (arrow.getOwner() != null) {
                entity.hurt(arrow.damageSources().arrow(arrow, arrow.getOwner()), (float) arrow.getBaseDamage());
            }
            else {
                entity.hurt(arrow.damageSources().arrow(arrow, arrow), (float) arrow.getBaseDamage());
            }
        }
        arrow.discard();
        return true;
    }
}
