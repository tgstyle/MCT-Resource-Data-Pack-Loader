package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockBone;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockCube;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockGeometry;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) final class BedrockModelBuilder {
    private BedrockModelBuilder() {}

    static BedrockModel build(String type, BedrockGeometry geometry, @Nullable Map<String, BedrockAnimation> animations, Map<String, String> stateMap) {
        BedrockModel model = new BedrockModel(geometry.texWidth, geometry.texHeight);
        Map<String, BedrockBone> sources = new HashMap<>();
        Map<String, BedrockBone3d> bones = new LinkedHashMap<>();
        List<BedrockBone3d> roots = new ArrayList<>();
        for (BedrockBone source : geometry.bones) {
            sources.put(source.name, source);
            BedrockBone3d bone = new BedrockBone3d(model, source.name);
            bone.restRotation(BedrockAxes.rotation(source.rotation));
            if (source.parent == null) {
                bone.rest(BedrockAxes.point(source.pivot));
                roots.add(bone);
            }
            else {
                bone.rest(BedrockAxes.point(source.pivot, sources.get(source.parent).pivot));
                bones.get(source.parent).addChild(bone);
            }
            bones.put(source.name, bone);
            for (BedrockCube cube : source.cubes) { addCube(model, bone, source, cube, geometry); }
        }
        model.install(roots, bones, states(type, geometry, animations, stateMap, bones));
        return model;
    }

    private static void addCube(BedrockModel model, BedrockBone3d bone, BedrockBone source, BedrockCube cube, BedrockGeometry geometry) {
        float[] pivot = cube.hasPivot ? cube.pivot : source.pivot;
        BedrockBone3d holder = bone;
        if (BedrockAxes.turned(cube.rotation)) {
            holder = new BedrockBone3d(model, source.name + "/cube");
            holder.rest(BedrockAxes.point(pivot, source.pivot));
            holder.restRotation(BedrockAxes.rotation(cube.rotation));
            bone.addChild(holder);
        }
        holder.cubeList.add(new BedrockBox(holder, cube, BedrockAxes.corner(cube, pivot), geometry.texWidth, geometry.texHeight));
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
            if (!checked.add(animation.name)) { continue; }
            for (String name : animation.bones.keySet()) {
                if (!bones.containsKey(name)) { ContentLog.LOGGER.warn("Entity type {} animation '{}' moves bone '{}', which geometry {} does not have, so it is skipped", type, animation.name, name, geometry.id); }
            }
        }
        return states;
    }
}
