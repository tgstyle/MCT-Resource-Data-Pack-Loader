package mctmods.resourcedatapackloader.common.worldgen.biome;

import mctmods.resourcedatapackloader.common.dimension.ContentWorldTemplates;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldTemplateDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeFilter;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.util.worldgen.TemplateMemo;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentGeneratorControl;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.Blocked;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.text.Listing;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentBiomeControl {
    private static final TemplateMemo<Boolean> DIMENSION_BLACKLIST = new TemplateMemo<>();
    private static final Blocked BLOCKED = new Blocked();
    private static final Set<Biome> SUBSTITUTED = new HashSet<>();
    private static final Map<BiomeProvider, Integer> DIMENSIONS = Collections.synchronizedMap(new IdentityHashMap<>());
    private static final Set<Integer> WARNED = Collections.synchronizedSet(new HashSet<>());
    private static final String REMOVE_FEATURES = "remove_features";
    private static final String LAKES = "lakes";
    private static final Map<String, DecorateBiomeEvent.Decorate.EventType> DECORATE_IDS = decorateIds();
    private static final Map<String, PopulateChunkEvent.Populate.EventType> POPULATE_IDS = populateIds();
    private static final String KNOWN_FEATURES = knownFeatures();
    private static final Features NO_FEATURES = new Features();
    private static final Map<Biome, Features> FEATURES = new ConcurrentHashMap<>();
    private static final Set<String> FEATURE_WARNED = Collections.synchronizedSet(new HashSet<>());
    @Nullable private static volatile Object featuresMark;
    @Nullable private static Biome replacement;
    private static boolean everythingBlocked;
    @Nullable private static Set<Integer> dimensions;

    private ContentBiomeControl() {}

    private static final class Features {
        final Set<DecorateBiomeEvent.Decorate.EventType> decorate = EnumSet.noneOf(DecorateBiomeEvent.Decorate.EventType.class);
        final Set<PopulateChunkEvent.Populate.EventType> populate = EnumSet.noneOf(PopulateChunkEvent.Populate.EventType.class);
        @Nullable Block lake;
        int chance;
    }

    private static Map<String, DecorateBiomeEvent.Decorate.EventType> decorateIds() {
        Map<String, DecorateBiomeEvent.Decorate.EventType> ids = new TreeMap<>();
        ids.put("minecraft:tree", DecorateBiomeEvent.Decorate.EventType.TREE);
        ids.put("minecraft:flower", DecorateBiomeEvent.Decorate.EventType.FLOWERS);
        ids.put("minecraft:grass", DecorateBiomeEvent.Decorate.EventType.GRASS);
        ids.put("minecraft:dead_bush", DecorateBiomeEvent.Decorate.EventType.DEAD_BUSH);
        ids.put("minecraft:mushroom", DecorateBiomeEvent.Decorate.EventType.SHROOM);
        ids.put("minecraft:big_mushroom", DecorateBiomeEvent.Decorate.EventType.BIG_SHROOM);
        ids.put("minecraft:reed", DecorateBiomeEvent.Decorate.EventType.REED);
        ids.put("minecraft:cactus", DecorateBiomeEvent.Decorate.EventType.CACTUS);
        ids.put("minecraft:sand", DecorateBiomeEvent.Decorate.EventType.SAND);
        ids.put("minecraft:gravel", DecorateBiomeEvent.Decorate.EventType.SAND_PASS2);
        ids.put("minecraft:clay", DecorateBiomeEvent.Decorate.EventType.CLAY);
        ids.put("minecraft:lily_pad", DecorateBiomeEvent.Decorate.EventType.LILYPAD);
        ids.put("minecraft:pumpkin", DecorateBiomeEvent.Decorate.EventType.PUMPKIN);
        ids.put("minecraft:desert_well", DecorateBiomeEvent.Decorate.EventType.DESERT_WELL);
        ids.put("minecraft:ice_spike", DecorateBiomeEvent.Decorate.EventType.ICE);
        ids.put("minecraft:fossil", DecorateBiomeEvent.Decorate.EventType.FOSSIL);
        ids.put("minecraft:forest_rock", DecorateBiomeEvent.Decorate.EventType.ROCK);
        return ids;
    }

    private static Map<String, PopulateChunkEvent.Populate.EventType> populateIds() {
        Map<String, PopulateChunkEvent.Populate.EventType> ids = new TreeMap<>();
        ids.put("minecraft:lake_water", PopulateChunkEvent.Populate.EventType.LAKE);
        ids.put("minecraft:lake_lava", PopulateChunkEvent.Populate.EventType.LAVA);
        ids.put("minecraft:dungeon", PopulateChunkEvent.Populate.EventType.DUNGEON);
        ids.put("minecraft:animals", PopulateChunkEvent.Populate.EventType.ANIMALS);
        ids.put("minecraft:freeze", PopulateChunkEvent.Populate.EventType.ICE);
        ids.put("minecraft:nether_fire", PopulateChunkEvent.Populate.EventType.FIRE);
        ids.put("minecraft:nether_glowstone", PopulateChunkEvent.Populate.EventType.GLOWSTONE);
        ids.put("minecraft:nether_lava", PopulateChunkEvent.Populate.EventType.NETHER_LAVA);
        ids.put("minecraft:nether_lava_small", PopulateChunkEvent.Populate.EventType.NETHER_LAVA2);
        ids.put("minecraft:nether_magma", PopulateChunkEvent.Populate.EventType.NETHER_MAGMA);
        return ids;
    }

    private static String knownFeatures() {
        Set<String> ids = new TreeSet<>(DECORATE_IDS.keySet());
        ids.addAll(POPULATE_IDS.keySet());
        return String.join(", ", ids);
    }

    public static boolean enabled() {
        if (ContentControl.off(ContentControl.BIOMES)) { return false; }
        return blockBiomes() || ContentControl.biomeList(ContentControl.BIOMES, "biomeNames", Config.worldgen.biomeNames).length > 0;
    }

    private static boolean blockBiomes() { return ContentControl.flag(ContentControl.BIOMES, "blockBiomes", Config.worldgen.blockBiomes); }

    public static void apply() {
        if (!enabled()) { return; }
        BLOCKED.clear();
        dimensions = ContentControl.numberSet(ContentControl.BIOMES, "blockBiomeDimensions", Config.worldgen.blockBiomeDimensions);
        String source = ContentControl.sourceName();
        List<BiomeFilter> whitelist = BiomeFilter.read(source, "biomeWhitelist", ContentControl.biomeList(ContentControl.BIOMES, "biomeWhitelist", Config.worldgen.biomeWhitelist), true);
        List<BiomeFilter> names = BiomeFilter.read(source, "biomeNames", ContentControl.biomeList(ContentControl.BIOMES, "biomeNames", Config.worldgen.biomeNames), false);
        int removed = 0;
        for (BiomeManager.BiomeType type : BiomeManager.BiomeType.values()) {
            List<BiomeManager.BiomeEntry> entries = BiomeManager.getBiomes(type);
            if (entries == null || entries.isEmpty()) { continue; }
            List<BiomeManager.BiomeEntry> doomed = new ArrayList<>();
            for (BiomeManager.BiomeEntry entry : entries) {
                if (allowed(entry.biome, whitelist, names)) { continue; }
                doomed.add(entry);
            }
            if (doomed.isEmpty()) { continue; }
            if (doomed.size() == entries.size()) {
                ContentLog.LOGGER.info("Every biome in the {} group is blocked, so the group is left as it is rather than emptied. The replacement is applied to the finished biome map instead", type);
                continue;
            }
            for (BiomeManager.BiomeEntry entry : doomed) {
                BiomeManager.removeBiome(type, entry);
                BiomeManager.removeSpawnBiome(entry.biome);
                BiomeManager.removeVillageBiome(entry.biome);
                BiomeManager.removeStrongholdBiome(entry.biome);
                count(entry.biome);
                removed++;
            }
        }
        substitutions(whitelist, names);
        if (removed == 0) { return; }
        Summary.info("biomes.blocked", "Thinned " + removed + " biome entry/entries out of world generation");
        if (ContentControl.flag(ContentControl.BIOMES, "logBlockedBiomes", Config.worldgen.logBlockedBiomes)) { BLOCKED.report("biome(s)"); }
    }

    public static boolean everythingBlocked() { return everythingBlocked; }

    private static void substitutions(List<BiomeFilter> whitelist, List<BiomeFilter> names) {
        SUBSTITUTED.clear();
        replacement = null;
        everythingBlocked = false;
        Biome chosen = Biomes.VOID;
        int survivors = 0;
        for (Biome biome : ForgeRegistries.BIOMES) {
            if (biome == chosen) { continue; }
            if (allowed(biome, whitelist, names)) { survivors++; }
            else { SUBSTITUTED.add(biome); }
        }
        if (SUBSTITUTED.isEmpty()) { return; }
        ContentWorldTemplates.resolve(SUBSTITUTED);
        replacement = chosen;
        everythingBlocked = survivors == 0 && ContentWorldTemplates.isVoid();
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template == null) { ContentLog.LOGGER.info("Replacing {} blocked biome(s) with {} wherever they are generated, including oceans, mesas and hill variants that the biome lists do not reach. Set worldTemplate to fill them with real biomes instead", SUBSTITUTED.size(), chosen.getRegistryName()); }
        else { ContentLog.LOGGER.info("Replacing {} blocked biome(s) using world template {}, which maps them by role and falls back to {}", SUBSTITUTED.size(), template.getKey(), template.fallback.isEmpty() ? chosen.getRegistryName() : template.fallback); }
        if (everythingBlocked) { ContentLog.LOGGER.info("No biome survived blocking and the template is void, so the overworld is generated as a void world"); }
    }

    public static void substitute(BiomeProvider provider, @Nullable Biome[] biomes, int count) {
        Biome fallback = replacement;
        if (fallback == null || biomes == null || SUBSTITUTED.isEmpty()) { return; }
        Boolean templated = templated(provider);
        if (templated == null) { return; }
        int limit = Math.min(count, biomes.length);
        for (int i = 0; i < limit; i++) {
            if (SUBSTITUTED.contains(biomes[i])) { biomes[i] = mapped(biomes[i], fallback, templated); }
        }
    }

    public static boolean viable(BiomeProvider provider, Biome held, List<Biome> allowed) {
        Biome fallback = replacement;
        if (fallback == null || SUBSTITUTED.isEmpty() || !SUBSTITUTED.contains(held)) { return allowed.contains(held); }
        Boolean templated = templated(provider);
        return allowed.contains(templated == null ? held : mapped(held, fallback, templated));
    }

    private static Biome mapped(Biome held, Biome fallback, boolean templated) {
        Biome mapped = templated ? ContentWorldTemplates.replacement(held) : null;
        return mapped == null ? fallback : mapped;
    }

    @Nullable private static Boolean templated(BiomeProvider provider) {
        if (outsideScope(provider)) { return null; }
        Integer dimension = dimensionOf(provider);
        return dimension == null || ContentWorldTemplates.appliesTo(dimension);
    }

    private static boolean outsideScope(BiomeProvider provider) {
        Set<Integer> allowed = dimensions;
        if (allowed == null || allowed.isEmpty()) { return false; }
        Integer dimension = dimensionOf(provider);
        if (dimension == null) {
            if (WARNED.add(System.identityHashCode(provider))) { ContentLog.LOGGER.warn("A biome provider was asked for biomes before its world could be identified. Blocking is applied anyway, because skipping it would bake unblocked biomes into the chunks generated while a world is being created"); }
            return false;
        }
        return Listing.blocks(allowed.contains(dimension), DIMENSION_BLACKLIST.get(() -> ContentControl.flag(ContentControl.BIOMES, "blockBiomeDimensionsAreBlacklist", Config.worldgen.blockBiomeDimensionsAreBlacklist)));
    }

    @Nullable private static Integer dimensionOf(BiomeProvider provider) {
        Integer known = DIMENSIONS.get(provider);
        if (known != null) { return known; }
        for (WorldServer world : DimensionManager.getWorlds()) {
            if (world == null || world.getBiomeProvider() != provider) { continue; }
            Integer dimension = world.provider.getDimension();
            DIMENSIONS.put(provider, dimension);
            return dimension;
        }
        return null;
    }

    public static boolean listening() { return enabled() || anyFeatureEntry(); }

    private static boolean anyFeatureEntry() {
        for (JsonObject entry : ContentControl.biomeEntries().values()) {
            if (entry.has(REMOVE_FEATURES) || entry.has(LAKES)) { return true; }
        }
        return false;
    }

    private static Features featuresOf(Biome biome) {
        Object mark = ContentControl.biomeSettingsMark();
        if (mark != featuresMark) {
            FEATURES.clear();
            featuresMark = mark;
        }
        if (mark == null) { return NO_FEATURES; }
        return FEATURES.computeIfAbsent(biome, ContentBiomeControl::buildFeatures);
    }

    private static Features buildFeatures(Biome biome) {
        Features features = new Features();
        for (Map.Entry<String, JsonObject> entry : ContentControl.biomeEntries().entrySet()) {
            if (!BiomeNames.named(biome, Collections.singleton(entry.getKey()))) { continue; }
            JsonObject keys = entry.getValue();
            if (keys.has(REMOVE_FEATURES)) { removals(entry.getKey(), keys.get(REMOVE_FEATURES), features); }
            if (keys.has(LAKES)) { lake(entry.getKey(), keys.get(LAKES), features); }
        }
        return features;
    }

    private static void removals(String entry, JsonElement listed, Features features) {
        if (!listed.isJsonArray()) {
            ContentLog.LOGGER.errorOnce(FEATURE_WARNED, entry + "/" + REMOVE_FEATURES, "Biome entry {} sets {} to something that is not a list of feature ids, so it is ignored", entry, REMOVE_FEATURES);
            return;
        }
        for (JsonElement element : listed.getAsJsonArray()) {
            String id = element.isJsonPrimitive() ? IdNames.namespaced(element.getAsString().trim()).toLowerCase(Locale.ROOT) : "";
            DecorateBiomeEvent.Decorate.EventType decorated = DECORATE_IDS.get(id);
            PopulateChunkEvent.Populate.EventType populated = POPULATE_IDS.get(id);
            if (decorated != null) { features.decorate.add(decorated); }
            else if (populated != null) { features.populate.add(populated); }
            else { ContentLog.LOGGER.errorOnce(FEATURE_WARNED, entry + "/" + id, "Biome entry {} lists feature '{}' in {}, which is not a known feature id, so it is ignored. Known ids: {}", entry, id, REMOVE_FEATURES, KNOWN_FEATURES); }
        }
    }

    private static void lake(String entry, JsonElement held, Features features) {
        JsonObject lake = held.isJsonObject() ? held.getAsJsonObject() : null;
        ResourceLocation id = lake != null && lake.has("block") && lake.get("block").isJsonPrimitive() ? IdNames.location(IdNames.namespaced(lake.get("block").getAsString().trim())) : null;
        Block block = id == null ? null : ForgeRegistries.BLOCKS.getValue(id);
        if (block == null || block == Blocks.AIR) {
            ContentLog.LOGGER.errorOnce(FEATURE_WARNED, entry + "/" + LAKES, "Biome entry {} sets {} without a block that exists (use {\"block\": \"minecraft:water\", \"chance\": 4}), so no lake is added", entry, LAKES);
            return;
        }
        int chance = 4;
        JsonElement asked = lake.get("chance");
        if (asked != null) {
            if (asked.isJsonPrimitive() && asked.getAsJsonPrimitive().isNumber() && asked.getAsInt() >= 1) { chance = asked.getAsInt(); }
            else { ContentLog.LOGGER.errorOnce(FEATURE_WARNED, entry + "/" + LAKES + "/chance", "Biome entry {} sets the {} chance to something that is not a whole number of 1 or more, using 4", entry, LAKES); }
        }
        features.lake = block;
        features.chance = chance;
    }

    private static BlockPos populationCorner(PopulateChunkEvent event) { return new BlockPos(event.getChunkX() * 16 + 16, 0, event.getChunkZ() * 16 + 16); }

    @SubscribeEvent public static void onPopulate(PopulateChunkEvent.Populate event) {
        if (featuresOf(event.getWorld().getBiome(populationCorner(event))).populate.contains(event.getType())) { event.setResult(Event.Result.DENY); }
    }

    @SubscribeEvent public static void onPopulated(PopulateChunkEvent.Post event) {
        World world = event.getWorld();
        Features features = featuresOf(world.getBiome(populationCorner(event)));
        Block block = features.lake;
        if (block == null || event.isHasVillageGenerated()) { return; }
        Random rand = event.getRand();
        if (rand.nextInt(features.chance) != 0) { return; }
        BlockPos base = new BlockPos(event.getChunkX() * 16, 0, event.getChunkZ() * 16);
        int x = rand.nextInt(16) + 8;
        boolean lava = block.getDefaultState().getMaterial() == Material.LAVA;
        int y = lava ? rand.nextInt(rand.nextInt(248) + 8) : rand.nextInt(256);
        int z = rand.nextInt(16) + 8;
        if (lava && y >= world.getSeaLevel() && rand.nextInt(10) != 0) { return; }
        new WorldGenLakes(block).generate(world, rand, base.add(x, y, z));
    }

    @SubscribeEvent public static void onDecorate(DecorateBiomeEvent.Decorate event) {
        World world = event.getWorld();
        Biome biome = world.getBiome(event.getChunkPos().getBlock(8, 0, 8));
        if (biome instanceof ContentBiome && ((ContentBiome) biome).suppresses(event.getType())) {
            event.setResult(Event.Result.DENY);
            return;
        }
        if (featuresOf(biome).decorate.contains(event.getType())) {
            event.setResult(Event.Result.DENY);
            return;
        }
        if (SUBSTITUTED.isEmpty()) { return; }
        if (outsideScope(world.getBiomeProvider())) { return; }
        if (SUBSTITUTED.contains(biome)) { event.setResult(Event.Result.DENY); }
    }

    public static List<String> inspect(World world, BlockPos pos) {
        List<String> lines = new ArrayList<>();
        Biome biome = world.getBiome(pos);
        lines.add("Biome here: " + biome.getRegistryName() + " (id " + Biome.getIdForBiome(biome) + ", " + shownName(biome) + ")");
        lines.add("  its decorator: treesPerChunk=" + biome.decorator.treesPerChunk + " extraTreeChance=" + biome.decorator.extraTreeChance);
        lines.add("  blocked biome that should have been substituted: " + SUBSTITUTED.contains(biome));
        Integer dimension = DIMENSIONS.get(world.getBiomeProvider());
        lines.add("  provider dimension known: " + (dimension == null ? "NO, MixinWorldProvider has not fired for this world" : String.valueOf(dimension)));
        lines.add("  blockBiomes=" + blockBiomes() + " blocked=" + SUBSTITUTED.size() + " template=" + (ContentWorldTemplates.active() == null ? "none" : ContentWorldTemplates.active().getKey()));
        lines.add("  biome topBlock=" + biome.topBlock.getBlock().getRegistryName() + " fillerBlock=" + biome.fillerBlock.getBlock().getRegistryName());
        BlockPos ground = world.getHeight(pos);
        lines.add("  ground at " + ground.getX() + "," + (ground.getY() - 1) + "," + ground.getZ() + " is " + world.getBlockState(ground.down()).getBlock().getRegistryName());
        lines.add("  one below that: " + world.getBlockState(ground.down(2)).getBlock().getRegistryName());
        lines.add("  deep stone at y=40: " + world.getBlockState(new BlockPos(pos.getX(), 40, pos.getZ())).getBlock().getRegistryName());
        return lines;
    }

    public static void remember(World world) {
        if (world.provider == null) { return; }
        DIMENSIONS.put(world.provider.getBiomeProvider(), world.provider.getDimension());
    }

    @SubscribeEvent public static void onWorldLoad(WorldEvent.Load event) { remember(event.getWorld()); }

    @SubscribeEvent public static void onWorldUnload(WorldEvent.Unload event) { DIMENSIONS.remove(event.getWorld().getBiomeProvider()); }

    private static boolean allowed(Biome biome, List<BiomeFilter> whitelist, List<BiomeFilter> names) {
        if (!names.isEmpty() && Listing.blocks(BiomeFilter.any(names, biome), ContentControl.flag(ContentControl.BIOMES, "biomeNamesAreBlacklist", Config.worldgen.biomeNamesAreBlacklist))) { return false; }
        if (biome.getRegistryName() == null) { return true; }
        if (!blockBiomes()) { return true; }
        return BiomeFilter.any(whitelist, biome);
    }

    public static String shownName(Biome biome) {
        String held = biome.biomeName;
        if (held != null) { return held; }
        ResourceLocation name = biome.getRegistryName();
        return name == null ? "unknown" : name.getPath();
    }

    private static void count(Biome biome) {
        ResourceLocation name = biome.getRegistryName();
        BLOCKED.count(name == null ? ContentGeneratorControl.UNKNOWN : name.getNamespace());
    }
}
