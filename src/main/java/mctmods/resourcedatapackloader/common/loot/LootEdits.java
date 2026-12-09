package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

public final class LootEdits {
    static final String POOLS = "pools";
    static final String SET = "set";
    static final String REPLACE = "replace";
    private static final String POOL = "pool";
    private static final String ROLLS = "rolls";
    private static final String BONUS_ROLLS = "bonusRolls";
    private static final String BONUS_ROLLS_JSON = "bonus_rolls";
    private static final String CONDITIONS = "conditions";
    private static final String CONDITION = "condition";
    private static final String FUNCTIONS = "functions";
    private static final List<String> POOL_KEYS = List.of(POOL, ROLLS, BONUS_ROLLS, CONDITIONS, FUNCTIONS);
    private static final String ITEM = "item";
    private static final String ENTRY = "entry";
    private static final String WEIGHT = "weight";
    private static final String QUALITY = "quality";
    private static final String COUNT = "count";
    private static final String ENTRIES = "entries";
    private static final String CHILDREN = "children";
    private static final String TYPE = "type";
    private static final String NAME = "name";
    private static final int LIMIT = 1000000;
    private static final List<String> ENTRY_KEYS = List.of(POOL, ITEM, ENTRY, SET);
    private static final List<String> SET_KEYS = List.of(WEIGHT, QUALITY, COUNT);
    private static final Pattern SPAN = Pattern.compile("^\\s*(-?\\d+(?:\\.\\d+)?)\\s*-\\s*(-?\\d+(?:\\.\\d+)?)\\s*$");

    private LootEdits() {}

    private record PoolEdit(Identifier file, String pool, @Nullable JsonElement rolls, @Nullable JsonElement bonusRolls, @Nullable JsonArray conditions, @Nullable JsonArray functions) {}

    private record EntryEdit(Identifier file, @Nullable String pool, @Nullable String item, @Nullable String entry, @Nullable Integer weight, @Nullable Integer quality, @Nullable JsonElement count) {
        String label() { return item != null ? item : String.valueOf(entry); }

        boolean matches(JsonObject candidate) {
            String type = IdNames.bare(Json.text(candidate, TYPE));
            if (item != null) { return "item".equals(type) && item.equals(IdNames.namespaced(Json.text(candidate, NAME))); }
            String yielded = "loot_table".equals(type) ? Json.text(candidate, "value") : "item".equals(type) || "tag".equals(type) ? Json.text(candidate, NAME) : "";
            return !yielded.isEmpty() && entry != null && entry.equals(IdNames.namespaced(yielded));
        }
    }

    private record Swap(Identifier file, String item) {}

    static final class Edits {
        private final List<PoolEdit> pools = new ArrayList<>();
        private final List<EntryEdit> entries = new ArrayList<>();
        private final Map<String, Swap> replace = new LinkedHashMap<>();
    }

    static int readReplace(JsonObject json, Identifier file, Edits edits) {
        if (!json.has(REPLACE)) { return 0; }
        JsonObject map = Json.optionalObject(json, REPLACE);
        if (map == null) {
            Json.bad("Loot removal " + file, REPLACE, json.get(REPLACE), "an object of item to item");
            return 0;
        }
        int read = 0;
        for (Map.Entry<String, JsonElement> pair : map.entrySet()) {
            String to = Json.text(pair.getValue());
            Identifier target = to == null ? null : ContentParser.location(to.trim());
            Identifier from = ContentParser.location(pair.getKey().trim());
            if (target == null || from == null || !BuiltInRegistries.ITEM.containsKey(target)) {
                ContentLog.LOGGER.error("Loot removal {} replaces '{}' with {}, which is not a registered item, ignoring it", file, pair.getKey(), pair.getValue());
                continue;
            }
            if (edits.replace.putIfAbsent(from.toString(), new Swap(file, target.toString())) == null) { read++; }
        }
        return read;
    }

    static int readPools(JsonObject json, Identifier file, Edits edits) {
        int read = 0;
        if (!GsonHelper.isArrayNode(json, POOLS)) { return 0; }
        for (JsonElement element : json.getAsJsonArray(POOLS)) {
            if (!element.isJsonObject()) { continue; }
            PoolEdit edit = readPool(element.getAsJsonObject(), file);
            if (edit == null) { continue; }
            edits.pools.add(edit);
            read++;
        }
        return read;
    }

    @Nullable private static PoolEdit readPool(JsonObject json, Identifier file) {
        Json.unknownKeys(json, POOLS, POOL_KEYS);
        String pool = Json.text(json, POOL, "");
        if (pool.isEmpty()) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry without a pool name, ignoring it", file);
            return null;
        }
        String owner = "Loot removal " + file + " pool '" + pool + "'";
        JsonElement rolls = json.has(ROLLS) ? provider(json.get(ROLLS)) : null;
        JsonElement bonusRolls = json.has(BONUS_ROLLS) ? provider(json.get(BONUS_ROLLS)) : null;
        JsonArray conditions = json.has(CONDITIONS) ? list(json.get(CONDITIONS)) : null;
        JsonArray functions = json.has(FUNCTIONS) ? list(json.get(FUNCTIONS)) : null;
        if (json.has(ROLLS) && rolls == null) { Json.bad(owner, ROLLS, json.get(ROLLS), "a number, a min and max object or a low-high text"); }
        if (json.has(BONUS_ROLLS) && bonusRolls == null) { Json.bad(owner, BONUS_ROLLS, json.get(BONUS_ROLLS), "a number, a min and max object or a low-high text"); }
        if (json.has(CONDITIONS) && conditions == null) { Json.bad(owner, CONDITIONS, json.get(CONDITIONS), "a list"); }
        if (json.has(FUNCTIONS) && functions == null) { Json.bad(owner, FUNCTIONS, json.get(FUNCTIONS), "a list"); }
        if (rolls == null && bonusRolls == null && conditions == null && functions == null) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry for '{}' that changes nothing, ignoring it", file, pool);
            return null;
        }
        return new PoolEdit(file, pool, rolls, bonusRolls, conditions, functions);
    }

    @Nullable private static JsonArray list(JsonElement element) { return element.isJsonArray() ? element.getAsJsonArray() : null; }

    static boolean readEntry(JsonObject json, Identifier file, Edits edits) {
        Json.unknownKeys(json, "an entries edit", ENTRY_KEYS);
        String pool = Json.text(json, POOL, "");
        String item = Json.text(json, ITEM, "");
        String entry = Json.text(json, ENTRY, "");
        JsonObject set = Json.optionalObject(json, SET);
        Identifier itemId = item.isEmpty() ? null : ContentParser.location(item);
        if (item.isEmpty() == entry.isEmpty() || set == null || !item.isEmpty() && itemId == null) {
            ContentLog.LOGGER.error("Loot removal {} has an entries edit {} that needs exactly one of item or entry and a set object, ignoring it", file, json);
            return false;
        }
        Json.unknownKeys(set, SET, SET_KEYS);
        Integer weight = readInt(set, WEIGHT, 0, file);
        Integer quality = readInt(set, QUALITY, -LIMIT, file);
        JsonElement count = set.has(COUNT) ? provider(set.get(COUNT)) : null;
        EntryEdit edit = new EntryEdit(file, pool.isEmpty() ? null : pool, itemId == null ? null : itemId.toString(), entry.isEmpty() ? null : IdNames.namespaced(entry), weight, quality, count);
        if (set.has(COUNT) && count == null) { Json.bad("Loot removal " + file + " for " + edit.label(), COUNT, set.get(COUNT), "a number, a min and max object or a low-high text"); }
        if (weight == null && quality == null && count == null) {
            ContentLog.LOGGER.error("Loot removal {} has an entries edit for {} that changes nothing, ignoring it", file, edit.label());
            return false;
        }
        edits.entries.add(edit);
        return true;
    }

    @Nullable private static Integer readInt(JsonObject set, String key, int least, Identifier file) {
        if (!set.has(key)) { return null; }
        Integer value = Json.whole(set.get(key), least, LIMIT);
        if (value == null) { Json.bad("Loot removal " + file, key, set.get(key), "a whole number from " + least + " to " + LIMIT); }
        return value;
    }

    @Nullable private static JsonElement provider(JsonElement element) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) { return constant(element.getAsDouble()); }
        if (element.isJsonObject()) {
            JsonObject range = element.getAsJsonObject();
            return isNumber(range, "min") && isNumber(range, "max") ? uniform(range.get("min").getAsDouble(), range.get("max").getAsDouble()) : null;
        }
        String text = Json.text(element);
        if (text == null) { return null; }
        Matcher span = SPAN.matcher(text);
        try {
            return span.matches() ? uniform(Double.parseDouble(span.group(1)), Double.parseDouble(span.group(2))) : constant(Double.parseDouble(text.trim()));
        }
        catch (NumberFormatException ex) {
            return null;
        }
    }

    private static boolean isNumber(JsonObject object, String key) { return object.has(key) && object.get(key).isJsonPrimitive() && object.get(key).getAsJsonPrimitive().isNumber(); }

    private static JsonObject constant(double value) {
        JsonObject json = new JsonObject();
        json.addProperty(TYPE, "minecraft:constant");
        json.addProperty("value", value);
        return json;
    }

    private static JsonObject uniform(double min, double max) {
        JsonObject json = new JsonObject();
        json.addProperty(TYPE, "minecraft:uniform");
        json.addProperty("min", min);
        json.addProperty("max", max);
        return json;
    }

    private record Codecs(RegistryOps<JsonElement> parse, RegistryOps<JsonElement> encode) {}

    private static void put(JsonObject holder, String key, JsonElement added) {
        JsonArray merged = new JsonArray();
        flatten(merged, holder.get(key));
        flatten(merged, added);
        holder.add(key, merged);
    }

    private static void flatten(JsonArray into, @Nullable JsonElement element) {
        if (element == null) { return; }
        if (element.isJsonArray()) { into.addAll(element.getAsJsonArray()); }
        else { into.add(element); }
    }

    private static void append(JsonObject holder, JsonArray functions) {
        JsonObject wrapper = new JsonObject();
        wrapper.add(FUNCTIONS, functions);
        for (Map.Entry<String, JsonElement> member : LineCompat.lootOut(wrapper).entrySet()) { put(holder, member.getKey(), member.getValue()); }
    }

    private static void set(JsonObject holder, JsonObject wrapper) {
        for (Map.Entry<String, JsonElement> member : LineCompat.lootOut(wrapper).entrySet()) { holder.add(member.getKey(), member.getValue()); }
    }

    static void apply(Identifier name, LootTable table, Edits edits, RegistryOps<JsonElement> parse, RegistryOps<JsonElement> encode) {
        Codecs ops = new Codecs(parse, encode);
        if (!edits.replace.isEmpty()) { applyReplace(name, table, edits.replace, ops); }
        for (EntryEdit edit : edits.entries) { applyEntry(name, table, edit, ops); }
        for (PoolEdit edit : edits.pools) { applyPool(name, table, edit, ops); }
    }

    private static int rewrite(Identifier name, LootTable table, int index, Codecs ops, ToIntFunction<JsonObject> change) {
        try {
            JsonElement json = LootPool.CODEC.encodeStart(ops.encode(), table.pools.get(index)).getOrThrow(JsonParseException::new);
            int changed = change.applyAsInt(json.getAsJsonObject());
            if (changed > 0) { table.pools.set(index, LootPool.CODEC.parse(ops.parse(), json).getOrThrow(JsonParseException::new)); }
            return changed;
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not edit pool {} of loot table {}", index, name, ex);
            return 0;
        }
    }

    private static void each(JsonArray entries, Consumer<JsonObject> visit) {
        for (JsonElement element : entries) {
            if (!element.isJsonObject()) { continue; }
            JsonObject entry = element.getAsJsonObject();
            visit.accept(entry);
            if (GsonHelper.isArrayNode(entry, CHILDREN)) { each(entry.getAsJsonArray(CHILDREN), visit); }
        }
    }

    private static void applyReplace(Identifier name, LootTable table, Map<String, Swap> replace, Codecs ops) {
        Set<String> found = new HashSet<>();
        for (int index = 0; index < table.pools.size(); index++) {
            rewrite(name, table, index, ops, pool -> {
                int[] changed = new int[1];
                each(pool.getAsJsonArray(ENTRIES), entry -> {
                    if (!"item".equals(IdNames.bare(Json.text(entry, TYPE)))) { return; }
                    String id = IdNames.namespaced(Json.text(entry, NAME));
                    Swap swap = replace.get(id);
                    if (swap == null) { return; }
                    found.add(id);
                    entry.addProperty(NAME, swap.item());
                    changed[0]++;
                });
                return changed[0];
            });
        }
        for (Map.Entry<String, Swap> swap : replace.entrySet()) {
            if (!found.contains(swap.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} replaces item '{}', which no pool has", swap.getValue().file(), name, swap.getKey()); }
        }
    }

    private static void applyEntry(Identifier name, LootTable table, EntryEdit edit, Codecs ops) {
        List<Integer> indexes = new ArrayList<>();
        if (edit.pool() == null) {
            for (int index = 0; index < table.pools.size(); index++) { indexes.add(index); }
        }
        else {
            int index = LootRemovals.resolve(table, edit.pool());
            if (index < 0) {
                ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", edit.file(), name, edit.pool());
                return;
            }
            indexes.add(index);
        }
        int matched = 0;
        for (int index : indexes) { matched += rewrite(name, table, index, ops, pool -> change(name, pool.getAsJsonArray(ENTRIES), edit)); }
        if (matched == 0) { ContentLog.LOGGER.warn("Loot removal {} for table {} names {}, which no pool has", edit.file(), name, edit.label()); }
    }

    private static int change(Identifier name, JsonArray entries, EntryEdit edit) {
        int[] matched = new int[1];
        each(entries, entry -> {
            if (!edit.matches(entry)) { return; }
            matched[0]++;
            if (edit.weight() != null) { entry.addProperty(WEIGHT, edit.weight()); }
            if (edit.quality() != null) { entry.addProperty(QUALITY, edit.quality()); }
            if (edit.count() == null) { return; }
            if (!"item".equals(IdNames.bare(Json.text(entry, TYPE)))) {
                ContentLog.LOGGER.warn("Loot removal {} for table {} sets a count on entry '{}', which is not an item entry, ignoring the count", edit.file(), name, edit.label());
                return;
            }
            JsonObject function = new JsonObject();
            function.addProperty("function", "minecraft:set_count");
            function.add(COUNT, edit.count().deepCopy());
            JsonArray added = new JsonArray();
            added.add(function);
            append(entry, added);
        });
        return matched[0];
    }

    private static void applyPool(Identifier name, LootTable table, PoolEdit edit, Codecs ops) {
        int index = LootRemovals.resolve(table, edit.pool());
        if (index < 0) {
            ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", edit.file(), name, edit.pool());
            return;
        }
        rewrite(name, table, index, ops, pool -> {
            JsonObject replaced = new JsonObject();
            if (edit.rolls() != null) { replaced.add(ROLLS, edit.rolls().deepCopy()); }
            if (edit.bonusRolls() != null) { replaced.add(BONUS_ROLLS_JSON, edit.bonusRolls().deepCopy()); }
            if (edit.conditions() != null) {
                pool.remove(CONDITIONS);
                pool.remove(CONDITION);
                replaced.add(CONDITIONS, edit.conditions().deepCopy());
            }
            set(pool, replaced);
            if (edit.functions() != null) { append(pool, edit.functions().deepCopy()); }
            return 1;
        });
    }
}
