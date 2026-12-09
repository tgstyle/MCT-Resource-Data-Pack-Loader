package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.loot.LootOps;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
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
import java.util.List;
import java.util.Set;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public final class ContentGrassSeeds {
    private static final String KIND = "grass seeds file";
    private static final String ADD = "add";
    private static final String REMOVE = "remove";
    private static final String ENTRIES = "entries";
    private static final String CHILDREN = "children";
    private static final String TYPE = "type";
    private static final String NAME = "name";
    private static final String WEIGHT = "weight";
    private static final String WHEAT = "minecraft:wheat_seeds";
    private static final int WHEAT_WEIGHT = 10;
    private static final String ITEM_TYPE = "minecraft:item";
    private static final Set<ResourceLocation> TABLES = Set.of(ResourceLocation.withDefaultNamespace("blocks/short_grass"), ResourceLocation.withDefaultNamespace("blocks/tall_grass"));
    private static final List<String> KEYS = List.of("requires", ADD, REMOVE);
    private static final List<String> ENTRY_KEYS = List.of("item", WEIGHT);
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<Removal> REMOVALS = new ArrayList<>();
    private static final List<Addition> ADDITIONS = new ArrayList<>();

    private ContentGrassSeeds() {}

    private record Removal(ResourceLocation file, String id) {}

    private record Addition(String id, int weight) {}

    private static synchronized void reload() {
        if (!GENERATION.stale()) { return; }
        REMOVALS.clear();
        ADDITIONS.clear();
        Json.eachObject(PackManager.GRASS_SEEDS, KIND, ContentGrassSeeds::read);
        for (Removal removal : REMOVALS) {
            if (!WHEAT.equals(removal.id())) { ContentLog.LOGGER.error("Grass seeds file {} removes {}, which matched no seed entry", removal.file(), removal.id()); }
        }
        if (!ADDITIONS.isEmpty()) { Summary.info("content.grassseeds", "Loaded " + ADDITIONS.size() + " grass seed(s)"); }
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

    private static synchronized boolean idle() {
        reload();
        return REMOVALS.isEmpty() && ADDITIONS.isEmpty();
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        ResourceLocation name = event.getName();
        if (!TABLES.contains(name) || idle()) { return; }
        LootTable table = event.getTable();
        RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, event.getRegistries());
        RegistryOps<JsonElement> encodeOps = RegistryOps.create(JsonOps.INSTANCE, LootOps.direct(event.getRegistries()));
        boolean swapped = false;
        for (int index = 0; index < table.pools.size(); index++) {
            try {
                JsonElement json = LootPool.CODEC.encodeStart(encodeOps, table.pools.get(index)).getOrThrow(JsonParseException::new);
                if (!swap(json.getAsJsonObject().getAsJsonArray(ENTRIES))) { continue; }
                table.pools.set(index, LootPool.CODEC.parse(ops, json).getOrThrow(JsonParseException::new));
                swapped = true;
            }
            catch (RuntimeException ex) {
                ContentLog.LOGGER.error("Could not change the seeds in pool {} of loot table {}", index, name, ex);
            }
        }
        if (!swapped) { ContentLog.LOGGER.warn("Grass seeds files change nothing in loot table {}, since it holds no wheat seeds entry", name); }
    }

    private static boolean swap(JsonArray entries) {
        boolean found = false;
        for (int i = entries.size() - 1; i >= 0; i--) {
            if (!entries.get(i).isJsonObject()) { continue; }
            JsonObject entry = entries.get(i).getAsJsonObject();
            if (ITEM_TYPE.equals(IdNames.namespaced(Json.text(entry, TYPE))) && WHEAT.equals(IdNames.namespaced(Json.text(entry, NAME)))) {
                found = true;
                JsonObject weighted = weighted(entry);
                if (weighted == null) { entries.remove(i); }
                else { entries.set(i, weighted); }
                continue;
            }
            JsonElement children = entry.get(CHILDREN);
            if (children != null && children.isJsonArray()) { found |= swap(children.getAsJsonArray()); }
        }
        return found;
    }

    private static JsonObject weighted(JsonObject wheat) {
        JsonArray picks = new JsonArray();
        if (REMOVALS.stream().noneMatch(removal -> WHEAT.equals(removal.id()))) { picks.add(pick(WHEAT, WHEAT_WEIGHT)); }
        for (Addition addition : ADDITIONS) { picks.add(pick(addition.id(), addition.weight())); }
        if (picks.isEmpty()) { return null; }
        JsonObject pool = new JsonObject();
        pool.addProperty("rolls", 1);
        pool.add(ENTRIES, picks);
        JsonArray pools = new JsonArray();
        pools.add(pool);
        JsonObject inline = new JsonObject();
        inline.add("pools", pools);
        JsonObject made = new JsonObject();
        made.addProperty(TYPE, "minecraft:loot_table");
        made.add("value", inline);
        for (String member : List.of("conditions", "functions")) {
            if (wheat.has(member)) { made.add(member, wheat.get(member).deepCopy()); }
        }
        return made;
    }

    private static JsonObject pick(String id, int weight) {
        JsonObject pick = new JsonObject();
        pick.addProperty(TYPE, ITEM_TYPE);
        pick.addProperty(NAME, id);
        pick.addProperty(WEIGHT, weight);
        return pick;
    }
}
