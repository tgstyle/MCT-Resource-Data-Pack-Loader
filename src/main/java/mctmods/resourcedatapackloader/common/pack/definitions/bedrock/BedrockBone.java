package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import java.util.List;
import javax.annotation.Nullable;

public final class BedrockBone {
    public final String name;
    @Nullable public final String parent;
    public final float[] pivot;
    public final float[] rotation;
    public final boolean mirror;
    public final float inflate;
    public final List<BedrockCube> cubes;

    public BedrockBone(String name, @Nullable String parent, float[] pivot, float[] rotation, boolean mirror, float inflate, List<BedrockCube> cubes) {
        this.name = name;
        this.parent = parent;
        this.pivot = pivot;
        this.rotation = rotation;
        this.mirror = mirror;
        this.inflate = inflate;
        this.cubes = cubes;
    }
}
