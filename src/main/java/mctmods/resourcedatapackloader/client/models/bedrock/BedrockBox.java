package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockCube;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.FaceUv;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Set;
import javax.annotation.Nonnull;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Vector3f;

final class BedrockBox extends ModelPart.Cube {
    private static final int[][] QUAD_VERTICES = {{5, 1, 2, 6}, {0, 4, 7, 3}, {5, 4, 0, 1}, {2, 3, 7, 6}, {1, 0, 3, 2}, {4, 5, 6, 7}};
    private static final int[] FACE_QUAD = {4, 1, 5, 0, 2, 3};
    private static final float[][] NORMALS = {{1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, -1.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {0.0F, 0.0F, -1.0F}, {0.0F, 0.0F, 1.0F}};
    private final Quad[] quads = new Quad[6];

    private record Quad(float[][] positions, float[][] uv, float[] normal) {}

    BedrockBox(BedrockCube cube, float[] corner, int texWidth, int texHeight) {
        super(0, 0, corner[0], corner[1], corner[2], cube.size()[0], cube.size()[1], cube.size()[2], 0.0F, 0.0F, 0.0F, false, 1.0F, 1.0F, Set.of());
        float[][] points = points(cube, corner);
        float[][] rects = rects(cube);
        float side = cube.mirror() ? -1.0F : 1.0F;
        for (int i = 0; i < quads.length; i++) {
            if (rects[i] == null) { continue; }
            float u1 = rects[i][0] / texWidth;
            float v1 = rects[i][1] / texHeight;
            float u2 = rects[i][2] / texWidth;
            float v2 = rects[i][3] / texHeight;
            int[] at = QUAD_VERTICES[i];
            float[][] positions = {points[at[0]], points[at[1]], points[at[2]], points[at[3]]};
            float[][] uv = {{u2, v1}, {u1, v1}, {u1, v2}, {u2, v2}};
            if (cube.mirror()) {
                positions = reversed(positions);
                uv = reversed(uv);
            }
            quads[i] = new Quad(positions, uv, new float[] {NORMALS[i][0] * side, NORMALS[i][1], NORMALS[i][2]});
        }
    }

    private static float[][] reversed(float[][] values) { return new float[][] {values[3], values[2], values[1], values[0]}; }

    private static float[][] points(BedrockCube cube, float[] corner) {
        float inflate = cube.inflate();
        float x1 = corner[0] - inflate;
        float y1 = corner[1] - inflate;
        float z1 = corner[2] - inflate;
        float x2 = corner[0] + cube.size()[0] + inflate;
        float y2 = corner[1] + cube.size()[1] + inflate;
        float z2 = corner[2] + cube.size()[2] + inflate;
        if (cube.mirror()) {
            float swap = x2;
            x2 = x1;
            x1 = swap;
        }
        return new float[][] {{x1, y1, z1}, {x2, y1, z1}, {x2, y2, z1}, {x1, y2, z1}, {x1, y1, z2}, {x2, y1, z2}, {x2, y2, z2}, {x1, y2, z2}};
    }

    private static float[][] rects(BedrockCube cube) {
        float[][] rects = new float[6][];
        if (cube.faces() != null) {
            for (int face = 0; face < cube.faces().length; face++) {
                FaceUv uv = cube.faces()[face];
                if (uv != null) { rects[FACE_QUAD[face]] = new float[] {uv.u(), uv.v(), uv.u() + uv.w(), uv.v() + uv.h()}; }
            }
            return rects;
        }
        float u = cube.boxUv()[0];
        float v = cube.boxUv()[1];
        float dx = cube.size()[0];
        float dy = cube.size()[1];
        float dz = cube.size()[2];
        rects[0] = new float[] {u + dz + dx, v + dz, u + dz + dx + dz, v + dz + dy};
        rects[1] = new float[] {u, v + dz, u + dz, v + dz + dy};
        rects[2] = new float[] {u + dz, v, u + dz + dx, v + dz};
        rects[3] = new float[] {u + dz + dx, v + dz, u + dz + dx + dx, v};
        rects[4] = new float[] {u + dz, v + dz, u + dz + dx, v + dz + dy};
        rects[5] = new float[] {u + dz + dx + dz, v + dz, u + dz + dx + dz + dx, v + dz + dy};
        return rects;
    }

    @Override public void compile(@Nonnull PoseStack.Pose pose, @Nonnull VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        Vector3f normal = new Vector3f();
        Vector3f point = new Vector3f();
        for (Quad quad : quads) {
            if (quad == null) { continue; }
            pose.normal().transform(quad.normal()[0], quad.normal()[1], quad.normal()[2], normal);
            for (int i = 0; i < 4; i++) {
                float[] at = quad.positions()[i];
                pose.pose().transformPosition(at[0] / 16.0F, at[1] / 16.0F, at[2] / 16.0F, point);
                buffer.vertex(point.x(), point.y(), point.z(), red, green, blue, alpha, quad.uv()[i][0], quad.uv()[i][1], packedOverlay, packedLight, normal.x(), normal.y(), normal.z());
            }
        }
    }
}
