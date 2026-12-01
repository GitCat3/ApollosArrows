
package me.give_me_moneyz.apollosarrows.client.model;

import me.give_me_moneyz.apollosarrows.ApollosArrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Finalised chessboard model.
 *
 * Contains:
 * 1) The parent model (the chessboard itself).
 * 2) The number of chess pieces to render.
 *
 * Chess piece geometry is generated once and cached.
 */
public class DynamicArrowFinalizedModel implements BakedModel {

    private static final int PIECES_PER_ROW = 8;
    private static final int NUMBER_OF_ROWS = 8;
    private static final int MAX_NUMBER_OF_PIECES = 64;

    private static final float ITEM_THICKNESS = 1.0F / 16.0F;
    private static final float ITEM_Z_CENTRE = 0.5F;
    private static final float PIECE_SIZE_FRACTION = 0.75F;
    private static final float OVERLAP = 0.001F;

    private static final FaceBakery FACE_BAKERY = new FaceBakery();

    private static final ResourceLocation PIECE_TEXTURE =
            new ResourceLocation("minecraft", "block/diamond_block");

    private static final ResourceLocation MODEL_LOCATION =
            new ResourceLocation(ApollosArrows.MODID, "item/chessboard");

    private final BakedModel parentModel;
    private final List<BakedQuad> chessPieceQuads;

    public DynamicArrowFinalizedModel(
            BakedModel parentModel,
            int numberOfChessPieces) {

        this.parentModel = parentModel;
        this.chessPieceQuads = getChessPiecesQuads(numberOfChessPieces);
    }

    /**
     * Returns the quads used to render the chessboard.
     * Chess pieces are only added when side == null.
     */
    @Override
    public List<BakedQuad> getQuads(
            @Nullable BlockState state,
            @Nullable Direction side,
            RandomSource random) {

        List<BakedQuad> quads = new ArrayList<>(
                parentModel.getQuads(state, side, random));

        if (side == null) {
            quads.addAll(chessPieceQuads);
        }

        return quads;
    }

    @Override
    public boolean useAmbientOcclusion() {
        return parentModel.useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return parentModel.isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return parentModel.usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return parentModel.isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return parentModel.getParticleIcon();
    }

    @Override
    public ItemTransforms getTransforms() {
        return parentModel.getTransforms();
    }

    @Override
    public ItemOverrides getOverrides() {
        return ItemOverrides.EMPTY;
    }

    /**
     * Generates the chess piece quads.
     *
     * Each piece consists of two quads:
     * one on the south face and one on the north face.
     */
    private List<BakedQuad> getChessPiecesQuads(int numberOfPieces) {

        if (numberOfPieces < 1 ||
                numberOfPieces > MAX_NUMBER_OF_PIECES) {
            return Collections.emptyList();
        }

        TextureAtlas atlas = Minecraft.getInstance()
                .getModelManager()
                .getAtlas(InventoryMenu.BLOCK_ATLAS);

        TextureAtlasSprite texture = atlas.getSprite(PIECE_TEXTURE);

        float pieceWidth =
                PIECE_SIZE_FRACTION / PIECES_PER_ROW;

        float pieceHeight =
                PIECE_SIZE_FRACTION / NUMBER_OF_ROWS;

        // Preserve the thickness of a generated item model.
        float zMin = ITEM_Z_CENTRE - ITEM_THICKNESS / 2.0F - OVERLAP;
        float zMax = ITEM_Z_CENTRE + ITEM_THICKNESS / 2.0F + OVERLAP;

        List<BakedQuad> quads =
                new ArrayList<>(numberOfPieces * 2);

        for (int i = 0; i < numberOfPieces; ++i) {

            int row = i / PIECES_PER_ROW;
            int col = i % PIECES_PER_ROW;

            float centreX = (col + 0.5F) / PIECES_PER_ROW;
            float centreY = (row + 0.5F) / NUMBER_OF_ROWS;

            float xMin = centreX - pieceWidth / 2.0F;
            float xMax = centreX + pieceWidth / 2.0F;

            float yMin = centreY - pieceHeight / 2.0F;
            float yMax = centreY + pieceHeight / 2.0F;

            Direction[] faces = {
                    Direction.SOUTH,
                    Direction.NORTH,
                    Direction.EAST,
                    Direction.WEST,
                    Direction.UP,
                    Direction.DOWN
            };

            for (Direction face : faces) {
                quads.add(createBakedQuadForFace(
                        xMin, yMin, zMin,
                        xMax, yMax, zMax,
                        texture,
                        face
                ));
            }
        }

        return quads;
    }

    /**
     * Creates a baked quad using Minecraft's FaceBakery.
     *
     * Coordinates supplied to FaceBakery are in the range 0-16.
     * Our positions are in the range 0-1, so they are multiplied by 16.
     */
    private BakedQuad createBakedQuadForFace(
            float xMin,
            float yMin,
            float zMin,
            float xMax,
            float yMax,
            float zMax,
            TextureAtlasSprite texture,
            Direction face) {

        // Convert normalized coordinates into model coordinates.
        org.joml.Vector3f from = new org.joml.Vector3f(
                xMin * 16.0F,
                yMin * 16.0F,
                zMin * 16.0F
        );

        org.joml.Vector3f to = new org.joml.Vector3f(
                xMax * 16.0F,
                yMax * 16.0F,
                zMax * 16.0F
        );

        // Use the entire texture.
        BlockFaceUV uv = new BlockFaceUV(
                new float[]{0, 0, 16, 16},
                0
        );

        BlockElementFace elementFace = new BlockElementFace(
                null,
                BlockElementFace.NO_TINT,
                "#texture",
                uv
        );

        return FACE_BAKERY.bakeQuad(
                from,
                to,
                elementFace,
                texture,
                face,
                BlockModelRotation.X0_Y0,
                null,
                true,
                MODEL_LOCATION
        );
    }
}
