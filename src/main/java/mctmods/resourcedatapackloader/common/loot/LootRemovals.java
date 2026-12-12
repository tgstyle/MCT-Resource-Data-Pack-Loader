package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.CompositeEntryBase;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class LootRemovals {
    private static final String CLEAR = "clear";
    private static final String ENTRIES = "entries";
    private static final String ITEMS = "items";
    private static final String MAIN = "main";
    private static final String POOL_PREFIX = "pool";
    private static final List<String> REMOVAL_KEYS = List.of("requires", LootTargets.TARGET, LootTargets.TARGET_TYPE, CLEAR, ENTRIES, ITEMS, LootEdits.POOLS, LootEdits.REPLACE);
    private static final List<String> PICK_KEYS = List.of("pool", "entry");
    private static final Map<LootTargets, Removal> BY_TARGET = new LinkedHashMap<>();
    private static final Map<ResourceLocation, List<LootItemForm>> ROLLED = Collections.synchronizedMap(new HashMap<>());
    private static final PackGeneration GENERATION = new PackGeneration();

    private LootRemovals() {}

    private record Pick(ResourceLocation file, String pool, ResourceLocation entry) {}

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
                ResourceLocation entry = id(Json.text(element.getAsJsonObject(), "entry", ""));
                if (pool.isEmpty() || entry == null) {
                    ContentLog.LOGGER.error("Loot removal {} has an entry without a pool and a valid entry id, ignoring it", key);
                    continue;
                }
                removal.picks.add(new Pick(key, pool, entry));
                count[0]++;
            }
        }
        for (JsonElement element : items(json)) {
            LootItemForm form = LootItemForm.read(element, key);
            if (form == null) { continue; }
            removal.items.putIfAbsent(form, key);
            count[0]++;
        }
        count[0] += LootEdits.readPools(json, key, removal.edits);
        count[0] += LootEdits.readReplace(json, key, removal.edits);
    }

    private static JsonArray items(JsonObject json) {
        if (!json.has(ITEMS)) { return new JsonArray(); }
        if (json.get(ITEMS).isJsonArray()) { return Json.getJsonArray(json, ITEMS); }
        JsonArray single = new JsonArray();
        single.add(json.get(ITEMS));
        return single;
    }

    static ResourceLocation id(String value) { return ContentParser.location(value.startsWith("#") ? value.substring(1) : value); }

    private static synchronized void refresh() {
        if (GENERATION.stale()) { reload(); }
    }

    public static void stripRolled(ResourceLocation table, List<ItemStack> stacks) {
        List<LootItemForm> forms = ROLLED.get(table);
        if (forms == null) { return; }
        stacks.removeIf(stack -> {
            for (LootItemForm form : forms) {
                if (form.matches(stack)) { return true; }
            }
            return false;
        });
    }

    private static void clearRules() {
        BY_TARGET.clear();
        ROLLED.clear();
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (Config.data.lootRemovalsOff()) { return; }
        refresh();
        LootTable table = event.getTable();
        if (table == null) { return; }
        for (Map.Entry<LootTargets, Removal> rule : BY_TARGET.entrySet()) {
            if (rule.getKey().matches(event.getName())) { apply(event.getName(), table, rule.getValue()); }
        }
    }

    private static void apply(ResourceLocation name, LootTable table, Removal removal) {
        if (removal.clear) {
            table.pools.clear();
            return;
        }
        for (Pick pick : removal.picks) { removeEntry(name, table, pick); }
        if (!removal.items.isEmpty()) { removeItems(name, table, removal.items); }
        LootEdits.apply(name, table, removal.edits);
    }

    private static void removeEntry(ResourceLocation name, LootTable table, Pick pick) {
        LootPool pool = resolve(table, pick.pool());
        if (pool == null) {
            ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", pick.file(), name, pick.pool());
            return;
        }
        try {
            boolean[] hit = new boolean[1];
            pool.entries = filter(pool.entries, entry -> {
                boolean match = pick.entry().equals(yielded(entry));
                hit[0] |= match;
                return match;
            });
            if (!hit[0]) { ContentLog.LOGGER.warn("Loot removal {} for table {} names entry '{}', which pool '{}' does not have", pick.file(), name, pick.entry(), pick.pool()); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not remove entry '{}' from pool '{}' of loot table {}", pick.entry(), pick.pool(), name, ex);
        }
    }

    private static void removeItems(ResourceLocation name, LootTable table, Map<LootItemForm, ResourceLocation> items) {
        Set<LootItemForm> found = new HashSet<>();
        List<LootItemForm> rolled = new ArrayList<>();
        Map<LootItemForm, ResourceLocation> atLoad = new LinkedHashMap<>();
        for (Map.Entry<LootItemForm, ResourceLocation> item : items.entrySet()) {
            if (item.getKey().needsStack()) { rolled.add(item.getKey()); }
            else { atLoad.put(item.getKey(), item.getValue()); }
        }
        if (!rolled.isEmpty()) { ROLLED.computeIfAbsent(name, k -> new ArrayList<>()).addAll(rolled); }
        for (LootPool pool : table.pools) {
            try {
                pool.entries = filter(pool.entries, entry -> {
                    if (!(entry instanceof LootItem item)) { return false; }
                    ResourceLocation id = ForgeRegistries.ITEMS.getKey(item.item);
                    if (id == null) { return false; }
                    boolean match = false;
                    for (LootItemForm form : atLoad.keySet()) {
                        if (!form.matchesId(id.toString())) { continue; }
                        found.add(form);
                        match = true;
                    }
                    return match;
                });
            }
            catch (RuntimeException ex) {
                ContentLog.LOGGER.error("Could not remove items from pool '{}' of loot table {}", pool.getName(), name, ex);
            }
        }
        for (Map.Entry<LootItemForm, ResourceLocation> item : atLoad.entrySet()) {
            if (!found.contains(item.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} names item '{}', which no pool has", item.getValue(), name, item.getKey()); }
        }
    }

    static ResourceLocation yielded(LootPoolEntryContainer entry) {
        if (entry instanceof LootItem item) { return ForgeRegistries.ITEMS.getKey(item.item); }
        if (entry instanceof TagEntry tag) { return tag.tag.location(); }
        if (entry instanceof LootTableReference reference) { return reference.name; }
        return null;
    }

    private static LootPoolEntryContainer[] filter(LootPoolEntryContainer[] source, Predicate<LootPoolEntryContainer> drop) {
        List<LootPoolEntryContainer> kept = new ArrayList<>();
        for (LootPoolEntryContainer entry : source) {
            if (drop.test(entry)) { continue; }
            if (entry instanceof CompositeEntryBase composite) {
                LootPoolEntryContainer[] children = filter(composite.children, drop);
                if (children.length == 0 && composite.children.length > 0) { continue; }
                if (children.length != composite.children.length) {
                    composite.children = children;
                    composite.composedChildren = composite.compose(children);
                }
            }
            kept.add(entry);
        }
        return kept.toArray(new LootPoolEntryContainer[0]);
    }

    static LootPool resolve(LootTable table, String wanted) {
        for (LootPool pool : table.pools) {
            if (wanted.equals(pool.getName())) { return pool; }
        }
        if (MAIN.equals(wanted)) { return table.pools.isEmpty() ? null : table.pools.get(0); }
        if (!wanted.startsWith(POOL_PREFIX) || wanted.length() == POOL_PREFIX.length()) { return null; }
        try {
            int index = Integer.parseInt(wanted.substring(POOL_PREFIX.length()));
            return index >= 0 && index < table.pools.size() ? table.pools.get(index) : null;
        }
        catch (NumberFormatException ex) {
            return null;
        }
    }
}
