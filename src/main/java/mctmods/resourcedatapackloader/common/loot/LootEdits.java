package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.Deserializers;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctions;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditions;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraftforge.registries.ForgeRegistries;

public final class LootEdits {
    static final String POOLS = "pools";
    static final String SET = "set";
    static final String REPLACE = "replace";
    private static final String POOL = "pool";
    private static final String ROLLS = "rolls";
    private static final String BONUS_ROLLS = "bonusRolls";
    private static final String CONDITIONS = "conditions";
    private static final String FUNCTIONS = "functions";
    private static final List<String> POOL_KEYS = List.of(POOL, ROLLS, BONUS_ROLLS, CONDITIONS, FUNCTIONS);
    private static final String ITEM = "item";
    private static final String ENTRY = "entry";
    private static final String WEIGHT = "weight";
    private static final String QUALITY = "quality";
    private static final String COUNT = "count";
    private static final int LIMIT = 1000000;
    private static final List<String> ENTRY_KEYS = List.of(POOL, ITEM, ENTRY, SET);
    private static final List<String> SET_KEYS = List.of(WEIGHT, QUALITY, COUNT);
    private static final Gson LOOT = Deserializers.createLootTableSerializer().create();

    private LootEdits() {}

    private record PoolEdit(ResourceLocation file, String pool, @Nullable NumberProvider rolls, @Nullable NumberProvider bonusRolls, @Nullable LootItemCondition[] conditions, @Nullable LootItemFunction[] functions) {}

    private record EntryEdit(ResourceLocation file, @Nullable String pool, @Nullable ResourceLocation item, @Nullable ResourceLocation entry, @Nullable Integer weight, @Nullable Integer quality, @Nullable NumberProvider count) {
        String label() { return item != null ? item.toString() : String.valueOf(entry); }

        boolean matches(LootPoolSingletonContainer candidate) {
            if (entry != null) { return entry.equals(LootRemovals.yielded(candidate)); }
            return item != null && candidate instanceof LootItem held && item.equals(ForgeRegistries.ITEMS.getKey(held.item));
        }
    }

    private record Swap(ResourceLocation file, Item item) {}

    static final class Edits {
        private final List<PoolEdit> pools = new ArrayList<>();
        private final List<EntryEdit> entries = new ArrayList<>();
        private final Map<ResourceLocation, Swap> replace = new LinkedHashMap<>();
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
            ResourceLocation from = ContentParser.location(pair.getKey());
            ResourceLocation to = pair.getValue().isJsonPrimitive() ? ContentParser.location(pair.getValue().getAsString()) : null;
            if (from == null || to == null || !ForgeRegistries.ITEMS.containsKey(to)) {
                ContentLog.LOGGER.error("Loot removal {} replaces '{}' with {}, which is not a registered item, ignoring it", file, pair.getKey(), pair.getValue());
                continue;
            }
            if (edits.replace.putIfAbsent(from, new Swap(file, ForgeRegistries.ITEMS.getValue(to))) == null) { read++; }
        }
        return read;
    }

    static int readPools(JsonObject json, ResourceLocation file, Edits edits) {
        if (!GsonHelper.isArrayNode(json, POOLS)) { return 0; }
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
        PoolEdit edit;
        try {
            edit = new PoolEdit(file, pool, parse(json, ROLLS, NumberProvider.class), parse(json, BONUS_ROLLS, NumberProvider.class), parse(json, CONDITIONS, LootItemCondition[].class), parse(json, FUNCTIONS, LootItemFunction[].class));
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Loot removal {} has a pools entry for '{}' that does not read ({}), ignoring it", file, pool, ex.getMessage());
            return null;
        }
        if (edit.rolls() == null && edit.bonusRolls() == null && edit.conditions() == null && edit.functions() == null) {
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
        ResourceLocation itemId = item.isEmpty() ? null : ContentParser.location(item);
        ResourceLocation entryId = entry.isEmpty() ? null : LootRemovals.id(entry);
        if (itemId == null && entryId == null) {
            ContentLog.LOGGER.error("Loot removal {} has an entries edit {} with an id that does not read, ignoring it", file, json);
            return false;
        }
        NumberProvider count = null;
        try {
            count = parse(set, COUNT, NumberProvider.class);
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Loot removal {} gives count {} for {} that does not read ({}), ignoring the count", file, set.get(COUNT), item.isEmpty() ? entry : item, ex.getMessage());
        }
        EntryEdit edit = new EntryEdit(file, pool.isEmpty() ? null : pool, itemId, entryId, readInt(set, WEIGHT, 0, file), readInt(set, QUALITY, -LIMIT, file), count);
        if (edit.weight() == null && edit.quality() == null && edit.count() == null) {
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

    @Nullable private static <T> T parse(JsonObject json, String key, Class<T> type) { return json.has(key) ? LOOT.fromJson(json.get(key), type) : null; }

    static void apply(ResourceLocation name, LootTable table, Edits edits) {
        if (!edits.replace.isEmpty()) { applyReplace(name, table, edits.replace); }
        for (EntryEdit edit : edits.entries) { applyEntry(name, table, edit); }
        for (PoolEdit edit : edits.pools) { applyPool(name, table, edit); }
    }

    private static void collect(LootPoolEntryContainer[] entries, List<LootPoolSingletonContainer> into) {
        for (LootPoolEntryContainer entry : entries) {
            if (entry instanceof LootPoolSingletonContainer single) { into.add(single); }
        }
    }

    private static void applyReplace(ResourceLocation name, LootTable table, Map<ResourceLocation, Swap> replace) {
        Set<ResourceLocation> found = new HashSet<>();
        List<LootPoolSingletonContainer> singles = new ArrayList<>();
        for (LootPool pool : table.pools) { collect(pool.entries, singles); }
        for (LootPoolSingletonContainer single : singles) {
            if (!(single instanceof LootItem held)) { continue; }
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(held.item);
            Swap swap = id == null ? null : replace.get(id);
            if (swap == null) { continue; }
            found.add(id);
            held.item = swap.item();
        }
        for (Map.Entry<ResourceLocation, Swap> swap : replace.entrySet()) {
            if (!found.contains(swap.getKey())) { ContentLog.LOGGER.warn("Loot removal {} for table {} replaces item '{}', which no pool has", swap.getValue().file(), name, swap.getKey()); }
        }
    }

    private static void applyEntry(ResourceLocation name, LootTable table, EntryEdit edit) {
        List<LootPool> pools = new ArrayList<>();
        if (edit.pool() == null) { pools.addAll(table.pools); }
        else {
            LootPool pool = LootRemovals.resolve(table, edit.pool());
            if (pool == null) {
                ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", edit.file(), name, edit.pool());
                return;
            }
            pools.add(pool);
        }
        List<LootPoolSingletonContainer> singles = new ArrayList<>();
        for (LootPool pool : pools) { collect(pool.entries, singles); }
        int matched = 0;
        for (LootPoolSingletonContainer single : singles) {
            if (!edit.matches(single)) { continue; }
            matched++;
            change(single, edit);
        }
        if (matched == 0) { ContentLog.LOGGER.warn("Loot removal {} for table {} names {}, which no pool has", edit.file(), name, edit.label()); }
    }

    private static void change(LootPoolSingletonContainer entry, EntryEdit edit) {
        if (edit.weight() != null) { entry.weight = edit.weight(); }
        if (edit.quality() != null) { entry.quality = edit.quality(); }
        if (edit.count() == null) { return; }
        LootItemFunction[] merged = Arrays.copyOf(entry.functions, entry.functions.length + 1);
        merged[merged.length - 1] = SetItemCountFunction.setCount(edit.count()).build();
        entry.functions = merged;
        entry.compositeFunction = LootItemFunctions.compose(merged);
    }

    private static void applyPool(ResourceLocation name, LootTable table, PoolEdit edit) {
        LootPool pool = LootRemovals.resolve(table, edit.pool());
        if (pool == null) {
            ContentLog.LOGGER.warn("Loot removal {} for table {} names pool '{}', which the table does not have", edit.file(), name, edit.pool());
            return;
        }
        try {
            if (edit.rolls() != null) { pool.setRolls(edit.rolls()); }
            if (edit.bonusRolls() != null) { pool.setBonusRolls(edit.bonusRolls()); }
            if (edit.conditions() != null) {
                pool.conditions = edit.conditions();
                pool.compositeCondition = LootItemConditions.andConditions(edit.conditions());
            }
            if (edit.functions() != null) {
                LootItemFunction[] merged = Arrays.copyOf(pool.functions, pool.functions.length + edit.functions().length);
                System.arraycopy(edit.functions(), 0, merged, pool.functions.length, edit.functions().length);
                pool.functions = merged;
                pool.compositeFunction = LootItemFunctions.compose(merged);
            }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not edit pool '{}' of loot table {}", edit.pool(), name, ex);
        }
    }
}
