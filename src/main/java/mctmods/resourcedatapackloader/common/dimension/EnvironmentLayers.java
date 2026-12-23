package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

final class EnvironmentLayers {
    static final String LAYERED_KEY = "layered";
    static final String FADE_KEY = "fade";
    private static final int MAX_FADE = 1200;
    private static final List<String> BLOCKS = List.of("sky", "ambience");
    private static final String SKY_EVENTS = "skyEvents";
    private static final String TIME = "time";
    private static final String WINDOWS = "windows";
    private static final Set<DimensionDef> LAYERED = Collections.newSetFromMap(new IdentityHashMap<>());
    private static final Map<DimensionDef, Map<String, DimensionDef>> COMBOS = new IdentityHashMap<>();
    private static final Map<DimensionDef, Integer> FADES = new IdentityHashMap<>();

    private EnvironmentLayers() {}

    static boolean layered(DimensionDef set) { return LAYERED.contains(set); }

    static boolean settings(String owner, JsonObject environment, DimensionDef set) {
        JsonElement flag = environment.get(LAYERED_KEY);
        boolean overlaid = false;
        if (flag != null && Json.isBoolean(flag)) { overlaid = flag.getAsBoolean(); }
        else if (flag != null) { ContentLog.LOGGER.error("{} gives layered that is not true or false, ignoring it", owner); }
        if (overlaid) { LAYERED.add(set); }
        JsonElement fade = environment.get(FADE_KEY);
        Integer ticks = fade == null ? null : Json.whole(fade, 0, MAX_FADE);
        if (fade != null && ticks == null) { ContentLog.LOGGER.error("{} gives fade that is not a whole number of 0 to {}, ignoring it", owner, MAX_FADE); }
        if (ticks != null && ticks > 0) { FADES.put(set, ticks); }
        return overlaid;
    }

    static int fade(DimensionDef now, @Nullable DimensionDef was) {
        Integer ticks = FADES.get(now);
        if (ticks == null && was != null) { ticks = FADES.get(was); }
        return ticks == null ? 0 : ticks;
    }

    static void join(DimensionDef set, String whole, DimensionDef combo) {
        COMBOS.computeIfAbsent(set, ignored -> new LinkedHashMap<>()).put(whole, combo);
        Integer ticks = FADES.get(set);
        if (ticks != null) { FADES.put(combo, ticks); }
    }

    static DimensionDef over(DimensionDef set, String whole, boolean barred) {
        Map<String, DimensionDef> combos = barred ? null : COMBOS.get(set);
        DimensionDef combo = combos == null ? null : combos.get(whole);
        return combo == null ? set : combo;
    }

    @Nullable static JsonElement merged(JsonObject whole, JsonObject layer, String key) {
        JsonElement held = whole.get(key);
        JsonElement given = layer.get(key);
        if (held == null || given == null || !held.isJsonObject() || !given.isJsonObject()) { return null; }
        JsonObject copy = held.getAsJsonObject().deepCopy();
        for (Map.Entry<String, JsonElement> entry : given.getAsJsonObject().entrySet()) { put(copy, entry.getKey(), entry.getValue()); }
        return copy;
    }

    static void layer(String owner, JsonObject into, JsonObject environment, boolean quiet) {
        for (Map.Entry<String, JsonElement> block : environment.entrySet()) {
            if (ContentEnvironments.OWN_BLOCKS.contains(block.getKey())) { continue; }
            if (SKY_EVENTS.equals(block.getKey()) && block.getValue().isJsonArray()) {
                into.add(SKY_EVENTS, block.getValue());
                continue;
            }
            if (TIME.equals(block.getKey()) && block.getValue().isJsonObject()) {
                windows(owner, into, block.getValue().getAsJsonObject(), quiet);
                continue;
            }
            if (!BLOCKS.contains(block.getKey()) || !block.getValue().isJsonObject()) {
                if (!quiet) { ContentLog.LOGGER.error("{} gives '{}', which an environment cannot change, ignoring it", owner, block.getKey()); }
                continue;
            }
            if (!into.has(block.getKey()) || !into.get(block.getKey()).isJsonObject()) { into.add(block.getKey(), new JsonObject()); }
            JsonObject held = into.getAsJsonObject(block.getKey());
            for (Map.Entry<String, JsonElement> entry : block.getValue().getAsJsonObject().entrySet()) {
                if ("sky".equals(block.getKey()) && ContentEnvironments.FIXED.contains(entry.getKey())) {
                    if (!quiet) { ContentLog.LOGGER.error("{} gives sky.{}, which is set once when the world loads, ignoring it", owner, entry.getKey()); }
                }
                else {
                    put(held, entry.getKey(), entry.getValue());
                    if (!quiet) { VanillaClients.clientDrawn(owner, block.getKey() + "." + entry.getKey()); }
                }
            }
        }
    }

    private static void windows(String owner, JsonObject into, JsonObject time, boolean quiet) {
        if (!quiet) { VanillaClients.clientDrawn(owner, TIME); }
        for (Map.Entry<String, JsonElement> entry : time.entrySet()) {
            if (!WINDOWS.equals(entry.getKey()) || !entry.getValue().isJsonArray()) {
                if (!quiet) { ContentLog.LOGGER.error("{} gives time.{}, which an environment cannot change, ignoring it", owner, entry.getKey()); }
                continue;
            }
            JsonObject held = into.has(TIME) && into.get(TIME).isJsonObject() ? into.getAsJsonObject(TIME) : new JsonObject();
            JsonArray merged = new JsonArray();
            entry.getValue().getAsJsonArray().forEach(merged::add);
            if (held.has(WINDOWS) && held.get(WINDOWS).isJsonArray()) { held.getAsJsonArray(WINDOWS).forEach(merged::add); }
            held.add(WINDOWS, merged);
            into.add(TIME, held);
        }
    }

    private static void put(JsonObject into, String key, JsonElement value) {
        JsonElement held = into.get(key);
        if (held == null || !held.isJsonObject() || !value.isJsonObject()) {
            into.add(key, value);
            return;
        }
        for (Map.Entry<String, JsonElement> entry : value.getAsJsonObject().entrySet()) { put(held.getAsJsonObject(), entry.getKey(), entry.getValue()); }
    }
}
