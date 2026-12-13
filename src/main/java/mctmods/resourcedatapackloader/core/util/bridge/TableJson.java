package mctmods.resourcedatapackloader.core.util.bridge;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

public final class TableJson {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("pattern", "key", "ingredients", "output", "mirrored"));
    private static final List<String> TIERED_KEYS = Collections.unmodifiableList(Arrays.asList("pattern", "key", "ingredients", "output", "mirrored", "tier"));

    private static final List<String> TIMED_KEYS = Collections.unmodifiableList(Arrays.asList("pattern", "key", "ingredients", "output", "mirrored", "time"));

    private TableJson() {}

    @Nullable public static TableRecipe read(JsonObject entry, String where, int size, boolean tiered) { return read(entry, where, size, tiered, false); }

    @Nullable public static TableRecipe read(JsonObject entry, String where, int size, boolean tiered, boolean timed) {
        Json.unknownKeys(entry, where, tiered ? TIERED_KEYS : timed ? TIMED_KEYS : KEYS);
        boolean shaped = entry.has("pattern");
        if (shaped == entry.has("ingredients")) { return AdapterJson.fail(where, "give pattern and key for a shaped recipe or ingredients for a shapeless one, not both and not neither"); }
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer tier = tiered ? AdapterJson.wholeOr(entry, "tier", where, 0, 4, 0) : Integer.valueOf(0);
        Integer time = timed ? AdapterJson.wholeOr(entry, "time", where, 1, Integer.MAX_VALUE, 0) : Integer.valueOf(0);
        if (output == null || tier == null || time == null) { return null; }
        int limit = tier == 0 ? size : Math.min(size, tier * 2 + 1);
        return shaped ? shaped(entry, where, limit, output, tier, time) : shapeless(entry, where, limit, output, tier, time);
    }

    @Nullable private static TableRecipe shaped(JsonObject entry, String where, int limit, ItemStack output, int tier, int time) {
        List<String> rows = Json.strings(entry, "pattern");
        if (rows.isEmpty()) { return AdapterJson.fail(where, "pattern must be a list of one or more rows"); }
        Map<Character, Object> key = key(entry, where);
        if (key == null) { return null; }
        int width = rows.get(0).length();
        if (width == 0 || width > limit || rows.size() > limit) { return AdapterJson.fail(where, "pattern must fit a grid of " + limit + " by " + limit); }
        List<Object> cells = new ArrayList<>();
        Set<Character> used = new HashSet<>();
        for (String row : rows) {
            if (row.length() != width) { return AdapterJson.fail(where, "every pattern row must be as long as the first"); }
            for (char symbol : row.toCharArray()) {
                if (symbol == ' ') {
                    cells.add(null);
                    continue;
                }
                if (!key.containsKey(symbol)) { return AdapterJson.fail(where, "pattern uses " + symbol + ", which key does not define"); }
                used.add(symbol);
                cells.add(key.get(symbol));
            }
        }
        if (used.isEmpty()) { return AdapterJson.fail(where, "pattern holds no ingredient"); }
        if (!used.containsAll(key.keySet())) { return AdapterJson.fail(where, "key defines symbols the pattern does not use"); }
        return new TableRecipe(true, width, rows.size(), Json.getBoolean(entry, "mirrored", true), tier, output, cells, time);
    }

    @Nullable private static TableRecipe shapeless(JsonObject entry, String where, int limit, ItemStack output, int tier, int time) {
        List<String> texts = Json.strings(entry, "ingredients");
        if (texts.isEmpty() || texts.size() > limit * limit) { return AdapterJson.fail(where, "ingredients must be a list of 1 to " + limit * limit + " items"); }
        List<Object> cells = new ArrayList<>();
        for (String text : texts) {
            Object cell = cell(text, where);
            if (cell == null) { return null; }
            cells.add(cell);
        }
        return new TableRecipe(false, 0, 0, true, tier, output, cells, time);
    }

    @Nullable private static Map<Character, Object> key(JsonObject entry, String where) {
        JsonElement raw = entry.get("key");
        if (raw == null || !raw.isJsonObject()) { return AdapterJson.fail(where, "key must be an object of one character names and ingredients"); }
        Map<Character, Object> found = new HashMap<>();
        for (Map.Entry<String, JsonElement> each : raw.getAsJsonObject().entrySet()) {
            String name = each.getKey();
            if (name.length() != 1 || name.charAt(0) == ' ') { return AdapterJson.fail(where, "key " + name + " must be one character and not a space"); }
            Object cell = cell(Json.text(each.getValue()), where);
            if (cell == null) { return null; }
            found.put(name.charAt(0), cell);
        }
        return found;
    }

    @Nullable private static Object cell(@Nullable String text, String where) {
        if (text == null) { return AdapterJson.fail(where, "an ingredient must be an item or #<ore name>"); }
        String trimmed = text.trim();
        if (trimmed.startsWith("#")) {
            String ore = trimmed.substring(1);
            return OreDictionary.doesOreNameExist(ore) && !OreDictionary.getOres(ore, false).isEmpty() ? ore : AdapterJson.fail(where, "ore name " + ore + " has no items");
        }
        ItemStack stack = AdapterJson.itemText(trimmed, where);
        if (stack == null) { return null; }
        stack.setCount(1);
        return stack;
    }
}
