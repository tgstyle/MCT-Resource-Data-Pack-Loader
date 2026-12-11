package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockBone;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockCube;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockGeometry;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.model.geom.ModelPart;

final class BedrockModelBuilder {
    private BedrockModelBuilder() {}

    static BedrockModel build(String type, BedrockGeometry geometry, @Nullable Map<String, BedrockAnimation> animations, Map<String, String> stateMap) {
        Map<String, BedrockBone> sources = new HashMap<>();
        Map<String, BedrockBone3d> bones = new LinkedHashMap<>();
        Map<String, ModelPart> rootChildren = new LinkedHashMap<>();
        for (BedrockBone source : geometry.bones()) {
            sources.put(source.name(), source);
            BedrockBone3d bone = new BedrockBone3d();
            if (source.parent() == null) {
                bone.restPose(BedrockAxes.point(source.pivot()), BedrockAxes.rotation(source.rotation()));
                rootChildren.put(source.name(), bone.part);
            }
            else {
                bone.restPose(BedrockAxes.point(source.pivot(), sources.get(source.parent()).pivot()), BedrockAxes.rotation(source.rotation()));
                bones.get(source.parent()).addChild(source.name(), bone);
            }
            bones.put(source.name(), bone);
            int index = 0;
            for (BedrockCube cube : source.cubes()) { addCube(bone, source, cube, index++, geometry); }
        }
        return new BedrockModel(new ModelPart(List.of(), rootChildren), bones, states(type, geometry, animations, stateMap, bones));
    }

    private static void addCube(BedrockBone3d bone, BedrockBone source, BedrockCube cube, int index, BedrockGeometry geometry) {
        float[] pivot = cube.hasPivot() ? cube.pivot() : source.pivot();
        BedrockBone3d holder = bone;
        if (BedrockAxes.turned(cube.rotation())) {
            holder = new BedrockBone3d();
            holder.restPose(BedrockAxes.point(pivot, source.pivot()), BedrockAxes.rotation(cube.rotation()));
            bone.addChild(source.name() + "/cube" + index, holder);
        }
        holder.addCube(new BedrockBox(cube, BedrockAxes.corner(cube, pivot), geometry.texWidth(), geometry.texHeight()));
    }

    private static Map<String, BedrockAnimation> states(String type, BedrockGeometry geometry, @Nullable Map<String, BedrockAnimation> animations, Map<String, String> stateMap, Map<String, BedrockBone3d> bones) {
        Map<String, BedrockAnimation> states = new LinkedHashMap<>();
        if (animations == null) { return states; }
        Set<String> checked = new HashSet<>();
        for (Map.Entry<String, String> entry : stateMap.entrySet()) {
            BedrockAnimation animation = animations.get(entry.getValue());
            if (animation == null) {
                ContentLog.LOGGER.error("Entity type {} maps state {} to animation '{}', which the animations file does not have; it has {}", type, entry.getKey(), entry.getValue(), animations.keySet());
                continue;
            }
            states.put(entry.getKey(), animation);
            if (!checked.add(animation.name())) { continue; }
            for (String name : animation.bones().keySet()) {
                if (!bones.containsKey(name)) { ContentLog.LOGGER.warn("Entity type {} animation '{}' moves bone '{}', which geometry {} does not have, so it is skipped", type, animation.name(), name, geometry.id()); }
            }
        }
        return states;
    }
}
