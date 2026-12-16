package me.give_me_moneyz.apollosarrows.client.model;

import com.mojang.blaze3d.platform.NativeImage;
import me.give_me_moneyz.apollosarrows.ApollosArrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.List;

public class DynamicArrowFinalizedModel implements BakedModel {

    private static final FaceBakery FACE_BAKERY = new FaceBakery();

    private static final float LAYER_THICKNESS = 1.0F;
    private static final float CENTER_Z        = 8.0F;

    private static final float Z_MIN = CENTER_Z - LAYER_THICKNESS * 0.5F;
    private static final float Z_MAX = CENTER_Z + LAYER_THICKNESS * 0.5F;

    private static final ResourceLocation MODEL_LOCATION =
            ResourceLocation.fromNamespaceAndPath(ApollosArrows.MODID, "item/dynamic_arrow");

    private final BakedModel parentModel;
    private final BakedModel delegate;

    public DynamicArrowFinalizedModel(
            BakedModel parentModel,
            String fletching,
            String shaft,
            String point,
            String effect) {

        this.parentModel = parentModel;
        this.delegate = bakeArrowModel(fletching, shaft, point, effect);
    }

    @Override
    public List<BakedQuad> getQuads(
            @Nullable BlockState state,
            @Nullable Direction side,
            RandomSource random) {

        return delegate.getQuads(state, side, random);
    }

    private BakedModel bakeArrowModel(
            String fletching,
            String shaft,
            String point,
            String effect) {

        TextureAtlas atlas = Minecraft.getInstance()
                .getModelManager()
                .getAtlas(InventoryMenu.BLOCK_ATLAS);

        TextureAtlasSprite fletchingSprite = atlas.getSprite(getTexture("fletching", fletching));
        TextureAtlasSprite shaftSprite     = atlas.getSprite(getTexture("shaft", shaft));
        TextureAtlasSprite pointSprite     = atlas.getSprite(getTexture("point", point));
        TextureAtlasSprite effectSprite    = null;
        if (!effect.isEmpty()) effectSprite = atlas.getSprite(getTexture("effect", effect));

        SimpleBakedModel.Builder builder = new SimpleBakedModel.Builder(
                false,
                false,
                true,
                parentModel.getTransforms(),
                ItemOverrides.EMPTY
        );

        builder.particle(fletchingSprite);

        addLayer(builder, fletchingSprite, Z_MIN, Z_MAX);
        addLayer(builder, shaftSprite,     Z_MIN, Z_MAX);
        addLayer(builder, pointSprite,     Z_MIN, Z_MAX);
        if (effectSprite != null) addLayer(builder, effectSprite,    Z_MIN, Z_MAX);

        return builder.build();
    }

    private void addLayer(
            SimpleBakedModel.Builder builder,
            TextureAtlasSprite sprite,
            float zMin,
            float zMax) {

        addQuad(builder, sprite,
                0, 0, zMin, 16, 16, zMax,
                Direction.SOUTH,
                0, 0, 16, 16);

        addQuad(builder, sprite,
                0, 0, zMin, 16, 16, zMax,
                Direction.NORTH,
                16, 0, 0, 16);

        SpriteContents contents = sprite.contents();
        NativeImage image = contents.getOriginalImage();
        if (image == null) {
            return;
        }

        int width  = image.getWidth();
        int height = image.getHeight();

        for (int py = 0; py < height; py++) {
            for (int px = 0; px < width; px++) {
                if (!isOpaque(image, px, py)) {
                    continue;
                }

                float xMin = (px * 16.0F) / width;
                float xMax = ((px + 1) * 16.0F) / width;
                float yMin = 16.0F - ((py + 1) * 16.0F) / height;
                float yMax = 16.0F - (py * 16.0F) / height;

                float uMin = (px * 16.0F) / width;
                float uMax = ((px + 1) * 16.0F) / width;
                float vMin = (py * 16.0F) / height;
                float vMax = ((py + 1) * 16.0F) / height;

                boolean clearAbove = py == 0            || !isOpaque(image, px, py - 1);
                boolean clearBelow = py == height - 1   || !isOpaque(image, px, py + 1);
                boolean clearLeft  = px == 0            || !isOpaque(image, px - 1, py);
                boolean clearRight = px == width - 1    || !isOpaque(image, px + 1, py);

                if (clearAbove) {
                    addQuad(builder, sprite,
                            xMin, yMax, zMin, xMax, yMax, zMax,
                            Direction.UP,
                            uMin, vMin, uMax, vMax);
                }
                if (clearBelow) {
                    addQuad(builder, sprite,
                            xMin, yMin, zMin, xMax, yMin, zMax,
                            Direction.DOWN,
                            uMin, vMin, uMax, vMax);
                }
                if (clearLeft) {
                    addQuad(builder, sprite,
                            xMin, yMin, zMin, xMin, yMax, zMax,
                            Direction.WEST,
                            uMin, vMin, uMax, vMax);
                }
                if (clearRight) {
                    addQuad(builder, sprite,
                            xMax, yMin, zMin, xMax, yMax, zMax,
                            Direction.EAST,
                            uMin, vMin, uMax, vMax);
                }
            }
        }
    }

    private static boolean isOpaque(NativeImage image, int x, int y) {
        return ((image.getPixelRGBA(x, y) >>> 24) & 0xFF) != 0;
    }

    private void addQuad(
            SimpleBakedModel.Builder builder,
            TextureAtlasSprite sprite,
            float x0, float y0, float z0,
            float x1, float y1, float z1,
            Direction face,
            float u1, float v1, float u2, float v2) {

        Vector3f from = new Vector3f(x0, y0, z0);
        Vector3f to   = new Vector3f(x1, y1, z1);

        BlockFaceUV uv = new BlockFaceUV(new float[]{u1, v1, u2, v2}, 0);
        BlockElementFace elementFace = new BlockElementFace(
                null, BlockElementFace.NO_TINT, "#texture", uv);

        BakedQuad quad = FACE_BAKERY.bakeQuad(
                from, to, elementFace, sprite, face,
                BlockModelRotation.X0_Y0, null, false, MODEL_LOCATION);

        builder.addCulledFace(face, quad);
    }

    private ResourceLocation getTexture(String type, String id) {

        if (id.isBlank()) {
            return ResourceLocation.fromNamespaceAndPath(
                    ApollosArrows.MODID,
                    "item/" + type + "/basic_" + type
            );
        }

        var idModId = id.split(":")[0];
        var idName = id.split(":")[1];

        return ResourceLocation.fromNamespaceAndPath(
                idModId,
                "item/" + type + "/" + idName
        );
    }

    @Override
    public boolean useAmbientOcclusion() { return false; }

    @Override
    public boolean isGui3d() { return true; }

    @Override
    public boolean usesBlockLight() { return false; }

    @Override
    public boolean isCustomRenderer() { return false; }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return delegate.getParticleIcon();
    }

    @Override
    public ItemTransforms getTransforms() {
        return parentModel.getTransforms();
    }

    @Override
    public ItemOverrides getOverrides() {
        return ItemOverrides.EMPTY;
    }
}