package mctmods.resourcedatapackloader.core.util;

import static mctmods.resourcedatapackloader.core.util.IdNames.namespaced;
import static mctmods.resourcedatapackloader.core.util.json.Json.text;
import mctmods.resourcedatapackloader.common.util.worldgen.WorldgenUp;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Map;
import java.util.Set;

public final class LineUp2641 {
    private static final String INTENTIONALLY_EMPTY = "minecraft:intentionally_empty";
    private static final String TYPE = "type";
    private static final String FLUIDS = "fluids";
    private static final String DEFAULT_BLOCK = "default_block";
    private static final String STONE = "minecraft:stone";
    private static final Set<String> CONSUMABLE = Set.of("consumable", "minecraft:consumable");
    private static final Set<String> EQUIPPABLE = Set.of("equippable", "minecraft:equippable");
    private static final Map<String, String> CONSUMABLE_SOUNDS = Map.of("sound", "minecraft:entity.generic.eat");
    private static final Map<String, String> EQUIPPABLE_SOUNDS = Map.of("equip_sound", "minecraft:item.armor.equip_generic", "shearing_sound", "minecraft:item.shears.snip");
    private static final Map<String, String> FLUID_IDS = Map.of("minecraft:flowing_water", "minecraft:water", "minecraft:flowing_lava", "minecraft:lava");

    private LineUp2641() {}

    public static JsonElement data(JsonElement json, String path, ILineNote note) {
        JsonElement held = walk(json, path.startsWith("worldgen/"));
        if (path.startsWith("tags/fluid/") && held.isJsonObject() && held.getAsJsonObject().get("values") instanceof JsonArray values) { held.getAsJsonObject().add("values", fluidIds(values)); }
        if (path.startsWith("worldgen/noise_settings/") && held.isJsonObject()) { defaultBlock(held.getAsJsonObject(), note); }
        return held;
    }

    private static JsonElement walk(JsonElement element, boolean worldgen) {
        if (element.isJsonArray()) {
            JsonArray out = new JsonArray();
            for (JsonElement item : element.getAsJsonArray()) { out.add(walk(item, worldgen)); }
            return out;
        }
        if (!element.isJsonObject()) { return element; }
        JsonObject out = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            JsonElement value = walk(entry.getValue(), worldgen);
            String key = entry.getKey();
            if (CONSUMABLE.contains(key) && value.isJsonObject()) { sounds(value.getAsJsonObject(), CONSUMABLE_SOUNDS); }
            else if (EQUIPPABLE.contains(key) && value.isJsonObject()) { sounds(value.getAsJsonObject(), EQUIPPABLE_SOUNDS); }
            else if (FLUIDS.equals(key)) { value = fluids(value); }
            out.add(key, value);
        }
        if (worldgen && "minecraft:large_dripstone".equals(namespaced(text(out, TYPE)))) {
            out.addProperty(TYPE, "minecraft:large_speleothem");
            if (!out.has("base_block")) { out.addProperty("base_block", "minecraft:dripstone_block"); }
        }
        return out;
    }

    private static void sounds(JsonObject component, Map<String, String> defaults) {
        for (Map.Entry<String, String> sound : defaults.entrySet()) {
            JsonElement held = component.get(sound.getKey());
            if (held == null) { component.addProperty(sound.getKey(), sound.getValue()); }
            else if (held.isJsonPrimitive() && INTENTIONALLY_EMPTY.equals(namespaced(held.getAsString()))) { component.remove(sound.getKey()); }
        }
    }

    private static JsonElement fluids(JsonElement value) {
        if (value.isJsonPrimitive()) { return fluidId(value); }
        return value.isJsonArray() ? fluidIds(value.getAsJsonArray()) : value;
    }

    private static JsonArray fluidIds(JsonArray items) {
        JsonArray out = new JsonArray();
        for (JsonElement item : items) {
            JsonElement named = item.isJsonPrimitive() ? fluidId(item) : fluidEntry(item);
            if (!out.contains(named)) { out.add(named); }
        }
        return out;
    }

    private static JsonElement fluidEntry(JsonElement item) {
        if (!item.isJsonObject() || !item.getAsJsonObject().has("id")) { return item; }
        JsonObject out = item.getAsJsonObject().deepCopy();
        out.add("id", fluidId(out.get("id")));
        return out;
    }

    private static JsonElement fluidId(JsonElement id) {
        if (!id.isJsonPrimitive() || !id.getAsJsonPrimitive().isString()) { return id; }
        String named = FLUID_IDS.get(namespaced(id.getAsString()));
        return named == null ? id : new JsonPrimitive(named);
    }

    private static void defaultBlock(JsonObject settings, ILineNote note) {
        JsonElement block = settings.get(DEFAULT_BLOCK);
        if (block == null) { return; }
        String name = block.isJsonObject() ? text(block.getAsJsonObject(), "Name") : block.isJsonPrimitive() ? block.getAsString() : "";
        WorldgenUp.defaultBlock(settings);
        if (!name.isEmpty() && !STONE.equals(namespaced(name))) { note.accept("sets the default block " + name + ", which 26.4.1 has no field for, so it is added as the last rule of its material rule"); }
    }
}
