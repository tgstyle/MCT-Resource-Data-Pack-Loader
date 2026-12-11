package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import javax.annotation.Nullable;

public record BedrockCube(float[] origin, float[] size, float[] pivot, float[] rotation, float inflate, boolean mirror, boolean hasPivot, float[] boxUv, @Nullable FaceUv[] faces) {}
