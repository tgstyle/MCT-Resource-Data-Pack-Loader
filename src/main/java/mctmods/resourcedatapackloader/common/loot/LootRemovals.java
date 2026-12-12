package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class LootRemovals {
    private static final String TARGET = "target";
    private static final String CLEAR = "clear";
    private static final String ENTRIES = "entries";
    private static final String ITEMS = "items";
    private static final String MAIN = "main";
    private static final String POOL_PREFIX = "pool";
    private static final List<String> REMOVAL_KEYS = Collections.unmodifiableList(Arrays.asList("requires", TARGET, LootTargets.TARGET_TYPE, CLEAR, ENTRIES, ITEMS, LootEdits.POOLS, LootEdits.REPLACE));
    private static final List<String> PICK_KEYS = Collections.unmodifiableList(Arrays.asList("pool", "entry"));
    private static final Map<LootTargets, Removal> BY_TARGET = new LinkedHashMap<>();
    private static final Map<LootTable, List<LootItemForm>> ROLLED = Collections.synchronizedMap(new WeakHashMap<>());
    private static final PackGeneration GENERATION = new PackGeneration();

    private LootRemovals() {}

    private static final class Pick {
        final ResourceLocation file;
        final String pool;
        final String entry;

        Pick(ResourceLocation file, String pool, String entry) {
            this.file = file;
            this.pool = pool;
            this.entry = entry;
        }
    }

    private static final class Removal {
        boolean clear;
        final List<Pick> picks = new ArrayList<>();
        final Map<LootItemForm, ResourceLocation> items = new LinkedHashMap<>();
        final LootEdits.Edits edits = new LootEdits.Edits();
    }

    private static void reload() {
        int[] count = new int[1];
        GENERATION.load(Config.data.lootRemovals, LootRemovals::clearRules, PackManager.LOOT_REMOVALS, "loot removal", (key, json) -> read(key, json, count), () -> {
            if (count[0] > 0) { Summary.info("loot.removed", "Loaded " + count[0] + " loot removal(s) across " + BY_TARGET.size() + " target(s)"); }
        });
    }

    private static void clearRules() {
        BY_TARGET.clear();
        ROLLED.clear();
    }

    public static void stripRolled(LootTable table, List<ItemStack> stacks) {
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
        if (JsonUtils.isJsonArray(json, ENTRIES)) {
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
                removal.picks.add(new Pick(key, pool, entry));
                count[0]++;
            }
        }
        for (JsonElement element : Json.array(json, ITEMS)) {
            LootItemForm form = LootItemForm.read(element, key);
            if (form == null) { continue; }
            removal.items.putIfAbsent(form, key);
            count[0]++;
        }
        count[0] += LootEdits.readPools(json, key, removal.edits);
        count[0] += LootEdits.readReplace(json, key, removal.edits);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLootTableLoad(LootTableLoadEvent event) {
        if (!Config.data.lootRemovals) { return; }
        if (GENERATION.stale()) { reload(); }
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
        LootPool pool = resolve(table, pick.pool);
        if (pool == null) {
            ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", pick.file, name, pick.pool);
            return;
        }
        try {
            if (!has(pool, pick.entry)) {
                ContentLog.LOGGER.warn("Loot removal {} for table {} names entry '{}', which pool '{}' does not have", pick.file, name, pick.entry, pick.pool);
                return;
            }
            pool.removeEntry(pick.entry);
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not remove entry '{}' from pool '{}' of loot table {}", pick.entry, pick.pool, name, ex);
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
        if (!rolled.isEmpty()) { ROLLED.computeIfAbsent(table, k -> new ArrayList<>()).addAll(rolled); }
        for (LootPool pool : table.pools) {
            try {
                List<String> names = new ArrayList<>();
                for (LootEntry entry : pool.lootEntries) {
                    if (!(entry instanceof LootEntryItem) || ((LootEntryItem) entry).item.getRegistryName() == null) { continue; }
                    String id = ((LootEntryItem) entry).item.getRegistryName().toString();
                    boolean removed = false;
                    for (LootItemForm form : atLoad.keySet()) {
                        if (!form.matchesId(id)) { continue; }
                        found.add(form);
                        removed = true;
                    }
                    if (removed) { names.add(entry.getEntryName()); }
                }
                for (String entryName : names) { pool.removeEntry(entryName); }
            }
            catch (RuntimeException ex) {
                ContentLog.LOGGER.error("Could not remove items from pool '{}' of loot table {}", pool.getName(), name, ex);
            }
        }
        for (Map.Entry<LootItemForm, ResourceLocation> item : atLoad.entrySet()) {
            if (!found.contains(item.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} names item '{}', which no pool has", item.getValue(), name, item.getKey()); }
        }
    }

    private static boolean has(LootPool pool, String entryName) {
        for (LootEntry entry : pool.lootEntries) {
            if (entryName.equals(entry.getEntryName())) { return true; }
        }
        return false;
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
