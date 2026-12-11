package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import java.util.List;

public final class BedrockGeometry {
    public final String id;
    public final int texWidth;
    public final int texHeight;
    public final List<BedrockBone> bones;

    public BedrockGeometry(String id, int texWidth, int texHeight, List<BedrockBone> bones) {
        this.id = id;
        this.texWidth = texWidth;
        this.texHeight = texHeight;
        this.bones = bones;
    }
}
