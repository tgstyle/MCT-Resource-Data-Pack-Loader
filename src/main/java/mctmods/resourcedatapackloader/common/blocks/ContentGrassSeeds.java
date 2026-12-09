package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.Deserializers;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.LootTableLoadEvent;

public final class ContentGrassSeeds {
    private static final String KIND = "grass seeds file";
    private static final String ADD = "add";
    private static final String REMOVE = "remove";
    private static final String POOLS = "pools";
    private static final String ENTRIES = "entries";
    private static final String CHILDREN = "children";
    private static final String TYPE = "type";
    private static final String NAME = "name";
    private static final String WEIGHT = "weight";
    private static final String WHEAT = "minecraft:wheat_seeds";
    private static final int WHEAT_WEIGHT = 10;
    private static final String ITEM_TYPE = "minecraft:item";
    private static final String TABLE_PATH = "loot_tables/grass_seeds.json";
    private static final ResourceLocation PICKS = ResourceDataPackLoader.id("grass_seeds");
    private static final Set<ResourceLocation> TABLES = Set.of(ResourceLocation.fromNamespaceAndPath("minecraft", "blocks/grass"), ResourceLocation.fromNamespaceAndPath("minecraft", "blocks/tall_grass"));
    private static final List<String> KEYS = List.of("requires", ADD, REMOVE);
    private static final List<String> ENTRY_KEYS = List.of("item", WEIGHT);
    private static final Gson LOOT = Deserializers.createLootTableSerializer().create();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<Removal> REMOVALS = new ArrayList<>();
    private static final List<Addition> ADDITIONS = new ArrayList<>();
    private static boolean wheatRemoved;

    private ContentGrassSeeds() {}

    private record Removal(ResourceLocation file, String id) {}

    private record Addition(String id, int weight) {}

    public static synchronized void generate() {
        if (!GENERATION.stale()) { return; }
        REMOVALS.clear();
        ADDITIONS.clear();
        Json.eachObject(PackManager.GRASS_SEEDS, KIND, ContentGrassSeeds::read);
        GeneratedResources.remove(PackType.SERVER_DATA, TABLE_PATH);
        wheatRemoved = REMOVALS.stream().anyMatch(removal -> WHEAT.equals(removal.id()));
        for (Removal removal : REMOVALS) {
            if (!WHEAT.equals(removal.id())) { ContentLog.LOGGER.error("Grass seeds file {} removes {}, which matched no seed entry", removal.file(), removal.id()); }
        }
        if (ADDITIONS.isEmpty()) { return; }
        JsonArray picks = new JsonArray();
        if (!wheatRemoved) { picks.add(pick(WHEAT, WHEAT_WEIGHT)); }
        for (Addition addition : ADDITIONS) { picks.add(pick(addition.id(), addition.weight())); }
        JsonObject pool = new JsonObject();
        pool.addProperty("rolls", 1);
        pool.add(ENTRIES, picks);
        JsonArray pools = new JsonArray();
        pools.add(pool);
        JsonObject table = new JsonObject();
        table.add("pools", pools);
        GeneratedResources.put(PackType.SERVER_DATA, PICKS.getNamespace(), TABLE_PATH, table.toString());
        Summary.info("content.grassseeds", "Loaded " + ADDITIONS.size() + " grass seed(s)");
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (String id : Json.names(json, REMOVE)) { REMOVALS.add(new Removal(key, IdNames.namespaced(id))); }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, ADD, new JsonArray()), "An add entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, ADD, ENTRY_KEYS);
            Item item = ContentStacks.find(key, Json.text(entry, "item", ""));
            if (item != null) { ADDITIONS.add(new Addition(ContentStacks.id(item), Json.atLeast(entry, WEIGHT, 10, 1))); }
        }
    }

    private static synchronized boolean idle() { return REMOVALS.isEmpty() && ADDITIONS.isEmpty(); }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        ResourceLocation name = event.getName();
        if (!TABLES.contains(name) || idle()) { return; }
        try {
            JsonObject json = LOOT.toJsonTree(event.getTable()).getAsJsonObject();
            boolean swapped = false;
            for (JsonElement pool : json.getAsJsonArray(POOLS)) { swapped |= swap(pool.getAsJsonObject().getAsJsonArray(ENTRIES)); }
            if (!swapped) {
                ContentLog.LOGGER.warn("Grass seeds files change nothing in loot table {}, since it holds no wheat seeds entry", name);
                return;
            }
            event.setTable(ForgeHooks.loadLootTable(LOOT, name, json, true));
        }
        catch (JsonParseException | IllegalStateException ex) {
            ContentLog.LOGGER.error("Could not change the seeds in loot table {}", name, ex);
        }
    }

    private static boolean swap(JsonArray entries) {
        boolean found = false;
        for (int i = entries.size() - 1; i >= 0; i--) {
            if (!entries.get(i).isJsonObject()) { continue; }
            JsonObject entry = entries.get(i).getAsJsonObject();
            if (ITEM_TYPE.equals(IdNames.namespaced(Json.text(entry, TYPE))) && WHEAT.equals(IdNames.namespaced(Json.text(entry, NAME)))) {
                found = true;
                if (ADDITIONS.isEmpty()) {
                    if (wheatRemoved) { entries.remove(i); }
                }
                else {
                    entry.addProperty(TYPE, "minecraft:loot_table");
                    entry.addProperty(NAME, PICKS.toString());
                }
                continue;
            }
            if (entry.has(CHILDREN) && entry.get(CHILDREN).isJsonArray()) { found |= swap(entry.getAsJsonArray(CHILDREN)); }
        }
        return found;
    }

    private static JsonObject pick(String id, int weight) {
        JsonObject pick = new JsonObject();
        pick.addProperty(TYPE, ITEM_TYPE);
        pick.addProperty(NAME, id);
        pick.addProperty(WEIGHT, weight);
        return pick;
    }
}
