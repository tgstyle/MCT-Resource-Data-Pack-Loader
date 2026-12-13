package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.loot.LootOps;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public final class LootRemovals {
    private static final String CLEAR = "clear";
    private static final String ENTRIES = "entries";
    private static final String ITEMS = "items";
    private static final String CHILDREN = "children";
    private static final String MAIN = "main";
    private static final String POOL_PREFIX = "pool";
    private static final List<String> REMOVAL_KEYS = List.of("requires", LootTargets.TARGET, LootTargets.TARGET_TYPE, CLEAR, ENTRIES, ITEMS, LootEdits.POOLS, LootEdits.REPLACE);
    private static final List<String> PICK_KEYS = List.of("pool", "entry");
    private static final Map<LootTargets, Removal> BY_TARGET = new LinkedHashMap<>();
    private static final Map<ResourceLocation, List<LootItemForm>> ROLLED = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private LootRemovals() {}

    private record Pick(ResourceLocation file, String pool, String entry) {}

    private static final class Removal {
        boolean clear;
        final List<Pick> picks = new ArrayList<>();
        final Map<LootItemForm, ResourceLocation> items = new LinkedHashMap<>();
        final LootEdits.Edits edits = new LootEdits.Edits();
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

    private static synchronized void addRolled(ResourceLocation table, List<LootItemForm> forms) { ROLLED.computeIfAbsent(table, k -> new ArrayList<>()).addAll(forms); }

    public static synchronized void stripRolled(ResourceLocation table, List<ItemStack> stacks) {
        List<LootItemForm> forms = ROLLED.get(table);
        if (forms == null) { return; }
        stacks.removeIf(stack -> {
            for (LootItemForm form : forms) {
                if (form.matches(stack)) { return true; }
            }
            return false;
        });
    }

    private static void read(ResourceLocation key, JsonObject json, int[] count) {
        Json.unknownKeys(json, "the top level", REMOVAL_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        LootTargets targets = LootTargets.read(json, key, "Loot removal");
        if (targets == null) { return; }
        if (!json.has(CLEAR) && !json.has(ENTRIES) && !json.has(ITEMS) && !json.has(LootEdits.POOLS) && !json.has(LootEdits.REPLACE)) {
            ContentLog.LOGGER.error("Loot removal {} has none of clear, entries, items, pools or replace, ignoring it", key);
            return;
        }
        Removal removal = BY_TARGET.computeIfAbsent(targets, k -> new Removal());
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

    private static synchronized List<Removal> removalsFor(ResourceLocation name) {
        if (GENERATION.stale()) { reload(); }
        List<Removal> found = new ArrayList<>();
        for (Map.Entry<LootTargets, Removal> rule : BY_TARGET.entrySet()) {
            if (rule.getKey().matches(name)) { found.add(rule.getValue()); }
        }
        return found;
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (Config.data.lootRemovalsOff()) { return; }
        ResourceLocation name = event.getName();
        for (Removal removal : removalsFor(name)) {
            apply(event, name, removal);
            if (!removal.clear) { LootEdits.apply(name, event.getTable(), removal.edits, RegistryOps.create(JsonOps.INSTANCE, event.getRegistries()), RegistryOps.create(JsonOps.INSTANCE, LootOps.direct(event.getRegistries()))); }
        }
    }

    private static void apply(LootTableLoadEvent event, ResourceLocation name, Removal removal) {
        LootTable table = event.getTable();
        if (removal.clear) {
            table.pools.clear();
            return;
        }
        Map<Integer, List<Pick>> byPool = new TreeMap<>();
        for (Pick pick : removal.picks) {
            int index = resolve(table, pick.pool());
            if (index < 0) { ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", pick.file(), name, pick.pool()); }
            else { byPool.computeIfAbsent(index, k -> new ArrayList<>()).add(pick); }
        }
        RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, event.getRegistries());
        RegistryOps<JsonElement> encodeOps = RegistryOps.create(JsonOps.INSTANCE, LootOps.direct(event.getRegistries()));
        Map<LootItemForm, ResourceLocation> atLoad = new LinkedHashMap<>();
        List<LootItemForm> rolled = new ArrayList<>();
        for (Map.Entry<LootItemForm, ResourceLocation> item : removal.items.entrySet()) {
            if (!item.getKey().needsStack()) { atLoad.put(item.getKey(), item.getValue()); }
            else if (item.getKey().bind(ops, item.getValue())) { rolled.add(item.getKey()); }
        }
        if (!rolled.isEmpty()) { addRolled(name, rolled); }
        Set<LootItemForm> foundItems = new HashSet<>();
        for (int index = 0; index < table.pools.size(); index++) {
            List<Pick> picks = byPool.getOrDefault(index, List.of());
            if (!picks.isEmpty() || !atLoad.isEmpty()) { rebuild(name, table, index, picks, atLoad.keySet(), foundItems, ops, encodeOps); }
        }
        for (Map.Entry<LootItemForm, ResourceLocation> item : atLoad.entrySet()) {
            if (!foundItems.contains(item.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} names item '{}', which no pool has", item.getValue(), name, item.getKey()); }
        }
    }

    private static void rebuild(ResourceLocation name, LootTable table, int index, List<Pick> picks, Set<LootItemForm> items, Set<LootItemForm> foundItems, RegistryOps<JsonElement> ops, RegistryOps<JsonElement> encodeOps) {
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
        String type = typeOf(entry);
        String id = yielded(entry);
        if (id.isEmpty()) { return false; }
        boolean hit = wanted.contains(id);
        if (hit) { foundEntries.add(id); }
        if (!"item".equals(type)) { return hit; }
        for (LootItemForm form : items) {
            if (!form.matchesId(id)) { continue; }
            foundItems.add(form);
            hit = true;
        }
        return hit;
    }

    static String typeOf(JsonObject entry) { return IdNames.bare(Json.text(entry, "type")); }

    static String yielded(JsonObject entry) {
        String type = typeOf(entry);
        String yielded = "loot_table".equals(type) ? Json.text(entry, "value") : "item".equals(type) || "tag".equals(type) ? Json.text(entry, "name") : "";
        return yielded.isEmpty() ? "" : IdNames.namespaced(yielded);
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
