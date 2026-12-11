package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockCube;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.FaceUv;

import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) final class BedrockBox extends ModelBox {
    private static final int[][] QUAD_VERTICES = {{5, 1, 2, 6}, {0, 4, 7, 3}, {5, 4, 0, 1}, {2, 3, 7, 6}, {1, 0, 3, 2}, {4, 5, 6, 7}};
    private static final int[] FACE_QUAD = {4, 1, 5, 0, 2, 3};
    private final TexturedQuad[] quads = new TexturedQuad[6];

    BedrockBox(ModelRenderer renderer, BedrockCube cube, float[] corner, int texWidth, int texHeight) {
        super(renderer, 0, 0, corner[0], corner[1], corner[2], 0, 0, 0, 0.0F, false);
        PositionTextureVertex[] points = points(cube, corner);
        float[][] rects = rects(cube);
        for (int i = 0; i < quads.length; i++) {
            if (rects[i] == null) { continue; }
            float u1 = rects[i][0] / texWidth;
            float v1 = rects[i][1] / texHeight;
            float u2 = rects[i][2] / texWidth;
            float v2 = rects[i][3] / texHeight;
            int[] at = QUAD_VERTICES[i];
            quads[i] = new TexturedQuad(new PositionTextureVertex[] {points[at[0]].setTexturePosition(u2, v1), points[at[1]].setTexturePosition(u1, v1), points[at[2]].setTexturePosition(u1, v2), points[at[3]].setTexturePosition(u2, v2)});
            if (cube.mirror) { quads[i].flipFace(); }
        }
    }

    private static PositionTextureVertex[] points(BedrockCube cube, float[] corner) {
        float inflate = cube.inflate;
        float x1 = corner[0] - inflate;
        float y1 = corner[1] - inflate;
        float z1 = corner[2] - inflate;
        float x2 = corner[0] + cube.size[0] + inflate;
        float y2 = corner[1] + cube.size[1] + inflate;
        float z2 = corner[2] + cube.size[2] + inflate;
        if (cube.mirror) {
            float swap = x2;
            x2 = x1;
            x1 = swap;
        }
        return new PositionTextureVertex[] {
            new PositionTextureVertex(x1, y1, z1, 0.0F, 0.0F), new PositionTextureVertex(x2, y1, z1, 0.0F, 0.0F),
            new PositionTextureVertex(x2, y2, z1, 0.0F, 0.0F), new PositionTextureVertex(x1, y2, z1, 0.0F, 0.0F),
            new PositionTextureVertex(x1, y1, z2, 0.0F, 0.0F), new PositionTextureVertex(x2, y1, z2, 0.0F, 0.0F),
            new PositionTextureVertex(x2, y2, z2, 0.0F, 0.0F), new PositionTextureVertex(x1, y2, z2, 0.0F, 0.0F)};
    }

    private static float[][] rects(BedrockCube cube) {
        float[][] rects = new float[6][];
        if (cube.faces != null) {
            for (int face = 0; face < cube.faces.length; face++) {
                FaceUv uv = cube.faces[face];
                if (uv != null) { rects[FACE_QUAD[face]] = new float[] {uv.u, uv.v, uv.u + uv.w, uv.v + uv.h}; }
            }
            return rects;
        }
        float u = cube.boxUv[0];
        float v = cube.boxUv[1];
        float dx = cube.size[0];
        float dy = cube.size[1];
        float dz = cube.size[2];
        rects[0] = new float[] {u + dz + dx, v + dz, u + dz + dx + dz, v + dz + dy};
        rects[1] = new float[] {u, v + dz, u + dz, v + dz + dy};
        rects[2] = new float[] {u + dz, v, u + dz + dx, v + dz};
        rects[3] = new float[] {u + dz + dx, v + dz, u + dz + dx + dx, v};
        rects[4] = new float[] {u + dz, v + dz, u + dz + dx, v + dz + dy};
        rects[5] = new float[] {u + dz + dx + dz, v + dz, u + dz + dx + dz + dx, v + dz + dy};
        return rects;
    }

    @Override public void render(@Nonnull BufferBuilder buffer, float scale) {
        for (TexturedQuad quad : quads) {
            if (quad != null) { quad.draw(buffer, scale); }
        }
    }
}
