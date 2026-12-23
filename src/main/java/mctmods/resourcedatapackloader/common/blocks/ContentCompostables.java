package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;

public final class ContentCompostables {
    private static final String KIND = "compostables file";
    private static final String ADD = "add";
    private static final String REMOVE = "remove";
    private static final String CHANCE = "chance";
    private static final String NAMESPACE = "neoforge";
    private static final String PATH = "data_maps/item/compostables.json";
    private static final String TAG_PREFIX = "#";
    private static final List<String> KEYS = List.of("requires", ADD, REMOVE);
    private static final List<String> ENTRY_KEYS = List.of("item", CHANCE);
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentCompostables() {}

    public static void generate() {
        if (!GENERATION.stale()) { return; }
        Map<String, Float> values = new LinkedHashMap<>();
        Set<String> removals = new LinkedHashSet<>();
        Json.eachObject(PackManager.COMPOSTABLES, KIND, (key, json) -> read(key, json, values, removals));
        GeneratedResources.remove(PackType.SERVER_DATA, PATH);
        if (values.isEmpty() && removals.isEmpty()) { return; }
        JsonObject added = new JsonObject();
        for (Map.Entry<String, Float> value : values.entrySet()) { added.addProperty(value.getKey(), value.getValue()); }
        JsonArray removed = new JsonArray();
        for (String removal : removals) { removed.add(removal); }
        JsonObject map = new JsonObject();
        map.add("values", added);
        map.add(REMOVE, removed);
        GeneratedResources.put(PackType.SERVER_DATA, NAMESPACE, PATH, map.toString());
        Summary.info("content.compostables", "Loaded " + values.size() + " compostable(s) and " + removals.size() + " compostable removal(s)");
    }

    private static void read(ResourceLocation key, JsonObject json, Map<String, Float> values, Set<String> removals) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (String id : Json.names(json, REMOVE)) {
            String selector = selector(key, id);
            if (selector != null) { removals.add(selector); }
        }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, ADD, new JsonArray()), "An add entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, ADD, ENTRY_KEYS);
            String selector = selector(key, Json.text(entry, "item", ""));
            if (selector == null) { continue; }
            float chance = Json.bounded(entry, CHANCE, 0.0F, 1.0F, "Compostables file " + key);
            if (Float.isNaN(chance)) {
                ContentLog.LOGGER.error("Compostables file {} gives {} no chance from 0 to 1, skipping the entry", key, selector);
                continue;
            }
            LastWins.put(values, "Compostable", selector, chance);
        }
    }

    @Nullable private static String selector(ResourceLocation key, String written) {
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Compostables file {} has an entry without an item, skipping it", key);
            return null;
        }
        if (written.startsWith(TAG_PREFIX)) {
            ResourceLocation tag = ContentParser.location(written.substring(TAG_PREFIX.length()));
            if (tag == null) { ContentLog.LOGGER.error("Compostables file {} names the tag '{}', which is not a valid id, skipping it", key, written); }
            return tag == null ? null : TAG_PREFIX + tag;
        }
        Item item = ContentStacks.find(key, written);
        return item == null ? null : ContentStacks.id(item);
    }
}
