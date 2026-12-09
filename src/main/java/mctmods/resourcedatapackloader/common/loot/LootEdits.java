package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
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
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootTableManager;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.SetCount;

public final class LootEdits {
    static final String POOLS = "pools";
    static final String SET = "set";
    static final String REPLACE = "replace";
    private static final String POOL = "pool";
    private static final String ROLLS = "rolls";
    private static final String BONUS_ROLLS = "bonusRolls";
    private static final String CONDITIONS = "conditions";
    private static final String FUNCTIONS = "functions";
    private static final List<String> POOL_KEYS = Collections.unmodifiableList(Arrays.asList(POOL, ROLLS, BONUS_ROLLS, CONDITIONS, FUNCTIONS));
    private static final String ITEM = "item";
    private static final String ENTRY = "entry";
    private static final String WEIGHT = "weight";
    private static final String QUALITY = "quality";
    private static final String COUNT = "count";
    private static final int LIMIT = 1000000;
    private static final List<String> ENTRY_KEYS = Collections.unmodifiableList(Arrays.asList(POOL, ITEM, ENTRY, SET));
    private static final List<String> SET_KEYS = Collections.unmodifiableList(Arrays.asList(WEIGHT, QUALITY, COUNT));

    private LootEdits() {}

    private static final class PoolEdit {
        final ResourceLocation file;
        final String pool;
        @Nullable RandomValueRange rolls;
        @Nullable RandomValueRange bonusRolls;
        @Nullable LootCondition[] conditions;
        @Nullable LootFunction[] functions;

        PoolEdit(ResourceLocation file, String pool) {
            this.file = file;
            this.pool = pool;
        }
    }

    private static final class EntryEdit {
        final ResourceLocation file;
        @Nullable final String pool;
        @Nullable final String item;
        @Nullable final String entry;
        @Nullable Integer weight;
        @Nullable Integer quality;
        @Nullable RandomValueRange count;

        EntryEdit(ResourceLocation file, @Nullable String pool, @Nullable String item, @Nullable String entry) {
            this.file = file;
            this.pool = pool;
            this.item = item;
            this.entry = entry;
        }

        String label() { return item != null ? item : String.valueOf(entry); }

        boolean matches(LootEntry candidate) {
            if (entry != null) { return entry.equals(candidate.getEntryName()); }
            if (!(candidate instanceof LootEntryItem)) { return false; }
            ResourceLocation id = ((LootEntryItem) candidate).item.getRegistryName();
            return id != null && id.toString().equals(item);
        }
    }

    private static final class Swap {
        final ResourceLocation file;
        final Item item;

        Swap(ResourceLocation file, Item item) {
            this.file = file;
            this.item = item;
        }
    }

    static final class Edits {
        private final List<PoolEdit> pools = new ArrayList<>();
        private final List<EntryEdit> entries = new ArrayList<>();
        private final Map<String, Swap> replace = new LinkedHashMap<>();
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
            String to = Json.text(pair.getValue());
            Item item = to == null ? null : Registries.item(to.trim());
            if (item == null) {
                ContentLog.LOGGER.error("Loot removal {} replaces '{}' with {}, which is not a registered item, ignoring it", file, pair.getKey(), pair.getValue());
                continue;
            }
            if (edits.replace.putIfAbsent(new ResourceLocation(pair.getKey().trim()).toString(), new Swap(file, item)) == null) { read++; }
        }
        return read;
    }

    static int readPools(JsonObject json, ResourceLocation file, Edits edits) {
        int read = 0;
        for (JsonElement element : Json.array(json, POOLS)) {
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
        PoolEdit edit = new PoolEdit(file, pool);
        try {
            if (json.has(ROLLS)) { edit.rolls = parse(json.get(ROLLS), RandomValueRange.class); }
            if (json.has(BONUS_ROLLS)) { edit.bonusRolls = parse(json.get(BONUS_ROLLS), RandomValueRange.class); }
            if (json.has(CONDITIONS)) { edit.conditions = parse(json.get(CONDITIONS), LootCondition[].class); }
            if (json.has(FUNCTIONS)) { edit.functions = parse(json.get(FUNCTIONS), LootFunction[].class); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry for '{}' that does not read ({}), ignoring it", file, pool, ex.getMessage());
            return null;
        }
        if (edit.rolls == null && edit.bonusRolls == null && edit.conditions == null && edit.functions == null) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry for '{}' that changes nothing, ignoring it", file, pool);
            return null;
        }
        return edit;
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
        EntryEdit edit = new EntryEdit(file, pool.isEmpty() ? null : pool, item.isEmpty() ? null : new ResourceLocation(item).toString(), entry.isEmpty() ? null : entry);
        edit.weight = readInt(set, WEIGHT, 0, file);
        edit.quality = readInt(set, QUALITY, -LIMIT, file);
        try {
            if (set.has(COUNT)) { edit.count = parse(set.get(COUNT), RandomValueRange.class); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Loot removal {} gives count {} for {} that does not read ({}), ignoring it", file, set.get(COUNT), edit.label(), ex.getMessage());
        }
        if (edit.weight == null && edit.quality == null && edit.count == null) {
            ContentLog.LOGGER.error("Loot removal {} has an entries edit for {} that changes nothing, ignoring it", file, edit.label());
            return false;
        }
        edits.entries.add(edit);
        return true;
    }

    @Nullable private static Integer readInt(JsonObject set, String key, int least, ResourceLocation file) {
        if (!set.has(key)) { return null; }
        Integer value = Json.whole(set.get(key), least, LIMIT);
        if (value == null) { Json.bad("Loot removal " + file, key, set.get(key), "a whole number from " + least + " to " + LIMIT); }
        return value;
    }

    private static <T> T parse(JsonElement element, Class<T> type) { return LootTableManager.GSON_INSTANCE.fromJson(element, type); }

    static void apply(ResourceLocation name, LootTable table, Edits edits) {
        if (!edits.replace.isEmpty()) { applyReplace(name, table, edits.replace); }
        for (EntryEdit edit : edits.entries) { applyEntry(name, table, edit); }
        for (PoolEdit edit : edits.pools) { applyPool(name, table, edit); }
    }

    private static void applyReplace(ResourceLocation name, LootTable table, Map<String, Swap> replace) {
        Set<String> found = new HashSet<>();
        for (LootPool pool : table.pools) {
            for (int index = 0; index < pool.lootEntries.size(); index++) {
                if (!(pool.lootEntries.get(index) instanceof LootEntryItem)) { continue; }
                LootEntryItem old = (LootEntryItem) pool.lootEntries.get(index);
                ResourceLocation id = old.item.getRegistryName();
                Swap swap = id == null ? null : replace.get(id.toString());
                if (swap == null) { continue; }
                found.add(id.toString());
                pool.lootEntries.set(index, new LootEntryItem(swap.item, old.weight, old.quality, old.functions, old.conditions, old.getEntryName()));
            }
        }
        for (Map.Entry<String, Swap> swap : replace.entrySet()) {
            if (!found.contains(swap.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} replaces item '{}', which no pool has", swap.getValue().file, name, swap.getKey()); }
        }
    }

    private static void applyEntry(ResourceLocation name, LootTable table, EntryEdit edit) {
        List<LootPool> pools = new ArrayList<>();
        if (edit.pool == null) { pools.addAll(table.pools); }
        else {
            LootPool pool = LootRemovals.resolve(table, edit.pool);
            if (pool == null) {
                ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", edit.file, name, edit.pool);
                return;
            }
            pools.add(pool);
        }
        int matched = 0;
        for (LootPool pool : pools) {
            for (LootEntry entry : pool.lootEntries) {
                if (!edit.matches(entry)) { continue; }
                matched++;
                change(name, entry, edit);
            }
        }
        if (matched == 0) { ContentLog.LOGGER.warn("Loot removal {} for table {} names {}, which no pool has", edit.file, name, edit.label()); }
    }

    private static void change(ResourceLocation name, LootEntry entry, EntryEdit edit) {
        if (edit.weight != null) { entry.weight = edit.weight; }
        if (edit.quality != null) { entry.quality = edit.quality; }
        if (edit.count == null) { return; }
        if (entry instanceof LootEntryItem) { append((LootEntryItem) entry, new LootFunction[] {new SetCount(new LootCondition[0], edit.count)}); }
        else { ContentLog.LOGGER.warn("Loot removal {} for table {} sets a count on entry '{}', which is not an item entry, ignoring the count", edit.file, name, entry.getEntryName()); }
    }

    private static void applyPool(ResourceLocation name, LootTable table, PoolEdit edit) {
        LootPool pool = LootRemovals.resolve(table, edit.pool);
        if (pool == null) {
            ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", edit.file, name, edit.pool);
            return;
        }
        try {
            if (edit.rolls != null) { pool.setRolls(edit.rolls); }
            if (edit.bonusRolls != null) { pool.setBonusRolls(edit.bonusRolls); }
            if (edit.conditions != null) {
                pool.poolConditions.clear();
                pool.poolConditions.addAll(Arrays.asList(edit.conditions));
            }
            if (edit.functions != null) {
                for (LootEntry entry : pool.lootEntries) {
                    if (entry instanceof LootEntryItem) { append((LootEntryItem) entry, edit.functions); }
                }
            }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not edit pool '{}' of loot table {}", edit.pool, name, ex);
        }
    }

    private static void append(LootEntryItem entry, LootFunction[] added) {
        int have = entry.functions == null ? 0 : entry.functions.length;
        LootFunction[] merged = new LootFunction[have + added.length];
        if (have > 0) { System.arraycopy(entry.functions, 0, merged, 0, have); }
        System.arraycopy(added, 0, merged, have, added.length);
        entry.functions = merged;
    }
}
