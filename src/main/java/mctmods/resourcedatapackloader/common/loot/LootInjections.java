package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public final class LootInjections {
    private static final String TARGET = "target";
    private static final String POOLS = "pools";
    private static final String WHERE = "where";
    private static final String CONDITIONS = "conditions";
    private static final List<String> INJECTION_KEYS = List.of("requires", TARGET, POOLS, WHERE);
    private static final Map<Identifier, List<JsonElement>> BY_TABLE = new LinkedHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private LootInjections() {}

    private static void reload() {
        int[] count = new int[1];
        GENERATION.load(!Config.data.lootInjectionsOff(), BY_TABLE::clear, PackManager.LOOT_INJECTIONS, "loot injection", (key, json) -> read(key, json, count), () -> {
            if (count[0] > 0) { Summary.info("loot.injected", "Loaded " + count[0] + " loot pool injection(s) across " + BY_TABLE.size() + " table(s)"); }
        });
    }

    private static void read(Identifier key, JsonObject json, int[] count) {
        Json.unknownKeys(json, "the top level", INJECTION_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String target = Json.required(json, TARGET, key, "Loot injection {} has no target table, ignoring it");
        if (target.isEmpty()) { return; }
        Identifier table = ContentParser.location(target);
        if (table == null) {
            ContentLog.LOGGER.error("Loot injection {} names the table '{}', which is not a valid id, ignoring it", key, target);
            return;
        }
        if (Json.missing(json, POOLS, key, "Loot injection {} has no pools, ignoring it")) { return; }
        List<JsonElement> pools = BY_TABLE.computeIfAbsent(table, _ -> new ArrayList<>());
        WhereRule where = WhereRule.parseMember(json, WHERE);
        for (JsonElement element : Json.getJsonArray(json, POOLS)) {
            if (!where.anywhere() && element.isJsonObject()) {
                JsonObject pool = element.getAsJsonObject();
                JsonArray conditions = pool.has(CONDITIONS) && pool.get(CONDITIONS).isJsonArray() ? pool.getAsJsonArray(CONDITIONS) : new JsonArray();
                conditions.add(WhereCondition.asCondition(where));
                pool.add(CONDITIONS, conditions);
            }
            pools.add(element.isJsonObject() ? LineCompat.lootOut(element.getAsJsonObject()) : element);
            count[0]++;
        }
    }

    private static synchronized List<JsonElement> poolsFor(Identifier name) {
        if (GENERATION.stale()) { reload(); }
        List<JsonElement> pools = BY_TABLE.get(name);
        return pools == null ? null : List.copyOf(pools);
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (Config.data.lootInjectionsOff()) { return; }
        List<JsonElement> pools = poolsFor(event.getName());
        if (pools == null) { return; }
        LootTable table = event.getTable();
        RegistryOps<JsonElement> ops = LineCompat.lootOps(event);
        for (JsonElement pool : pools) {
            try { table.addPool(LootPool.CODEC.parse(ops, pool).getOrThrow(JsonParseException::new)); }
            catch (RuntimeException ex) {
                ContentLog.LOGGER.error("Could not add an injected pool to loot table {}. A pool with the same name may already be there, give each injected pool its own name", event.getName(), ex);
            }
        }
    }
}
