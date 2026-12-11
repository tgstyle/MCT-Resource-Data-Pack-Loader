package mctmods.resourcedatapackloader.client.models.bedrock;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;

final class BedrockBone3d {
    private final List<ModelPart.Cube> cubes = new ArrayList<>();
    private final Map<String, ModelPart> children = new LinkedHashMap<>();
    final ModelPart part = new ModelPart(cubes, children);

    void restPose(float[] point, float[] radians) {
        part.setInitialPose(PartPose.offsetAndRotation(point[0], point[1], point[2], radians[0], radians[1], radians[2]));
        part.resetPose();
    }

    void reset() { part.resetPose(); }

    void addRotation(float[] radians) {
        part.xRot += radians[0];
        part.yRot += radians[1];
        part.zRot += radians[2];
    }

    void addPosition(float[] pixels) {
        part.x += pixels[0];
        part.y += pixels[1];
        part.z += pixels[2];
    }

    void scaleBy(float[] factors) {
        part.xScale *= factors[0];
        part.yScale *= factors[1];
        part.zScale *= factors[2];
    }

    void addCube(ModelPart.Cube cube) { cubes.add(cube); }

    void addChild(String key, BedrockBone3d child) { children.put(key, child.part); }
}
