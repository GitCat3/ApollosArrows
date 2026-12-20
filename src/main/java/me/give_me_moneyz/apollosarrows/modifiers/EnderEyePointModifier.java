package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.phys.AABB;

public class EnderEyePointModifier implements IArrowModifier {
    LivingEntity chosenEntity = null;
    TargetingConditions conditions = null;

    @Override
    public void tick(DynamicArrowEntity arrow) {
        if (!arrow.getInGround()) {
            if (conditions == null) {
                conditions = TargetingConditions.forNonCombat().selector((pLivingEntity) ->
                        !pLivingEntity.is(arrow.getOwner()));
            }
            if (this.chosenEntity == null) {
                if (arrow.tickCount % 5 == 0) {
                    this.chosenEntity = arrow.level().getNearestEntity(LivingEntity.class, this.conditions, null,
                            arrow.getX(), arrow.getY(), arrow.getZ(), AABB.ofSize(arrow.position(),
                                    10, 10, 10));
                }
            }
            else {
                if (!this.chosenEntity.isAlive()) {
                    this.chosenEntity = null;
                    return;
                }
                var entityPos = this.chosenEntity.getBoundingBox().getCenter();
                var dir = entityPos.subtract(arrow.position()).normalize();
                var deltaMove = arrow.getDeltaMovement();
                var currentDir = deltaMove.normalize();
                var length = deltaMove.length();
                var lerped = currentDir.lerp(dir, 0.3).normalize().multiply(length, length, length);
                arrow.setDeltaMovement(lerped);
                arrow.hurtMarked = true;
            }
        }
    }
}
