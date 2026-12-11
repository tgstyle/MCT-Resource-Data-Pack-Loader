package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import java.util.Map;

public final class BedrockAnimation {
    public enum Loop { LOOP, ONCE, HOLD }

    public final String name;
    public final float length;
    public final Loop loop;
    public final Map<String, BedrockTracks> bones;

    public BedrockAnimation(String name, float length, Loop loop, Map<String, BedrockTracks> bones) {
        this.name = name;
        this.length = length;
        this.loop = loop;
        this.bones = bones;
    }
}
