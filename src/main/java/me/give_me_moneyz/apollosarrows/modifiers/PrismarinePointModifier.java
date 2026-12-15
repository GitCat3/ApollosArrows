package me.give_me_moneyz.apollosarrows.modifiers;

import me.give_me_moneyz.apollosarrows.api.ArrowState;
import me.give_me_moneyz.apollosarrows.api.IArrowModifier;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class PrismarinePointModifier implements IArrowModifier {

    int numBounces = 1;

    @Override
    public void modify(ArrowState state, DynamicArrowEntity arrow) {
        state.ignoreWater = true;
    }

    @Override
    public boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        if(this.numBounces < 3) {
            Vec3 n = Vec3.atLowerCornerOf(hit.getDirection().getNormal());
            Vec3 v = arrow.getDeltaMovement();
            Vec3 reflected = v.subtract(n.scale(2.0 * v.dot(n))).scale(0.6);
            arrow.setPos(arrow.getX() + n.x * 0.05, arrow.getY() + n.y * 0.05, arrow.getZ() + n.z * 0.05);
            arrow.setDeltaMovement(reflected);
            this.numBounces++;
            return true;
        }
        return false;
    }

    @Override
    public CompoundTag serialize() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("numbounces", this.numBounces);
        return tag;
    }

    @Override
    public void deserialize(CompoundTag tag) {
        this.numBounces = tag.getInt("numbounces");
    }
}
