package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import java.util.Map;

public record BedrockAnimation(String name, float length, Loop loop, Map<String, BedrockTracks> bones) {
    public enum Loop { LOOP, ONCE, HOLD }
}
