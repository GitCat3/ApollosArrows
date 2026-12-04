package me.give_me_moneyz.apollosarrows.client.model;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import me.give_me_moneyz.apollosarrows.items.DynamicArrowItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DynamicArrowModel implements BakedModel {

    public static final ModelResourceLocation modelResourceLocation
            = new ModelResourceLocation(ResourceLocation.fromNamespaceAndPath(ApollosArrows.MODID, "dynamic_arrow"), "inventory");

    public DynamicArrowModel(BakedModel i_baseDynamicArrowModel)
    {
        baseDynamicArrowModel = i_baseDynamicArrowModel;
        dynamicArrowItemOverrideList = new DynamicArrowItemOverrideList();
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand) {
        return baseDynamicArrowModel.getQuads(state, side, rand);
    }

    @Override
    public boolean useAmbientOcclusion() {
        return baseDynamicArrowModel.useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return baseDynamicArrowModel.isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return baseDynamicArrowModel.usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return baseDynamicArrowModel.isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return baseDynamicArrowModel.getParticleIcon();
    }

    @Override
    public ItemOverrides getOverrides() {
        return dynamicArrowItemOverrideList;
    }

    @Override
    public ItemTransforms getTransforms() {
        return baseDynamicArrowModel.getTransforms();
    }

    private BakedModel baseDynamicArrowModel;
    private DynamicArrowItemOverrideList dynamicArrowItemOverrideList;
}
