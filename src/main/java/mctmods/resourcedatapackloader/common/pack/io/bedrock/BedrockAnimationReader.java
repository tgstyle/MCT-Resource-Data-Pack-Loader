package mctmods.resourcedatapackloader.common.pack.io.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockChannel;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockTracks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public final class BedrockAnimationReader {
    private static final String HOLD = "hold_on_last_frame";
    private static final List<String> IGNORED = Collections.unmodifiableList(Arrays.asList("timeline", "sound_effects", "particle_effects", "anim_time_update", "blend_weight", "override_previous_animation", "start_delay", "loop_delay"));
    private final ResourceLocation file;
    private final Set<String> ignored = new LinkedHashSet<>();
    private boolean lerpWarned;

    private BedrockAnimationReader(ResourceLocation file) { this.file = file; }

    @Nullable public static Map<String, BedrockAnimation> read(ResourceLocation file, InputStream in) {
        BedrockAnimationReader reader = new BedrockAnimationReader(file);
        try { return reader.parse(IOUtils.toString(in, StandardCharsets.UTF_8)); }
        catch (IOException | RuntimeException ex) {
            ContentLog.LOGGER.error("Bedrock animations {} could not be read: {}", file, BedrockRefusal.reason(ex));
            return null;
        }
    }

    private Map<String, BedrockAnimation> parse(String text) {
        JsonObject root = Json.parse(text).getAsJsonObject();
        Map<String, BedrockAnimation> animations = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : Json.object(root, "animations").entrySet()) {
            lerpWarned = false;
            try { animations.put(entry.getKey(), animation(entry.getKey(), entry.getValue().getAsJsonObject())); }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Bedrock animations {} drop animation '{}': {}", file, entry.getKey(), BedrockRefusal.reason(ex)); }
        }
        if (!ignored.isEmpty()) { ContentLog.LOGGER.info("Bedrock animations {} have {}, which are read and ignored", file, ignored); }
        return animations;
    }

    private BedrockAnimation animation(String name, JsonObject json) {
        ignored.addAll(Json.present(json, IGNORED));
        Map<String, BedrockTracks> bones = new LinkedHashMap<>();
        float longest = 0.0F;
        for (Map.Entry<String, JsonElement> entry : Json.object(json, "bones").entrySet()) {
            JsonObject tracks = entry.getValue().getAsJsonObject();
            String where = "animation " + name + ", bone " + entry.getKey() + ", ";
            BedrockChannel rotation = channel(tracks, "rotation", false, where);
            BedrockChannel position = channel(tracks, "position", false, where);
            BedrockChannel scale = channel(tracks, "scale", true, where);
            longest = Math.max(longest, Math.max(last(rotation), Math.max(last(position), last(scale))));
            bones.put(entry.getKey(), new BedrockTracks(rotation, position, scale));
        }
        float length = json.has("animation_length") ? Json.getFloat(json, "animation_length", longest) : longest;
        return new BedrockAnimation(name, length, loop(json.get("loop")), Collections.unmodifiableMap(bones));
    }

    private static float last(@Nullable BedrockChannel channel) { return channel == null ? 0.0F : channel.lastTime(); }

    private static BedrockAnimation.Loop loop(@Nullable JsonElement value) {
        if (value == null) { return BedrockAnimation.Loop.ONCE; }
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (primitive.isBoolean()) { return primitive.getAsBoolean() ? BedrockAnimation.Loop.LOOP : BedrockAnimation.Loop.ONCE; }
        if (HOLD.equals(primitive.getAsString())) { return BedrockAnimation.Loop.HOLD; }
        throw new BedrockRefusal("loop must be true, false or \"" + HOLD + "\", not " + primitive);
    }

    @Nullable private BedrockChannel channel(JsonObject tracks, String key, boolean scale, String where) {
        if (!tracks.has(key)) { return null; }
        JsonElement element = tracks.get(key);
        String path = where + key;
        List<BedrockChannel.Keyframe> frames = new ArrayList<>();
        if (element.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) { frames.add(keyframe(time(entry.getKey(), path), entry.getValue(), scale, path + " at " + entry.getKey())); }
        }
        else {
            frames.add(keyframe(0.0F, element, scale, path));
        }
        if (frames.isEmpty()) { return null; }
        frames.sort((a, b) -> Float.compare(a.time, b.time));
        return new BedrockChannel(frames.toArray(new BedrockChannel.Keyframe[0]));
    }

    private static float time(String key, String path) {
        float time;
        try { time = Float.parseFloat(key.trim()); }
        catch (NumberFormatException bad) { throw new BedrockRefusal(path + ": '" + key + "' is not a time"); }
        if (Float.isNaN(time) || time < 0.0F) { throw new BedrockRefusal(path + ": '" + key + "' is not a time of zero or more seconds"); }
        return time;
    }

    private BedrockChannel.Keyframe keyframe(float time, JsonElement value, boolean scale, String where) {
        if (!value.isJsonObject()) {
            Molang.Expr[] both = values(value, scale, where);
            return new BedrockChannel.Keyframe(time, both, both, false);
        }
        JsonObject json = value.getAsJsonObject();
        if (!json.has("pre") && !json.has("post")) { throw new BedrockRefusal(where + ": has neither pre nor post"); }
        Molang.Expr[] pre = json.has("pre") ? values(json.get("pre"), scale, where) : null;
        Molang.Expr[] post = json.has("post") ? values(json.get("post"), scale, where) : null;
        String mode = Json.getString(json, "lerp_mode", "linear");
        if (!"linear".equals(mode) && !"catmullrom".equals(mode) && !lerpWarned) {
            lerpWarned = true;
            ContentLog.LOGGER.warn("Bedrock animations {}: {} uses lerp_mode '{}', which is not supported, so it is treated as linear", file, where, mode);
        }
        return new BedrockChannel.Keyframe(time, pre != null ? pre : post, post != null ? post : pre, "catmullrom".equals(mode));
    }

    private static Molang.Expr[] values(JsonElement value, boolean scale, String where) {
        if (value.isJsonArray()) {
            JsonArray array = value.getAsJsonArray();
            if (array.size() != BedrockChannel.AXES) { throw new BedrockRefusal(where + ": a value must hold " + BedrockChannel.AXES + " numbers, not " + array.size()); }
            Molang.Expr[] out = new Molang.Expr[BedrockChannel.AXES];
            for (int axis = 0; axis < out.length; axis++) { out[axis] = expr(array.get(axis), where); }
            return out;
        }
        if (!scale) { throw new BedrockRefusal(where + ": a value must be [x, y, z], only scale may be one number"); }
        Molang.Expr single = expr(value, where);
        return new Molang.Expr[] {single, single, single};
    }

    private static Molang.Expr expr(JsonElement element, String where) {
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            double number = primitive.getAsDouble();
            return c -> number;
        }
        String text = primitive.getAsString();
        try { return Molang.parse(text); }
        catch (Molang.Unsupported unsupported) { throw new BedrockRefusal(where + ": Molang '" + text + "' is not supported: " + unsupported.getMessage()); }
    }
}
