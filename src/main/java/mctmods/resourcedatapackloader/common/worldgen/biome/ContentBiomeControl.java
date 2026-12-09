package mctmods.resourcedatapackloader.common.worldgen.biome;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.dimension.ContentWorldTemplates;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldTemplateDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.WorldgenFiles;
import mctmods.resourcedatapackloader.common.util.dimension.DimensionValues;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeFilter;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.util.worldgen.TemplateMemo;
import mctmods.resourcedatapackloader.common.worldgen.placement.SeaLevelFilter;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.GameData;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ContentBiomeControl {
    public static final String VOID = "minecraft:the_void";
    private static final String END = "minecraft:the_end";
    private static final Map<Holder<Biome>, Holder<Biome>> END_BIOMES = new ConcurrentHashMap<>();
    private static final Identifier VOID_ID = Identifier.parse(VOID);
    private static final Map<Identifier, Set<String>> TAG_MEMBERS = new ConcurrentHashMap<>();
    private static final Map<String, Integer> BLOCKED = new LinkedHashMap<>();
    private static final Set<String> WARNED = ConcurrentHashMap.newKeySet();
    private static final String REMOVE_FEATURES = "remove_features";
    private static final String LAKES = "lakes";
    private static final int LEGACY_TOP = 255;
    private static final int LAKE_SHIFT = -8;
    private static final int LAVA_INNER = 8;
    private static final TemplateMemo<Filters> FILTERS = new TemplateMemo<>();

    private record Filters(List<BiomeFilter> whitelist, List<BiomeFilter> names) {}

    private ContentBiomeControl() {}

    public static boolean enabled() {
        if (ContentControl.off(ContentControl.BIOMES)) { return false; }
        return blockBiomes() || !filters().names().isEmpty();
    }

    private static boolean blockBiomes() { return ContentControl.flag(ContentControl.BIOMES, "blockBiomes", Config.worldgen.blockBiomes()); }

    private static Filters filters() { return FILTERS.get(ContentBiomeControl::readFilters); }

    private static Filters readFilters() {
        String owner = ContentControl.sourceName();
        List<BiomeFilter> whitelist = BiomeFilter.read(owner, "biomeWhitelist", ContentControl.biomeList(ContentControl.BIOMES, "biomeWhitelist", Config.worldgen.biomeWhitelist()), true);
        List<BiomeFilter> names = BiomeFilter.read(owner, "biomeNames", ContentControl.biomeList(ContentControl.BIOMES, "biomeNames", Config.worldgen.biomeNames()), false);
        return new Filters(whitelist, names);
    }

    public static boolean blocksIn(String dimension) { return enabled() && appliesTo(dimension); }

    private static boolean appliesTo(String dimension) {
        List<String> listed = ContentControl.list(ContentControl.BIOMES, "blockBiomeDimensions", Config.worldgen.blockBiomeDimensions());
        return DimensionValues.listed(dimension, listed, ContentControl.flag(ContentControl.BIOMES, "blockBiomeDimensionsAreBlacklist", Config.worldgen.blockBiomeDimensionsAreBlacklist()));
    }

    public static boolean everythingBlocked() {
        if (!enabled()) { return false; }
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template == null || !template.voidOnly()) { return false; }
        for (Identifier biome : ContentBiomes.known()) {
            if (!biome.equals(VOID_ID) && allowed(biome)) { return false; }
        }
        return true;
    }

    public static void reset() {
        BLOCKED.clear();
        TAG_MEMBERS.clear();
        END_BIOMES.clear();
    }

    public static Holder<Biome> inEnd(Holder<Biome> biome) {
        if (!blocksIn(END)) { return biome; }
        return END_BIOMES.computeIfAbsent(biome, ContentBiomeControl::endReplacement);
    }

    private static Holder<Biome> endReplacement(Holder<Biome> biome) {
        Identifier id = biome.unwrapKey().map(ResourceKey::identifier).orElse(null);
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (id == null || server == null || allowed(id)) { return biome; }
        Identifier replaced = Identifier.tryParse(replacement(id, END));
        Holder<Biome> found = replaced == null ? null : server.registryAccess().lookupOrThrow(Registries.BIOME).get(ResourceKey.create(Registries.BIOME, replaced)).orElse(null);
        if (found == null) { return biome; }
        ContentLog.LOGGER.debug("Biome {} is blocked out of the end, which takes {} in its place", id, replaced);
        return found;
    }

    public static String place(Identifier biome, String dimension) {
        if (allowed(biome)) { return biome.toString(); }
        String replacement = replacement(biome, dimension);
        BLOCKED.merge(biome.toString(), 1, Integer::sum);
        return replacement;
    }

    public static void report(String dimension) {
        if (BLOCKED.isEmpty()) { return; }
        int points = 0;
        for (int count : BLOCKED.values()) { points += count; }
        WorldTemplateDef template = ContentWorldTemplates.active();
        Summary.info("biomes.blocked." + dimension, "Blocked " + BLOCKED.size() + " biome(s) out of " + dimension + ", " + points + " climate point(s), replaced " + (template == null || template.voidOnly() ? "with " + VOID : "by world template " + template.key() + "'s roles and fallback"));
        if (ContentControl.flag(ContentControl.BIOMES, "logBlockedBiomes", Config.worldgen.logBlockedBiomes())) {
            Map<String, Integer> byMod = new LinkedHashMap<>();
            for (String biome : BLOCKED.keySet()) { byMod.merge(biome.substring(0, Math.max(0, biome.indexOf(':'))), 1, Integer::sum); }
            for (Map.Entry<String, Integer> mod : byMod.entrySet()) { ContentLog.LOGGER.debug("  blocked {} biome(s) from {}", mod.getValue(), mod.getKey()); }
        }
        BLOCKED.clear();
    }

    private static boolean allowed(Identifier biome) {
        Filters filters = filters();
        boolean blacklist = ContentControl.flag(ContentControl.BIOMES, "biomeNamesAreBlacklist", Config.worldgen.biomeNamesAreBlacklist());
        if (!filters.names().isEmpty() && BiomeFilter.any(filters.names(), biome) == blacklist) { return false; }
        if (!blockBiomes()) { return true; }
        return BiomeFilter.any(filters.whitelist(), biome);
    }

    public static void generate() {
        for (Map.Entry<String, JsonObject> entry : ContentControl.biomeEntries().entrySet()) {
            List<Identifier> biomes = new ArrayList<>();
            for (String id : BiomeNames.ids(List.of(entry.getKey()))) {
                Identifier parsed = Identifier.tryParse(id);
                if (parsed != null && ContentBiomeEdits.existing(parsed)) { biomes.add(parsed); }
                else { ContentLog.LOGGER.errorOnce(WARNED, entry.getKey() + "/biome/" + id, "Biome entry {} names {}, which is not a registered biome, so it is skipped", entry.getKey(), id); }
            }
            if (biomes.isEmpty()) { continue; }
            JsonObject keys = entry.getValue();
            JsonArray features = keys.has(REMOVE_FEATURES) ? removals(entry.getKey(), keys.get(REMOVE_FEATURES)) : new JsonArray();
            JsonObject lake = keys.has(LAKES) ? lake(entry.getKey(), keys.get(LAKES)) : null;
            for (Identifier biome : biomes) {
                if (!features.isEmpty()) { ContentBiomeEdits.put(REMOVE_FEATURES, biome, Json.obj("type", "neoforge:remove_features", "biomes", Json.arr(biome.toString()), "features", features.deepCopy())); }
                if (lake != null) { ContentBiomeEdits.put(LAKES, biome, Json.obj("type", ContentFormats.ADD_FEATURES, "biomes", Json.arr(biome.toString()), "features", lake.get("feature"), "step", lake.get("step"))); }
            }
        }
    }

    private static JsonArray removals(String entry, JsonElement listed) {
        JsonArray known = new JsonArray();
        if (!listed.isJsonArray()) {
            ContentLog.LOGGER.errorOnce(WARNED, entry + "/" + REMOVE_FEATURES, "Biome entry {} sets {} to something that is not a list of feature ids, so it is ignored", entry, REMOVE_FEATURES);
            return known;
        }
        for (JsonElement element : listed.getAsJsonArray()) {
            String id = element.isJsonPrimitive() ? IdNames.namespaced(element.getAsString().trim()).toLowerCase(Locale.ROOT) : "";
            if (knownFeature(id)) { known.add(id); }
            else { ContentLog.LOGGER.errorOnce(WARNED, entry + "/" + id, "Biome entry {} lists feature '{}' in {}, which is not a known feature id, so it is ignored", entry, id, REMOVE_FEATURES); }
        }
        return known;
    }

    private static boolean knownFeature(String id) {
        Identifier parsed = Identifier.tryParse(id);
        if (parsed == null) { return false; }
        Identifier file = WorldgenFiles.id(WorldgenFiles.PLACED_FEATURE, parsed);
        return GameData.has(file) || PackManager.get().provides(PackType.SERVER_DATA, file.getNamespace(), file.getPath()) || GeneratedResources.has(PackType.SERVER_DATA, file.getNamespace(), file.getPath());
    }

    @Nullable private static JsonObject lake(String entry, JsonElement held) {
        JsonObject lake = held.isJsonObject() ? held.getAsJsonObject() : null;
        Identifier id = lake != null && lake.has("block") && lake.get("block").isJsonPrimitive() ? Identifier.tryParse(IdNames.namespaced(lake.get("block").getAsString().trim()).toLowerCase(Locale.ROOT)) : null;
        Block block = Registered.find(BuiltInRegistries.BLOCK, id);
        if (block == null || block == Blocks.AIR) {
            ContentLog.LOGGER.errorOnce(WARNED, entry + "/" + LAKES, "Biome entry {} sets {} without a block that exists (use {\"block\": \"minecraft:water\", \"chance\": 4}), so no lake is added", entry, LAKES);
            return null;
        }
        int chance = 4;
        JsonElement asked = lake.get("chance");
        if (asked != null) {
            if (asked.isJsonPrimitive() && asked.getAsJsonPrimitive().isNumber() && asked.getAsInt() >= 1) { chance = asked.getAsInt(); }
            else { ContentLog.LOGGER.errorOnce(WARNED, entry + "/" + LAKES + "/chance", "Biome entry {} sets the {} chance to something that is not a whole number of 1 or more, using 4", entry, LAKES); }
        }
        boolean lava = block == Blocks.LAVA;
        String name = "lake_" + id.getNamespace() + "_" + id.getPath().replace('/', '_');
        String placedName = name + "_" + chance;
        JsonObject configured = Json.obj("type", "minecraft:lake", "config", Json.obj("fluid", Json.obj("type", "minecraft:simple_state_provider", "state", Json.obj("Name", id.toString())), "barrier", Json.obj("type", "minecraft:simple_state_provider", "state", Json.obj("Name", lava ? "minecraft:stone" : "minecraft:air")), "can_place_feature", Json.obj("type", "minecraft:true"), "can_replace_with_air_or_fluid", cannotReplace("minecraft:features_cannot_replace"), "can_replace_with_barrier", cannotReplace("minecraft:lava_pool_stone_cannot_replace")));
        JsonObject height = Json.obj("type", lava ? "minecraft:biased_to_bottom" : "minecraft:uniform", "min_inclusive", Json.obj("absolute", 0), "max_inclusive", Json.obj("absolute", LEGACY_TOP));
        if (lava) { height.addProperty("inner", LAVA_INNER); }
        JsonArray placement = Json.arr(Json.obj("type", "minecraft:rarity_filter", "chance", chance), Json.obj("type", "minecraft:in_square"), Json.obj("type", "minecraft:random_offset", "xz_spread", LAKE_SHIFT, "y_spread", 0), Json.obj("type", "minecraft:height_range", "height", height));
        if (lava) { placement.add(Json.obj("type", ResourceDataPackLoader.id(SeaLevelFilter.ID).toString())); }
        placement.add(Json.obj("type", "minecraft:biome"));
        JsonObject placed = Json.obj("feature", ResourceDataPackLoader.MOD_ID + ":" + name, "placement", placement);
        String configuredFile = WorldgenFiles.file(ContentFormats.CONFIGURED_FEATURES, name);
        GeneratedResources.put(PackType.SERVER_DATA, ResourceDataPackLoader.MOD_ID, configuredFile, LineCompat.worldgenOut(configuredFile, configured).toString());
        String placedFile = WorldgenFiles.file(ContentFormats.PLACED_FEATURES, placedName);
        GeneratedResources.put(PackType.SERVER_DATA, ResourceDataPackLoader.MOD_ID, placedFile, LineCompat.worldgenOut(placedFile, placed).toString());
        return Json.obj("feature", ResourceDataPackLoader.MOD_ID + ":" + placedName, "step", (lava ? GenerationStep.Decoration.UNDERGROUND_DECORATION : GenerationStep.Decoration.LAKES).getName());
    }

    private static JsonObject cannotReplace(String tag) { return Json.obj("type", "minecraft:not", "predicate", Json.obj("type", "minecraft:matching_block_tag", "tag", tag)); }

    private static String replacement(Identifier blocked, String dimension) {
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template == null || untemplated(template, dimension)) { return VOID; }
        for (String role : ContentWorldTemplates.ROLE_ORDER) {
            String named = template.roles().get(role);
            if (named == null || named.isEmpty()) { continue; }
            String tag = ContentFormats.biomeTag(role);
            Identifier members = tag == null ? null : Identifier.tryParse(tag);
            if (members == null || !members(members).contains(blocked.toString())) { continue; }
            String found = biome(template, named);
            if (found != null) { return found; }
        }
        String fallback = biome(template, template.fallback());
        return fallback == null ? VOID : fallback;
    }

    private static boolean untemplated(WorldTemplateDef template, String dimension) { return !DimensionValues.listed(dimension, template.dimensions(), false); }

    @Nullable private static String biome(WorldTemplateDef template, String name) {
        if (name.isEmpty() || WorldTemplateDef.VOID.equalsIgnoreCase(name)) { return null; }
        Identifier id = Identifier.tryParse(name);
        if (id != null && ContentBiomes.shipped(id)) { return id.toString(); }
        ContentLog.LOGGER.errorOnce(WARNED, "template-biome " + template.key() + " " + name, "World template {} names biome {}, which is not registered, so that role falls through", template.key(), name);
        return null;
    }

    private static Set<String> members(Identifier tag) { return TAG_MEMBERS.computeIfAbsent(tag, BiomeNames::tagMembers); }
}
