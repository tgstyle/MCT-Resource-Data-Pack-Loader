package mctmods.resourcedatapackloader.common.pack.definitions.bedrock;

import java.util.List;
import javax.annotation.Nullable;

public record BedrockBone(String name, @Nullable String parent, float[] pivot, float[] rotation, boolean mirror, float inflate, List<BedrockCube> cubes) {}
