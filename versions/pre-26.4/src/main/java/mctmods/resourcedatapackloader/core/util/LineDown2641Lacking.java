package mctmods.resourcedatapackloader.core.util;

import static mctmods.resourcedatapackloader.core.util.IdNames.MINECRAFT;
import static mctmods.resourcedatapackloader.core.util.IdNames.namespaced;
import static mctmods.resourcedatapackloader.core.util.json.Json.text;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

final class LineDown2641Lacking {
    private static final String TABLE = "/assets/resourcedatapackloader/port/vanilla2641.json";
    private static final String CONFIGURED = "worldgen/configured_feature";
    private static final String PLACED = "worldgen/placed_feature";
    private static final String BIOME = "worldgen/biome";
    private static final String NOISE = "worldgen/noise";
    private static final String MATERIAL_RULE = "worldgen/material_rule";
    private static final Set<String> ENCLOSING = Set.of("then_run", "if_true", "invert");
    private static final Set<String> LACKING_ENTITIES = Set.of(MINECRAFT + "frostbite");
    private static final String FEATURES = "features";
    private static final String VALUES = "values";
    @Nullable private static Map<String, Set<String>> lacking;

    private LineDown2641Lacking() {}

    static JsonElement data(JsonElement json, String path, ILineNote note) {
        JsonElement out = walk(json, path, note);
        return out == null ? json : out;
    }

    @Nullable private static JsonElement walk(JsonElement element, String path, ILineNote note) {
        if (element.isJsonArray()) {
            JsonArray out = new JsonArray();
            for (JsonElement item : element.getAsJsonArray()) {
                JsonElement held = walk(item, path, note);
                if (held != null) { out.add(held); }
            }
            return out;
        }
        if (!element.isJsonObject()) { return element; }
        JsonObject in = element.getAsJsonObject();
        JsonObject out = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : in.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            String folder = folder(key, in);
            if (folder != null && Json.isString(value) && lacks(folder, value.getAsString(), note)) {
                String id = value.getAsString();
                if (CONFIGURED.equals(folder) || PLACED.equals(folder)) {
                    note.accept("names the " + tail(folder) + " " + id + ", which 26.3 does not have, so it places nothing");
                    out.add(key, standIn(folder));
                    continue;
                }
                note.accept("names the " + tail(folder) + " " + id + ", which 26.3 does not have, so " + (ENCLOSING.contains(key) ? "the rule holding it is" : "it is") + " dropped");
                if (!"biomes".equals(key) && !"material_rule".equals(key)) { return null; }
                continue;
            }
            if (value.isJsonArray()) { value = filtered(key, value.getAsJsonArray(), in, path, note); }
            else if ("spawners".equals(key) && value.isJsonObject() && path.startsWith(BIOME + "/")) { value = spawners(value.getAsJsonObject(), note); }
            JsonElement held = walk(value, path, note);
            if (held == null && ENCLOSING.contains(key)) { return null; }
            if (held != null) { out.add(key, held); }
        }
        return out;
    }

    private static JsonArray filtered(String key, JsonArray items, JsonObject owner, String path, ILineNote note) {
        String folder = listed(key, owner, path);
        if (folder == null) { return items; }
        JsonArray out = new JsonArray();
        for (JsonElement item : items) {
            if (item.isJsonArray()) {
                out.add(filtered(key, item.getAsJsonArray(), owner, path, note));
                continue;
            }
            String id = idOf(item);
            if (id != null && lacks(folder, id, note)) { note.accept("names the " + tail(folder) + " " + id + ", which 26.3 does not have, so it is dropped"); }
            else { out.add(item); }
        }
        return out;
    }

    private static JsonObject spawners(JsonObject categories, ILineNote note) {
        JsonObject out = new JsonObject();
        for (Map.Entry<String, JsonElement> category : categories.entrySet()) {
            if (!category.getValue().isJsonArray()) {
                out.add(category.getKey(), category.getValue());
                continue;
            }
            JsonArray kept = new JsonArray();
            for (JsonElement spawner : category.getValue().getAsJsonArray()) {
                String type = spawner.isJsonObject() ? namespaced(text(spawner.getAsJsonObject(), "type")) : "";
                if (LACKING_ENTITIES.contains(type)) { note.accept("spawns the entity " + type + ", which 26.3 does not have, so it is dropped"); }
                else { kept.add(spawner); }
            }
            out.add(category.getKey(), kept);
        }
        return out;
    }

    @Nullable private static String idOf(JsonElement item) {
        if (Json.isString(item)) { return item.getAsString(); }
        return item.isJsonObject() && item.getAsJsonObject().has("id") && Json.isString(item.getAsJsonObject().get("id")) ? item.getAsJsonObject().get("id").getAsString() : null;
    }

    private static JsonElement standIn(String folder) {
        JsonObject none = new JsonObject();
        none.addProperty("type", MINECRAFT + "no_op");
        if (CONFIGURED.equals(folder)) { return none; }
        JsonObject placed = new JsonObject();
        placed.add("feature", none);
        placed.add("placement", new JsonArray());
        return placed;
    }

    private static String tail(String folder) { return folder.substring(folder.indexOf('/') + 1); }

    @Nullable private static String listed(String key, JsonObject owner, String path) {
        return switch (key) {
            case FEATURES -> PLACED;
            case "biomes" -> BIOME;
            case VALUES -> path.startsWith("tags/worldgen/biome/") ? BIOME : null;
            case "sequence" -> "sequence".equals(IdNames.bare(namespaced(text(owner, "type")))) ? MATERIAL_RULE : null;
            default -> null;
        };
    }

    @Nullable private static String folder(String key, JsonObject owner) {
        return switch (key) {
            case "feature" -> owner.has("placement") ? CONFIGURED : owner.has("chance") || owner.has("element_type") ? PLACED : null;
            case "default", "feature_true", "feature_false" -> PLACED;
            case "noise" -> NOISE;
            case "then_run", "material_rule" -> MATERIAL_RULE;
            case "biome", "biomes" -> BIOME;
            default -> null;
        };
    }

    private static boolean lacks(String folder, String id, ILineNote note) {
        Set<String> ids = table().get(folder);
        return ids != null && ids.contains(namespaced(id)) && note.carried(folder, id) == null;
    }

    private static synchronized Map<String, Set<String>> table() {
        if (lacking != null) { return lacking; }
        lacking = new HashMap<>();
        try (InputStream stream = LineDown2641Lacking.class.getResourceAsStream(TABLE)) {
            if (stream == null) { ContentLog.LOGGER.error("The 26.4.1 registry table {} is missing from the jar, so 26.4.1 references are not removed", TABLE); }
            else {
                for (Map.Entry<String, JsonElement> folder : JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject().entrySet()) {
                    Set<String> ids = new HashSet<>();
                    for (JsonElement id : folder.getValue().getAsJsonArray()) { ids.add(id.getAsString()); }
                    lacking.put(folder.getKey(), ids);
                }
            }
        }
        catch (IOException | RuntimeException failed) { ContentLog.LOGGER.error("Could not read the 26.4.1 registry table {}", TABLE, failed); }
        return lacking;
    }
}
