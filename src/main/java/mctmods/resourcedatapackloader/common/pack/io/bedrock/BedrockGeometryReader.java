package mctmods.resourcedatapackloader.common.pack.io.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockBone;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockCube;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockGeometry;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.FaceUv;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public final class BedrockGeometryReader {
    private static final String LIST = "minecraft:geometry";
    private static final int MIN_MAJOR = 1;
    private static final int MIN_MINOR = 12;
    private static final List<String> FACES = Collections.unmodifiableList(Arrays.asList("north", "east", "south", "west", "up", "down"));
    private static final List<String> BONE_IGNORED = Collections.unmodifiableList(Arrays.asList("locators", "binding", "reset", "neverRender"));
    private static final List<String> DESCRIPTION_IGNORED = Collections.unmodifiableList(Arrays.asList("visible_bounds_width", "visible_bounds_height", "visible_bounds_offset"));
    private static final float[] ZERO = new float[3];
    private final ResourceLocation file;
    private final Set<String> ignored = new LinkedHashSet<>();

    private BedrockGeometryReader(ResourceLocation file) { this.file = file; }

    @Nullable public static BedrockGeometry read(ResourceLocation file, InputStream in) {
        BedrockGeometryReader reader = new BedrockGeometryReader(file);
        try { return reader.parse(IOUtils.toString(in, StandardCharsets.UTF_8)); }
        catch (IOException | RuntimeException ex) {
            ContentLog.LOGGER.error("Bedrock geometry {} is refused: {}", file, BedrockRefusal.reason(ex));
            return null;
        }
    }

    private BedrockGeometry parse(String text) {
        JsonObject root = Json.parse(text).getAsJsonObject();
        String version = Json.getString(root, "format_version", "");
        if (version.isEmpty() ? hasOldKey(root) : !atLeastVersion(version)) { throw new BedrockRefusal("uses the old geometry format " + (version.isEmpty() ? "1.8.0" : version) + "; export it again as Bedrock Entity with format 1.12.0 or later"); }
        JsonArray list = Json.array(root, LIST);
        if (list.size() == 0) { throw new BedrockRefusal("has no " + LIST + " list"); }
        JsonObject geometry = list.get(0).getAsJsonObject();
        JsonObject description = Json.object(geometry, "description");
        String id = Json.getString(description, "identifier", "");
        if (list.size() > 1) { ContentLog.LOGGER.warn("Bedrock geometry {} holds {} geometries, using the first, '{}'", file, list.size(), id); }
        int width = Json.getInt(description, "texture_width", 0);
        int height = Json.getInt(description, "texture_height", 0);
        if (width <= 0 || height <= 0) { throw new BedrockRefusal("has no texture_width and texture_height in its description, so uv cannot be scaled"); }
        ignored.addAll(Json.present(description, DESCRIPTION_IGNORED));
        List<BedrockBone> bones = resolveParents(bones(Json.array(geometry, "bones")));
        if (!ignored.isEmpty()) { ContentLog.LOGGER.info("Bedrock geometry {} has {}, which are read and ignored", file, ignored); }
        return new BedrockGeometry(id, width, height, Collections.unmodifiableList(bones));
    }

    private static boolean hasOldKey(JsonObject root) {
        for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
            if (entry.getKey().startsWith("geometry.")) { return true; }
        }
        return false;
    }

    private static boolean atLeastVersion(String version) {
        String[] parts = version.split("\\.");
        if (parts.length < 2) { throw new BedrockRefusal("format_version '" + version + "' is not readable"); }
        int major = Integer.parseInt(parts[0].trim());
        int minor = Integer.parseInt(parts[1].trim());
        return major > MIN_MAJOR || major == MIN_MAJOR && minor >= MIN_MINOR;
    }

    private List<BedrockBone> bones(JsonArray array) {
        List<BedrockBone> bones = new ArrayList<>();
        Set<String> names = new HashSet<>();
        for (JsonElement element : array) {
            JsonObject json = element.getAsJsonObject();
            String name = Json.getString(json, "name", "").trim();
            if (name.isEmpty()) { throw new BedrockRefusal("has a bone with no name"); }
            if (!names.add(name)) { throw new BedrockRefusal("has two bones named '" + name + "', and animations address bones by name"); }
            try { bones.add(bone(name, json)); }
            catch (RuntimeException ex) { throw new BedrockRefusal("bone '" + name + "': " + BedrockRefusal.reason(ex)); }
        }
        return bones;
    }

    private BedrockBone bone(String name, JsonObject json) {
        String parent = Json.getString(json, "parent", "").trim();
        boolean mirror = Json.getBoolean(json, "mirror", false);
        float inflate = Json.getFloat(json, "inflate", 0.0F);
        ignored.addAll(Json.present(json, BONE_IGNORED));
        List<BedrockCube> cubes = new ArrayList<>();
        if (json.has("poly_mesh")) {
            ignored.add("poly_mesh");
            ContentLog.LOGGER.error("Bedrock geometry {} bone '{}' has a poly_mesh, which is not drawn", file, name);
        }
        else {
            for (JsonElement cube : Json.array(json, "cubes")) { cubes.add(cube(cube.getAsJsonObject(), inflate, mirror)); }
        }
        return new BedrockBone(name, parent.isEmpty() ? null : parent, vec(json, "pivot", 3, ZERO), vec(json, "rotation", 3, ZERO), mirror, inflate, Collections.unmodifiableList(cubes));
    }

    private BedrockCube cube(JsonObject json, float boneInflate, boolean boneMirror) {
        float[] origin = vec(json, "origin", 3, null);
        float[] size = vec(json, "size", 3, null);
        float[] pivot = vec(json, "pivot", 3, origin);
        float[] rotation = vec(json, "rotation", 3, ZERO);
        float inflate = json.has("inflate") ? Json.getFloat(json, "inflate", 0.0F) : boneInflate;
        boolean mirror = json.has("mirror") ? Json.getBoolean(json, "mirror", false) : boneMirror;
        JsonElement uv = json.get("uv");
        if (uv == null) { throw new BedrockRefusal("has a cube with no uv"); }
        float[] boxUv = null;
        FaceUv[] faces = null;
        if (uv.isJsonArray()) {
            boxUv = vec(json, "uv", 2, null);
        }
        else {
            faces = faceUvs(uv.getAsJsonObject());
            if (mirror) {
                ContentLog.LOGGER.warn("Bedrock geometry {} has a cube with per-face uv and mirror, which Bedrock defines for box uv only, ignoring the mirror", file);
                mirror = false;
            }
        }
        return new BedrockCube(origin, size, pivot, rotation, inflate, mirror, json.has("pivot"), boxUv, faces);
    }

    private static FaceUv[] faceUvs(JsonObject uv) {
        FaceUv[] faces = new FaceUv[FACES.size()];
        for (int i = 0; i < faces.length; i++) {
            JsonObject face = Json.objectOrNull(uv, FACES.get(i));
            if (face == null) { continue; }
            float[] origin = vec(face, "uv", 2, null);
            float[] size = vec(face, "uv_size", 2, null);
            faces[i] = new FaceUv(origin[0], origin[1], size[0], size[1]);
        }
        return faces;
    }

    private static float[] vec(JsonObject json, String key, int count, @Nullable float[] fallback) {
        if (!json.has(key)) {
            if (fallback == null) { throw new BedrockRefusal("has no '" + key + "'"); }
            return fallback.clone();
        }
        JsonArray array = json.getAsJsonArray(key);
        if (array.size() != count) { throw new BedrockRefusal("'" + key + "' must hold " + count + " numbers, not " + array.size()); }
        float[] out = new float[count];
        for (int i = 0; i < count; i++) { out[i] = array.get(i).getAsFloat(); }
        return out;
    }

    private static List<BedrockBone> resolveParents(List<BedrockBone> bones) {
        Map<String, BedrockBone> byName = new HashMap<>();
        for (BedrockBone bone : bones) { byName.put(bone.name, bone); }
        Map<String, BedrockBone> ordered = new LinkedHashMap<>();
        for (BedrockBone bone : bones) {
            List<BedrockBone> chain = new ArrayList<>();
            BedrockBone walk = bone;
            while (walk != null && !ordered.containsKey(walk.name)) {
                if (chain.size() > bones.size()) { throw new BedrockRefusal("bone '" + bone.name + "' has a parent loop"); }
                chain.add(walk);
                if (walk.parent != null && !byName.containsKey(walk.parent)) { throw new BedrockRefusal("bone '" + walk.name + "' has the missing parent '" + walk.parent + "'"); }
                walk = walk.parent == null ? null : byName.get(walk.parent);
            }
            Collections.reverse(chain);
            for (BedrockBone link : chain) { ordered.put(link.name, link); }
        }
        return new ArrayList<>(ordered.values());
    }
}
