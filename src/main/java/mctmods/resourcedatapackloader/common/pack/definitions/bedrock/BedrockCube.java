package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import javax.annotation.Nullable;

public final class BedrockCube {
    public final float[] origin;
    public final float[] size;
    public final float[] pivot;
    public final float[] rotation;
    public final float inflate;
    public final boolean mirror;
    public final boolean hasPivot;
    public final float[] boxUv;
    @Nullable public final FaceUv[] faces;

    public BedrockCube(float[] origin, float[] size, float[] pivot, float[] rotation, float inflate, boolean mirror, boolean hasPivot, float[] boxUv, @Nullable FaceUv[] faces) {
        this.origin = origin;
        this.size = size;
        this.pivot = pivot;
        this.rotation = rotation;
        this.inflate = inflate;
        this.mirror = mirror;
        this.hasPivot = hasPivot;
        this.boxUv = boxUv;
        this.faces = faces;
    }
}
