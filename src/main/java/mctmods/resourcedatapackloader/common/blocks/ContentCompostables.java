package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompostables;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.TagKey;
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
    private static final Map<String, Float> VALUES = new LinkedHashMap<>();
    private static final Set<String> REMOVALS = new LinkedHashSet<>();

    private ContentCompostables() {}

    public static void generate() {
        if (!GENERATION.stale()) { return; }
        VALUES.clear();
        REMOVALS.clear();
        Json.eachObject(PackManager.COMPOSTABLES, KIND, ContentCompostables::read);
        GeneratedResources.remove(PackType.SERVER_DATA, PATH);
        LineCompostables.publish(VALUES.values().stream().filter(chance -> chance > 0.0F && chance < 1.0F).map(ContentCompostables::percent).collect(Collectors.toSet()));
        if (none()) { return; }
        JsonObject added = new JsonObject();
        for (Map.Entry<String, Float> value : VALUES.entrySet()) { added.addProperty(value.getKey(), value.getValue()); }
        JsonArray removed = new JsonArray();
        for (String removal : REMOVALS) { removed.add(removal); }
        JsonObject map = new JsonObject();
        map.add("values", added);
        map.add(REMOVE, removed);
        LineCompostables.dataMap(NAMESPACE, PATH, map.toString());
        Summary.info("content.compostables", "Loaded " + VALUES.size() + " compostable(s) and " + REMOVALS.size() + " compostable removal(s)");
    }

    public static boolean none() {
        generate();
        return VALUES.isEmpty() && REMOVALS.isEmpty();
    }

    public static int percent(float chance) { return Math.clamp(Math.round(chance * 100.0F), 1, 99); }

    @Nullable public static Float chance(Item item, Predicate<TagKey<Item>> tagged) {
        if (REMOVALS.stream().anyMatch(selector -> matches(selector, item, tagged))) { return 0.0F; }
        Float named = VALUES.get(ContentStacks.id(item));
        if (named != null) { return named; }
        Float found = null;
        for (Map.Entry<String, Float> value : VALUES.entrySet()) {
            if (value.getKey().startsWith(TAG_PREFIX) && matches(value.getKey(), item, tagged)) { found = value.getValue(); }
        }
        return found;
    }

    private static boolean matches(String selector, Item item, Predicate<TagKey<Item>> tagged) {
        if (!selector.startsWith(TAG_PREFIX)) { return selector.equals(ContentStacks.id(item)); }
        return tagged.test(TagKey.create(Registries.ITEM, Identifier.parse(selector.substring(TAG_PREFIX.length()))));
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        for (String id : Json.names(json, REMOVE)) {
            String selector = selector(key, id);
            if (selector != null) { REMOVALS.add(selector); }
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
            LastWins.put(VALUES, "Compostable", selector, chance);
        }
    }

    @Nullable private static String selector(Identifier key, String written) {
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Compostables file {} has an entry without an item, skipping it", key);
            return null;
        }
        if (written.startsWith(TAG_PREFIX)) {
            Identifier tag = ContentParser.location(written.substring(TAG_PREFIX.length()));
            if (tag == null) { ContentLog.LOGGER.error("Compostables file {} names the tag '{}', which is not a valid id, skipping it", key, written); }
            return tag == null ? null : TAG_PREFIX + tag;
        }
        Item item = ContentStacks.find(key, written);
        return item == null ? null : ContentStacks.id(item);
    }
}
