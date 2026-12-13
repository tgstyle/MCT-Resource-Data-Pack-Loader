package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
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
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

public final class LootEdits {
    static final String POOLS = "pools";
    static final String SET = "set";
    static final String REPLACE = "replace";
    private static final String POOL = "pool";
    private static final String ROLLS = "rolls";
    private static final String BONUS_ROLLS = "bonusRolls";
    private static final String CONDITIONS = "conditions";
    private static final String FUNCTIONS = "functions";
    private static final String ITEM = "item";
    private static final String ENTRY = "entry";
    private static final String WEIGHT = "weight";
    private static final String QUALITY = "quality";
    private static final String COUNT = "count";
    private static final String CHILDREN = "children";
    private static final int LIMIT = 1000000;
    private static final List<String> POOL_KEYS = List.of(POOL, ROLLS, BONUS_ROLLS, CONDITIONS, FUNCTIONS);
    private static final List<String> ENTRY_KEYS = List.of(POOL, ITEM, ENTRY, SET);
    private static final List<String> SET_KEYS = List.of(WEIGHT, QUALITY, COUNT);

    private LootEdits() {}

    private record PoolEdit(ResourceLocation file, String pool, @Nullable JsonElement rolls, @Nullable JsonElement bonusRolls, @Nullable JsonArray conditions, @Nullable JsonArray functions) {}

    private record EntryEdit(ResourceLocation file, @Nullable String pool, @Nullable String item, @Nullable String entry, @Nullable Integer weight, @Nullable Integer quality, @Nullable JsonElement count) {
        String label() { return item != null ? item : String.valueOf(entry); }
    }

    private record Swap(ResourceLocation file, String to) {}

    static final class Edits {
        private final List<PoolEdit> pools = new ArrayList<>();
        private final List<EntryEdit> entries = new ArrayList<>();
        private final Map<String, Swap> replace = new LinkedHashMap<>();

        boolean isEmpty() { return pools.isEmpty() && entries.isEmpty() && replace.isEmpty(); }
    }

    static int readReplace(JsonObject json, ResourceLocation file, Edits edits) {
        if (!json.has(REPLACE)) { return 0; }
        JsonObject map = Json.optionalObject(json, REPLACE);
        if (map == null) {
            Json.bad("Loot removal " + file, REPLACE, json.get(REPLACE), "an object of item to item");
            return 0;
        }
        int read = 0;
        for (Map.Entry<String, JsonElement> pair : map.entrySet()) {
            String to = pair.getValue().isJsonPrimitive() ? pair.getValue().getAsString().trim() : null;
            Item item = ContentStacks.find(file, to);
            if (item == null) { continue; }
            if (edits.replace.putIfAbsent(IdNames.namespaced(pair.getKey().trim()), new Swap(file, BuiltInRegistries.ITEM.getKey(item).toString())) == null) { read++; }
        }
        return read;
    }

    static int readPools(JsonObject json, ResourceLocation file, Edits edits) {
        if (!json.has(POOLS)) { return 0; }
        if (!GsonHelper.isArrayNode(json, POOLS)) {
            Json.bad("Loot removal " + file, POOLS, json.get(POOLS), "an array");
            return 0;
        }
        int read = 0;
        for (JsonElement element : json.getAsJsonArray(POOLS)) {
            if (!element.isJsonObject()) { continue; }
            PoolEdit edit = readPool(element.getAsJsonObject(), file);
            if (edit == null) { continue; }
            edits.pools.add(edit);
            read++;
        }
        return read;
    }

    @Nullable private static PoolEdit readPool(JsonObject json, ResourceLocation file) {
        Json.unknownKeys(json, POOLS, POOL_KEYS);
        String pool = Json.text(json, POOL, "");
        if (pool.isEmpty()) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry without a pool name, ignoring it", file);
            return null;
        }
        JsonElement rolls = amount(json, ROLLS, file);
        JsonElement bonusRolls = amount(json, BONUS_ROLLS, file);
        JsonArray conditions = array(json, CONDITIONS, file);
        JsonArray functions = array(json, FUNCTIONS, file);
        if (rolls == null && bonusRolls == null && conditions == null && functions == null) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry for '{}' that changes nothing, ignoring it", file, pool);
            return null;
        }
        return new PoolEdit(file, pool, rolls, bonusRolls, conditions, functions);
    }

    static boolean readEntry(JsonObject json, ResourceLocation file, Edits edits) {
        Json.unknownKeys(json, "an entries edit", ENTRY_KEYS);
        String pool = Json.text(json, POOL, "");
        String item = Json.text(json, ITEM, "");
        String entry = Json.text(json, ENTRY, "");
        JsonObject set = Json.optionalObject(json, SET);
        if (item.isEmpty() == entry.isEmpty() || set == null) {
            ContentLog.LOGGER.error("Loot removal {} has an entries edit {} that needs exactly one of item or entry and a set object, ignoring it", file, json);
            return false;
        }
        Json.unknownKeys(set, SET, SET_KEYS);
        Integer weight = whole(set, WEIGHT, 0, file);
        Integer quality = whole(set, QUALITY, -LIMIT, file);
        JsonElement count = amount(set, COUNT, file);
        if (weight == null && quality == null && count == null) {
            ContentLog.LOGGER.error("Loot removal {} has an entries edit for {} that changes nothing, ignoring it", file, item.isEmpty() ? entry : item);
            return false;
        }
        edits.entries.add(new EntryEdit(file, pool.isEmpty() ? null : pool, item.isEmpty() ? null : IdNames.namespaced(item), entry.isEmpty() ? null : IdNames.namespaced(entry), weight, quality, count));
        return true;
    }

    @Nullable private static Integer whole(JsonObject set, String key, int least, ResourceLocation file) {
        if (!set.has(key)) { return null; }
        Integer value = Json.whole(set.get(key), least, LIMIT);
        if (value == null) { Json.bad("Loot removal " + file, key, set.get(key), "a whole number from " + least + " to " + LIMIT); }
        return value;
    }

    @Nullable private static JsonElement amount(JsonObject json, String key, ResourceLocation file) {
        if (!json.has(key)) { return null; }
        JsonElement value = json.get(key);
        if (value.isJsonObject() || value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) { return value.deepCopy(); }
        Json.bad("Loot removal " + file, key, value, "a number or an object with min and max");
        return null;
    }

    @Nullable private static JsonArray array(JsonObject json, String key, ResourceLocation file) {
        if (!json.has(key)) { return null; }
        if (json.get(key).isJsonArray()) { return json.getAsJsonArray(key).deepCopy(); }
        Json.bad("Loot removal " + file, key, json.get(key), "an array");
        return null;
    }

    static void apply(ResourceLocation name, LootTable table, Edits edits, RegistryOps<JsonElement> ops, RegistryOps<JsonElement> encodeOps) {
        if (edits.isEmpty()) { return; }
        List<EntryEdit> entryEdits = new ArrayList<>();
        for (EntryEdit edit : edits.entries) {
            if (edit.pool() == null || known(name, table, edit.file(), edit.pool())) { entryEdits.add(edit); }
        }
        List<PoolEdit> poolEdits = new ArrayList<>();
        for (PoolEdit edit : edits.pools) {
            if (known(name, table, edit.file(), edit.pool())) { poolEdits.add(edit); }
        }
        Set<EntryEdit> matched = new HashSet<>();
        Set<String> swapped = new HashSet<>();
        for (int index = 0; index < table.pools.size(); index++) {
            List<EntryEdit> entriesHere = new ArrayList<>();
            for (EntryEdit edit : entryEdits) {
                if (edit.pool() == null || LootRemovals.resolve(table, edit.pool()) == index) { entriesHere.add(edit); }
            }
            List<PoolEdit> poolsHere = new ArrayList<>();
            for (PoolEdit edit : poolEdits) {
                if (LootRemovals.resolve(table, edit.pool()) == index) { poolsHere.add(edit); }
            }
            if (!entriesHere.isEmpty() || !poolsHere.isEmpty() || !edits.replace.isEmpty()) { editPool(name, table, index, edits.replace, entriesHere, poolsHere, ops, encodeOps, matched, swapped); }
        }
        for (EntryEdit edit : entryEdits) {
            if (!matched.contains(edit)) { ContentLog.LOGGER.warn("Loot removal {} for table {} names {}, which no pool has", edit.file(), name, edit.label()); }
        }
        for (Map.Entry<String, Swap> swap : edits.replace.entrySet()) {
            if (!swapped.contains(swap.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} replaces item '{}', which no pool has", swap.getValue().file(), name, swap.getKey()); }
        }
    }

    private static boolean known(ResourceLocation name, LootTable table, ResourceLocation file, String pool) {
        if (LootRemovals.resolve(table, pool) >= 0) { return true; }
        ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", file, name, pool);
        return false;
    }

    private static void editPool(ResourceLocation name, LootTable table, int index, Map<String, Swap> replace, List<EntryEdit> entryEdits, List<PoolEdit> poolEdits, RegistryOps<JsonElement> ops, RegistryOps<JsonElement> encodeOps, Set<EntryEdit> matched, Set<String> swapped) {
        try {
            JsonObject json = LootPool.CODEC.encodeStart(encodeOps, table.pools.get(index)).getOrThrow(JsonParseException::new).getAsJsonObject();
            boolean changed = !poolEdits.isEmpty();
            if (GsonHelper.isArrayNode(json, "entries")) { changed |= editEntries(name, json.getAsJsonArray("entries"), replace, entryEdits, matched, swapped); }
            for (PoolEdit edit : poolEdits) { editPool(json, edit); }
            if (changed) { table.pools.set(index, LootPool.CODEC.parse(ops, json).getOrThrow(JsonParseException::new)); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not edit pool {} of loot table {}", index, name, ex);
        }
    }

    private static void editPool(JsonObject json, PoolEdit edit) {
        if (edit.rolls() != null) { json.add("rolls", edit.rolls().deepCopy()); }
        if (edit.bonusRolls() != null) { json.add("bonus_rolls", edit.bonusRolls().deepCopy()); }
        if (edit.conditions() != null) { json.add(CONDITIONS, edit.conditions().deepCopy()); }
        if (edit.functions() != null) { append(json, edit.functions()); }
    }

    private static boolean editEntries(ResourceLocation name, JsonArray entries, Map<String, Swap> replace, List<EntryEdit> entryEdits, Set<EntryEdit> matched, Set<String> swapped) {
        boolean changed = false;
        for (JsonElement element : entries) {
            if (!element.isJsonObject()) { continue; }
            JsonObject entry = element.getAsJsonObject();
            String type = LootRemovals.typeOf(entry);
            String id = LootRemovals.yielded(entry);
            Swap swap = "item".equals(type) ? replace.get(id) : null;
            if (swap != null) {
                swapped.add(id);
                entry.addProperty("name", swap.to());
                id = swap.to();
                changed = true;
            }
            for (EntryEdit edit : entryEdits) {
                if (!matches(edit, type, id)) { continue; }
                matched.add(edit);
                change(name, entry, type, id, edit);
                changed = true;
            }
            if (GsonHelper.isArrayNode(entry, CHILDREN)) { changed |= editEntries(name, entry.getAsJsonArray(CHILDREN), replace, entryEdits, matched, swapped); }
        }
        return changed;
    }

    private static boolean matches(EntryEdit edit, String type, String id) {
        if (id.isEmpty()) { return false; }
        if (edit.entry() != null) { return edit.entry().equals(id); }
        return "item".equals(type) && id.equals(edit.item());
    }

    private static void change(ResourceLocation name, JsonObject entry, String type, String id, EntryEdit edit) {
        if (edit.weight() != null) { entry.addProperty(WEIGHT, edit.weight()); }
        if (edit.quality() != null) { entry.addProperty(QUALITY, edit.quality()); }
        if (edit.count() == null) { return; }
        if (!"item".equals(type)) {
            ContentLog.LOGGER.warn("Loot removal {} for table {} sets a count on entry '{}', which is not an item entry, ignoring the count", edit.file(), name, id);
            return;
        }
        JsonObject function = new JsonObject();
        function.addProperty("function", "minecraft:set_count");
        function.add(COUNT, edit.count().deepCopy());
        JsonArray added = new JsonArray();
        added.add(function);
        append(entry, added);
    }

    private static void append(JsonObject target, JsonArray added) {
        if (!GsonHelper.isArrayNode(target, FUNCTIONS)) { target.add(FUNCTIONS, new JsonArray()); }
        target.getAsJsonArray(FUNCTIONS).addAll(added.deepCopy());
    }
}
