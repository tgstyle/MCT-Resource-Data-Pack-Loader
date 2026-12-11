package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockCube;

final class BedrockAxes {
    private static final float HEIGHT = 24.0F;
    private static final float RADIANS = (float) Math.PI / 180.0F;

    private BedrockAxes() {}

    static float[] point(float[] pivot) { return new float[] {pivot[0], HEIGHT - pivot[1], pivot[2]}; }

    static float[] point(float[] pivot, float[] parent) { return new float[] {pivot[0] - parent[0], parent[1] - pivot[1], pivot[2] - parent[2]}; }

    static float[] corner(BedrockCube cube, float[] pivot) { return new float[] {cube.origin()[0] - pivot[0], pivot[1] - cube.origin()[1] - cube.size()[1], cube.origin()[2] - pivot[2]}; }

    static float[] rotation(float[] degrees) { return new float[] {degrees[0] * RADIANS, degrees[1] * RADIANS, degrees[2] * RADIANS}; }

    static float[] position(float[] pixels) { return new float[] {pixels[0], -pixels[1], pixels[2]}; }

    static boolean turned(float[] degrees) { return degrees[0] != 0.0F || degrees[1] != 0.0F || degrees[2] != 0.0F; }
}
