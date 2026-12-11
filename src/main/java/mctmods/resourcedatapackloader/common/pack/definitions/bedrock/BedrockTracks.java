package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import javax.annotation.Nullable;

public final class BedrockTracks {
    @Nullable public final BedrockChannel rotation;
    @Nullable public final BedrockChannel position;
    @Nullable public final BedrockChannel scale;

    public BedrockTracks(@Nullable BedrockChannel rotation, @Nullable BedrockChannel position, @Nullable BedrockChannel scale) {
        this.rotation = rotation;
        this.position = position;
        this.scale = scale;
    }
}
