package mctmods.resourcedatapackloader.common.blocks;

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
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

public final class ContentCompostables {
    private static final String KIND = "compostables file";
    private static final String ADD = "add";
    private static final String REMOVE = "remove";
    private static final String CHANCE = "chance";
    private static final String TAG_PREFIX = "#";
    private static final List<String> KEYS = List.of("requires", ADD, REMOVE);
    private static final List<String> ENTRY_KEYS = List.of("item", CHANCE);
    private static final PackGeneration GENERATION = new PackGeneration();
    private static Object2FloatMap<ItemLike> vanilla;

    private ContentCompostables() {}

    public static void generate() {
        if (!GENERATION.stale()) { return; }
        Map<String, Float> values = new LinkedHashMap<>();
        Set<String> removals = new LinkedHashSet<>();
        Json.eachObject(PackManager.COMPOSTABLES, KIND, (key, json) -> read(key, json, values, removals));
        if (vanilla == null) { vanilla = new Object2FloatOpenHashMap<>(ComposterBlock.COMPOSTABLES); }
        ComposterBlock.COMPOSTABLES.clear();
        ComposterBlock.COMPOSTABLES.putAll(vanilla);
        if (values.isEmpty() && removals.isEmpty()) { return; }
        for (Map.Entry<String, Float> value : values.entrySet()) {
            for (Item item : items(value.getKey())) { ComposterBlock.COMPOSTABLES.put(item, value.getValue().floatValue()); }
        }
        for (String removal : removals) {
            for (Item item : items(removal)) { ComposterBlock.COMPOSTABLES.removeFloat(item); }
        }
        Summary.info("content.compostables", "Loaded " + values.size() + " compostable(s) and " + removals.size() + " compostable removal(s)");
    }

    private static List<Item> items(String selector) {
        if (!selector.startsWith(TAG_PREFIX)) {
            Item item = ContentStacks.item(ContentParser.location(selector));
            return item == null ? List.of() : List.of(item);
        }
        ResourceLocation tag = ContentParser.location(selector.substring(TAG_PREFIX.length()));
        ITagManager<Item> manager = ForgeRegistries.ITEMS.tags();
        return tag == null || manager == null ? List.of() : manager.getTag(TagKey.create(Registries.ITEM, tag)).stream().toList();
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
