package mctmods.resourcedatapackloader.common.weights;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedSet;
import mctmods.resourcedatapackloader.common.blocks.compress.ContentCompressables;
import mctmods.resourcedatapackloader.common.pack.definitions.weights.WeightDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserWeights;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ContentWeights {
    private static final List<String> ITEM_KEYS = List.of("weight", "names", "tags", "namespaces");
    private static final int OWN = 1;
    private static final int NAME = 2;
    private static final int TAG = 3;
    private static final int PREFIX = 4;
    private static final Map<ResourceLocation, Integer> DEFINED = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Integer> OVERRIDDEN = new LinkedHashMap<>();
    private static volatile State state = new State(new WeightDef.Builder().build(), new IdentityHashMap<>(), 0);
    private static final AtomicInteger GENERATION = new AtomicInteger();

    private ContentWeights() {}

    public static int generation() { return GENERATION.get(); }

    public static void define(ResourceLocation name, int thousandths) { DEFINED.put(name, thousandths); }

    public static void override(ResourceLocation name, int thousandths) { OVERRIDDEN.put(name, thousandths); }

    public static void clearOverrides() { OVERRIDDEN.clear(); }

    public static void load() {
        GENERATION.incrementAndGet();
        if (!Config.content.weights()) {
            state = new State(new WeightDef.Builder().build(), new IdentityHashMap<>(), 0);
            WeightStacks.apply();
            return;
        }
        WeightDef.Builder settings = new WeightDef.Builder();
        List<Source> sources = new ArrayList<>();
        Json.eachObject(PackManager.WEIGHTS, "weight file", (key, json) -> read(settings, sources, key, json));
        own(sources, DEFINED);
        own(sources, OVERRIDDEN);
        int entries = sources.size();
        Map<Item, Candidate> best = new IdentityHashMap<>();
        for (int order = 0; order < sources.size(); order++) {
            Source source = sources.get(order);
            Candidate candidate = new Candidate(source.level(), order, source.weight());
            for (Item item : items(source.selection())) {
                if (candidate.beats(best.get(item))) { best.put(item, candidate); }
            }
        }
        Map<Item, Integer> table = new IdentityHashMap<>();
        for (Map.Entry<Item, Candidate> held : best.entrySet()) { table.put(held.getKey(), held.getValue().weight()); }
        WeightDef built = settings.build();
        for (CompressedSet set : ContentCompressables.sets()) {
            if (set.def.scaledWeight()) { scale(table, set, built.defaultWeight); }
        }
        state = new State(built, table, entries);
        WeightStacks.apply();
        if (entries > 0) { Summary.info("weights", "Loaded " + entries + " weight entries"); }
    }

    private static void scale(Map<Item, Integer> table, CompressedSet set, int fallback) {
        ItemStack source = set.source();
        if (source.isEmpty()) { return; }
        Integer held = table.get(source.getItem());
        int base = held == null ? fallback : held;
        if (base == 0) { return; }
        for (int layer = set.low(); layer <= set.layers; layer++) {
            ItemStack made = set.stack(layer);
            if (!made.isEmpty()) { table.put(made.getItem(), times(base, set.oreLevel(layer))); }
        }
    }

    private static int times(int base, int level) {
        long weight = base;
        for (int step = 0; step < level && weight < Integer.MAX_VALUE; step++) { weight *= 9; }
        return (int) Math.min(weight, Integer.MAX_VALUE);
    }

    public static void report(MinecraftServer server) {
        for (WeightDef.Bonus bonus : state.settings().bonuses) {
            if (bonus.advancement() != null && !Advancements.defined(server, bonus.advancement())) { ContentLog.LOGGER.error("A weight bonus names the advancement {}, which no pack defines, so that bonus never applies", bonus.advancement()); }
        }
    }

    public static boolean any() {
        State now = state;
        return now.entries() > 0 || now.settings().defaultWeight > 0 || now.settings().limited();
    }

    public static WeightDef settings() { return state.settings(); }

    public static int of(ItemStack stack) {
        State now = state;
        if (stack.isEmpty()) { return 0; }
        Integer weight = now.table().get(stack.getItem());
        return weight == null ? now.settings().defaultWeight : weight;
    }

    public static int heaviest(Item item) {
        State now = state;
        Integer weight = now.table().get(item);
        return weight == null ? now.settings().defaultWeight : weight;
    }

    private static Set<Item> items(ItemSelection selection) {
        Set<Item> found = new LinkedHashSet<>();
        for (ResourceLocation id : selection.items()) { BuiltInRegistries.ITEM.getOptional(id).ifPresent(found::add); }
        for (ResourceLocation tag : selection.tags()) {
            Optional<HolderSet.Named<Item>> held = BuiltInRegistries.ITEM.getTag(TagKey.create(Registries.ITEM, tag));
            if (held.isEmpty()) {
                ContentLog.LOGGER.error("Weight tag {} is no item tag, so it weighs nothing", tag);
                continue;
            }
            for (Holder<Item> holder : held.get()) { found.add(holder.value()); }
        }
        return found;
    }

    private static void own(List<Source> sources, Map<ResourceLocation, Integer> held) {
        for (Map.Entry<ResourceLocation, Integer> entry : held.entrySet()) {
            Item item = BuiltInRegistries.ITEM.getOptional(entry.getKey()).orElse(Items.AIR);
            if (item == Items.AIR) {
                ContentLog.LOGGER.error("A weight is set on {}, which is no registered item or block, so it weighs nothing", entry.getKey());
                continue;
            }
            ItemSelection selection = new ItemSelection("Weight", "weighs");
            selection.read(only("names", Collections.singletonList(entry.getKey().toString())), entry.getKey());
            sources.add(new Source(OWN, selection, entry.getValue()));
        }
    }

    private static void read(WeightDef.Builder settings, List<Source> sources, ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(json, key)) { return; }
        boolean defines = ContentParserWeights.apply(settings, key, json);
        if (json.has("tooltip")) { VanillaClients.clientDrawn("Weight file " + key, "tooltip"); }
        if (ContentParserWeights.clientHud(json)) { VanillaClients.clientDrawn("Weight file " + key, "hud"); }
        int before = sources.size();
        if (json.has("items")) {
            for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "items", new JsonArray()), "An items entry in weight file {} is not an object, skipping it", key)) { entry(sources, key, element); }
        }
        if (!defines && sources.size() == before && !json.has("bonuses") && !json.has("tiers")) { ContentLog.LOGGER.error("Weight file {} sets no weight, default or limit, so it does nothing", key); }
    }

    private static void entry(List<Source> sources, ResourceLocation key, JsonObject entry) {
        Json.unknownKeys(entry, "items", ITEM_KEYS);
        if (!entry.has("weight")) {
            ContentLog.LOGGER.error("An items entry in weight file {} has no weight, skipping it", key);
            return;
        }
        int weight = ContentParserWeights.weight(entry, key);
        if (weight == ContentParserWeights.UNSET) { return; }
        if (entry.has("oreDict")) { ContentLog.LOGGER.warn("An items entry in weight file {} uses 'oreDict', which this line does not read. Name tags under 'tags' instead", key); }
        List<String> plain = new ArrayList<>();
        List<String> prefixes = new ArrayList<>();
        for (String name : Json.strings(entry, "names")) {
            if (ItemSelection.isPrefixName(name)) { prefixes.add(name); }
            else { plain.add(name); }
        }
        int before = sources.size();
        add(sources, key, NAME, "names", plain, weight);
        add(sources, key, TAG, "tags", Json.strings(entry, "tags"), weight);
        add(sources, key, PREFIX, "names", prefixes, weight);
        add(sources, key, PREFIX, "namespaces", Json.strings(entry, "namespaces"), weight);
        if (sources.size() == before) { ContentLog.LOGGER.error("An items entry in weight file {} selects no items, skipping it", key); }
    }

    private static void add(List<Source> sources, ResourceLocation key, int level, String member, List<String> values, int weight) {
        if (values.isEmpty()) { return; }
        ItemSelection selection = new ItemSelection("Weight", "weighs");
        selection.read(only(member, values), key);
        selection.unknown();
        sources.add(new Source(level, selection, weight));
    }

    private static JsonObject only(String member, List<String> values) {
        JsonArray array = new JsonArray();
        for (String value : values) { array.add(value); }
        JsonObject json = new JsonObject();
        json.add(member, array);
        return json;
    }

    private record State(WeightDef settings, Map<Item, Integer> table, int entries) {}

    private record Source(int level, ItemSelection selection, int weight) {}

    private record Candidate(int level, int order, int weight) {
        boolean beats(@Nullable Candidate other) { return other == null || level < other.level || level == other.level && order > other.order; }
    }
}
