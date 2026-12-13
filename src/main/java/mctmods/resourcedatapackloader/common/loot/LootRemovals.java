package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Summary;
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
import java.util.TreeMap;
import java.util.function.Predicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public final class LootRemovals {
    private static final String TARGET = "target";
    private static final String CLEAR = "clear";
    private static final String ENTRIES = "entries";
    private static final String ITEMS = "items";
    private static final String CHILDREN = "children";
    private static final String MAIN = "main";
    private static final String POOL_PREFIX = "pool";
    private static final List<String> REMOVAL_KEYS = List.of("requires", TARGET, LootTargets.TARGET_TYPE, CLEAR, ENTRIES, ITEMS, LootEdits.POOLS, LootEdits.REPLACE);
    private static final List<String> PICK_KEYS = List.of("pool", "entry");
    private static final Map<LootTargets, Removal> BY_TARGET = new LinkedHashMap<>();
    private static final List<RolledRule> ROLLED = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private LootRemovals() {}

    private record Pick(Identifier file, String pool, String entry) {}

    private record RolledRule(LootTargets targets, LootItemForm form) {}

    private static final class Removal {
        final LootTargets targets;
        boolean clear;
        final List<Pick> picks = new ArrayList<>();
        final Map<LootItemForm, Identifier> items = new LinkedHashMap<>();
        final LootEdits.Edits edits = new LootEdits.Edits();

        Removal(LootTargets targets) { this.targets = targets; }
    }

    private static void reload() {
        int[] count = new int[1];
        GENERATION.load(!Config.data.lootRemovalsOff(), LootRemovals::clearRules, PackManager.LOOT_REMOVALS, "loot removal", (key, json) -> read(key, json, count), () -> {
            if (count[0] > 0) { Summary.info("loot.removed", "Loaded " + count[0] + " loot removal(s) across " + BY_TARGET.size() + " target(s)"); }
        });
    }

    private static void clearRules() {
        BY_TARGET.clear();
        ROLLED.clear();
    }

    private static void read(Identifier key, JsonObject json, int[] count) {
        Json.unknownKeys(json, "the top level", REMOVAL_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        LootTargets targets = LootTargets.read(json, key, "Loot removal");
        if (targets == null) { return; }
        if (!json.has(CLEAR) && !json.has(ENTRIES) && !json.has(ITEMS) && !json.has(LootEdits.POOLS) && !json.has(LootEdits.REPLACE)) {
            ContentLog.LOGGER.error("Loot removal {} has none of clear, entries, items, pools or replace, ignoring it", key);
            return;
        }
        Removal removal = BY_TARGET.computeIfAbsent(targets, Removal::new);
        if (Json.getBoolean(json, CLEAR, false)) {
            removal.clear = true;
            count[0]++;
            return;
        }
        if (GsonHelper.isArrayNode(json, ENTRIES)) {
            for (JsonElement element : json.getAsJsonArray(ENTRIES)) {
                if (!element.isJsonObject()) { continue; }
                if (element.getAsJsonObject().has(LootEdits.SET)) {
                    if (LootEdits.readEntry(element.getAsJsonObject(), key, removal.edits)) { count[0]++; }
                    continue;
                }
                Json.unknownKeys(element.getAsJsonObject(), ENTRIES, PICK_KEYS);
                String pool = Json.text(element.getAsJsonObject(), "pool", "");
                String entry = Json.text(element.getAsJsonObject(), "entry", "");
                if (pool.isEmpty() || entry.isEmpty()) {
                    ContentLog.LOGGER.error("Loot removal {} has an entry without a pool and an entry name, ignoring it", key);
                    continue;
                }
                removal.picks.add(new Pick(key, pool, IdNames.namespaced(entry)));
                count[0]++;
            }
        }
        if (json.has(ITEMS)) {
            JsonElement items = json.get(ITEMS);
            for (JsonElement element : items.isJsonArray() ? items.getAsJsonArray() : List.of(items)) {
                LootItemForm form = LootItemForm.read(element, key);
                if (form == null) { continue; }
                removal.items.putIfAbsent(form, key);
                count[0]++;
            }
        }
        count[0] += LootEdits.readPools(json, key, removal.edits);
        count[0] += LootEdits.readReplace(json, key, removal.edits);
    }

    private static synchronized List<Removal> removalsFor(Identifier name) {
        if (GENERATION.stale()) { reload(); }
        List<Removal> found = new ArrayList<>();
        for (Map.Entry<LootTargets, Removal> rule : BY_TARGET.entrySet()) {
            if (rule.getKey().matches(name)) { found.add(rule.getValue()); }
        }
        return found;
    }

    private static synchronized void addRolled(LootTargets targets, LootItemForm form) {
        RolledRule rule = new RolledRule(targets, form);
        if (!ROLLED.contains(rule)) { ROLLED.add(rule); }
    }

    private static synchronized List<LootItemForm> rolledFor(Identifier table) {
        List<LootItemForm> forms = new ArrayList<>();
        for (RolledRule rule : ROLLED) {
            if (rule.targets().matches(table)) { forms.add(rule.form()); }
        }
        return forms;
    }

    public static void stripRolled(Identifier table, HolderLookup.Provider registries, List<ItemStack> stacks) {
        List<LootItemForm> forms = rolledFor(table);
        if (forms.isEmpty()) { return; }
        stacks.removeIf(stack -> {
            for (LootItemForm form : forms) {
                if (form.matches(registries, stack)) { return true; }
            }
            return false;
        });
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (Config.data.lootRemovalsOff()) { return; }
        Identifier name = event.getName();
        LootTable table = event.getTable();
        for (Removal removal : removalsFor(name)) { apply(event, name, table, removal); }
    }

    private static void apply(LootTableLoadEvent event, Identifier name, LootTable table, Removal removal) {
        if (removal.clear) {
            table.pools.clear();
            return;
        }
        Map<Integer, List<Pick>> byPool = new TreeMap<>();
        for (Pick pick : removal.picks) {
            int index = resolve(table, pick.pool());
            if (index < 0) { ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", pick.file(), name, pick.pool()); }
            else { byPool.computeIfAbsent(index, _ -> new ArrayList<>()).add(pick); }
        }
        RegistryOps<JsonElement> ops = LineCompat.lootOps(event);
        RegistryOps<JsonElement> encodeOps = LineCompat.lootEncodeOps(event);
        Map<LootItemForm, Identifier> atLoad = new LinkedHashMap<>();
        for (Map.Entry<LootItemForm, Identifier> item : removal.items.entrySet()) {
            if (item.getKey().needsStack()) { addRolled(removal.targets, item.getKey()); }
            else { atLoad.put(item.getKey(), item.getValue()); }
        }
        Set<LootItemForm> foundItems = new HashSet<>();
        for (int index = 0; index < table.pools.size(); index++) {
            List<Pick> picks = byPool.getOrDefault(index, List.of());
            if (!picks.isEmpty() || !atLoad.isEmpty()) { rebuild(name, table, index, picks, atLoad.keySet(), foundItems, ops, encodeOps); }
        }
        for (Map.Entry<LootItemForm, Identifier> item : atLoad.entrySet()) {
            if (!foundItems.contains(item.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} names item '{}', which no pool has", item.getValue(), name, item.getKey()); }
        }
        LootEdits.apply(name, table, removal.edits, ops, LineCompat.lootEncodeOps(event));
    }

    private static void rebuild(Identifier name, LootTable table, int index, List<Pick> picks, Set<LootItemForm> items, Set<LootItemForm> foundItems, RegistryOps<JsonElement> ops, RegistryOps<JsonElement> encodeOps) {
        LootPool pool = table.pools.get(index);
        try {
            JsonElement json = LootPool.CODEC.encodeStart(encodeOps, pool).getOrThrow(JsonParseException::new);
            Set<String> wanted = new HashSet<>();
            for (Pick pick : picks) { wanted.add(pick.entry()); }
            Set<String> foundEntries = new HashSet<>();
            int removed = strip(json.getAsJsonObject().getAsJsonArray(ENTRIES), entry -> matches(entry, wanted, items, foundEntries, foundItems));
            for (Pick pick : picks) {
                if (!foundEntries.contains(pick.entry())) { ContentLog.LOGGER.warn("Loot removal {} for table {} names entry '{}', which pool '{}' does not have", pick.file(), name, pick.entry(), pick.pool()); }
            }
            if (removed > 0) { table.pools.set(index, LootPool.CODEC.parse(ops, json).getOrThrow(JsonParseException::new)); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not remove entries from pool {} of loot table {}", index, name, ex);
        }
    }

    private static boolean matches(JsonObject entry, Set<String> wanted, Set<LootItemForm> items, Set<String> foundEntries, Set<LootItemForm> foundItems) {
        String type = IdNames.bare(Json.text(entry, "type"));
        String yielded = "loot_table".equals(type) ? Json.text(entry, "value") : "item".equals(type) || "tag".equals(type) ? Json.text(entry, "name") : "";
        if (yielded.isEmpty()) { return false; }
        String id = IdNames.namespaced(yielded);
        boolean hit = wanted.contains(id);
        if (hit) { foundEntries.add(id); }
        if ("item".equals(type)) {
            for (LootItemForm form : items) {
                if (!form.matchesId(id)) { continue; }
                foundItems.add(form);
                hit = true;
            }
        }
        return hit;
    }

    public static int strip(JsonArray entries, Predicate<JsonObject> drop) {
        int removed = 0;
        for (int i = entries.size() - 1; i >= 0; i--) {
            if (!entries.get(i).isJsonObject()) { continue; }
            JsonObject entry = entries.get(i).getAsJsonObject();
            if (drop.test(entry)) {
                entries.remove(i);
                removed++;
                continue;
            }
            JsonElement children = entry.get(CHILDREN);
            if (children == null || !children.isJsonArray()) { continue; }
            int inner = strip(children.getAsJsonArray(), drop);
            removed += inner;
            if (inner > 0 && children.getAsJsonArray().isEmpty()) { entries.remove(i); }
        }
        return removed;
    }

    static int resolve(LootTable table, String wanted) {
        for (int i = 0; i < table.pools.size(); i++) {
            if (wanted.equals(table.pools.get(i).getName())) { return i; }
        }
        if (MAIN.equals(wanted)) { return table.pools.isEmpty() ? -1 : 0; }
        if (!wanted.startsWith(POOL_PREFIX) || wanted.length() == POOL_PREFIX.length()) { return -1; }
        try {
            int index = Integer.parseInt(wanted.substring(POOL_PREFIX.length()));
            return index >= 0 && index < table.pools.size() ? index : -1;
        }
        catch (NumberFormatException ex) {
            return -1;
        }
    }
}
