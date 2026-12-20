package me.give_me_moneyz.apollosarrows.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import me.give_me_moneyz.apollosarrows.entities.DynamicArrowEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class DynamicArrowRenderer extends ArrowRenderer<DynamicArrowEntity> {

    int type = 0;

    public DynamicArrowRenderer(EntityRendererProvider.Context manager) {
        super(manager);
    }

    public ResourceLocation getTextureLocation(DynamicArrowEntity arrow) {
        switch (this.type) {
            case 0 -> {
                var modid = arrow.getFletching().split(":")[0];
                return ResourceLocation.fromNamespaceAndPath(modid,
                        "textures/entity/fletching/"+arrow.getFletching().split(":")[1]+".png");
            }
            case 1 -> {
                var modid = arrow.getShaft().split(":")[0];
                return ResourceLocation.fromNamespaceAndPath(modid,
                        "textures/entity/shaft/"+arrow.getShaft().split(":")[1]+".png");
            }
            case 2 -> {
                var modid = arrow.getPoint().split(":")[0];
                return ResourceLocation.fromNamespaceAndPath(modid,
                        "textures/entity/point/"+arrow.getPoint().split(":")[1]+".png");
            }
        }
        return null;
    }

    @Override
    public void render(DynamicArrowEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        this.type = 0;
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
        this.type = 1;
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
        this.type = 2;
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}