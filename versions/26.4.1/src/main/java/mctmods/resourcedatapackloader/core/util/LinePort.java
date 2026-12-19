package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.loading.WorldgenFiles;
import mctmods.resourcedatapackloader.common.util.loot.LootUp;
import mctmods.resourcedatapackloader.common.util.worldgen.FeatureForms;
import mctmods.resourcedatapackloader.common.util.worldgen.WorldgenUp;
import mctmods.resourcedatapackloader.core.util.text.FormatUp;
import mctmods.resourcedatapackloader.core.util.text.NumberUp;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class LinePort {
    private static final String[][] FOLDERS = {{"worldgen/configured_feature/", "worldgen/feature/"}, {"worldgen/configured_carver/", "worldgen/carver/"}, {"tags/worldgen/configured_feature/", "tags/worldgen/feature/"}, {"tags/worldgen/configured_carver/", "tags/worldgen/carver/"}};
    private static final List<String> LOOT = List.of("loot_table/", "predicate/", "item_modifier/", "loot_modifiers/", "villager_trade/");
    private static final List<String> NUMBERS = List.of("loot_table/", "loot_modifiers/", "villager_trade/", "trade_set/", "predicate/", "item_modifier/", "advancement/", "enchantment/");
    private static final String COOKING_TIME = "cookingtime";
    private static final String POISON_AND_REGEN = "tags/entity_type/ignores_poison_and_regen.json";
    private static final String REGEN = "tags/entity_type/immune_to_regeneration.json";
    private static final Map<String, String> TAG_RENAMES = Map.of("tags/entity_type/freeze_immune_entity_types.json", "tags/entity_type/immune_to_freezing.json", POISON_AND_REGEN, "tags/entity_type/immune_to_poison.json");

    private LinePort() {}

    public static String path(Port.Line from, String path) {
        String held = path;
        if (from != Port.Line.V26_3) {
            for (String[] pair : FOLDERS) {
                if (path.startsWith(pair[0])) { held = pair[1] + path.substring(pair[0].length()); }
            }
        }
        return TAG_RENAMES.getOrDefault(held, held);
    }

    public static List<String> paths(Port.Line from, String path) {
        String first = path(from, path);
        return path.equals(POISON_AND_REGEN) ? List.of(first, REGEN) : List.of(first);
    }

    public static JsonElement data(Port.Line from, JsonElement json, String path, ILineNote note) {
        JsonElement held = json;
        if (from != Port.Line.V26_3) {
            held = ported(FormatUp.walk(json), path, note);
            if (NUMBERS.stream().anyMatch(path::startsWith)) { held = NumberUp.fitted(held); }
            if (path.startsWith("trim_material/") && held.isJsonObject()) { held = FormatUp.trim(held.getAsJsonObject(), note); }
            else if (path.startsWith("worldgen/")) { held = FeatureForms.up(held, note); }
        }
        return LineUp2641.data(held, path, note);
    }

    public static JsonElement asset(Port.Line from, JsonElement json, String path, ILineNote note) { return from == Port.Line.V26_3 ? json : FormatUp.asset(json, path, note); }

    public static String assetPath(Port.Line from, String path) { return from == Port.Line.V26_3 ? path : FormatUp.assetPath(path); }

    public static String function(Port.Line from, String text, ILineNote note) { return from == Port.Line.V26_3 ? text : FormatUp.function(text, note); }

    private static JsonElement ported(JsonElement json, String path, Consumer<String> note) {
        if (path.startsWith("advancement/") && json.isJsonObject()) { return LootUp.advancement(json.getAsJsonObject()); }
        if (LOOT.stream().anyMatch(path::startsWith)) { return LootUp.loot(json); }
        if (path.startsWith("enchantment/") && json.isJsonObject()) { return WorldgenUp.configured(LootUp.loot(json).getAsJsonObject()); }
        if (path.startsWith("worldgen/noise_settings/") && json.isJsonObject()) { return WorldgenUp.portedNoiseSettings(json.getAsJsonObject(), note); }
        if (path.startsWith("worldgen/density_function/")) { return WorldgenUp.density(json, 0, 0, note); }
        if (!json.isJsonObject()) { return json; }
        if (path.startsWith("recipe/")) { return recipe(json.getAsJsonObject()); }
        if (path.startsWith(WorldgenFiles.BIOME + "/")) { return WorldgenUp.biome(json.getAsJsonObject(), note); }
        if (path.startsWith("worldgen/configured_carver/") || path.startsWith("worldgen/carver/")) { return WorldgenUp.carver(WorldgenUp.ported(json.getAsJsonObject(), note), note); }
        return path.startsWith("worldgen/") ? WorldgenUp.ported(json.getAsJsonObject(), note) : json;
    }

    private static JsonObject recipe(JsonObject recipe) {
        JsonElement type = recipe.get("type");
        int time = type == null || !type.isJsonPrimitive() ? 0 : switch (type.getAsString()) {
            case "minecraft:smelting", "smelting" -> 200;
            case "minecraft:blasting", "blasting", "minecraft:smoking", "smoking", "minecraft:campfire_cooking", "campfire_cooking" -> 100;
            default -> 0;
        };
        if (time == 0 || recipe.has(COOKING_TIME)) { return recipe; }
        JsonObject out = recipe.deepCopy();
        out.addProperty(COOKING_TIME, time);
        return out;
    }
}
