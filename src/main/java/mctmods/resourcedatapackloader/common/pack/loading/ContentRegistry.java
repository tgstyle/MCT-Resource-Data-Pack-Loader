package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.blocks.compress.ContentCompressables;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidReactions;
import mctmods.resourcedatapackloader.common.blocks.fluid.VanillaFluidRules;
import mctmods.resourcedatapackloader.common.blocks.plant.ContentCropBlock;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.fireworks.ContentFireworks;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.generated.ContentGenerated;
import mctmods.resourcedatapackloader.common.items.ContentDrinkItem;
import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.items.derived.DerivedItems;
import mctmods.resourcedatapackloader.common.pack.definitions.PackOptions;
import mctmods.resourcedatapackloader.common.pack.definitions.PackRequirements;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.DropDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidReactionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.items.TabDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.ContentBlockTypes;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.TriState;

public final class ContentRegistry {
    public static final String MAIN = "";
    public static final String WALL = "wall";
    public static final String PART = "part";
    private static final Map<ResourceLocation, BlockDef> BLOCK_DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, ItemDef> ITEM_DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, FluidDef> FLUID_DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, MaterialDef> MATERIAL_DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, TabDef> TAB_DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, ExposureDef> EXPOSURE_DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, BlockEntry> BLOCKS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, ItemEntry> ITEMS = new LinkedHashMap<>();
    private static final Map<Block, BlockEntry> BY_BLOCK = new LinkedHashMap<>();
    private static final Set<String> WARNED = new HashSet<>();
    private static final Set<String> CLAIMED = new HashSet<>();
    private static boolean loaded;

    private ContentRegistry() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        VanillaFluidRules.load();
        if (Config.contentOff()) { return; }
        parseExposures();
        if (!EXPOSURE_DEFS.isEmpty()) { Summary.info("exposures", "Loaded " + EXPOSURE_DEFS.size() + " exposure definition(s)"); }
        for (Map.Entry<ResourceLocation, String> held : ContentInherits.collect(PackManager.BLOCKS).entrySet()) {
            if (reserved(held.getKey())) { continue; }
            try {
                BlockDef def = Json.within("block definition", held.getKey(), () -> ContentCompressables.read(held.getKey(), held.getValue()) || DerivedBlocks.read(held.getKey(), held.getValue()) ? null : ContentParser.block(held.getKey(), held.getValue()));
                if (def != null) { BLOCK_DEFS.put(held.getKey(), def); }
            }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Parsing error in block definition {}, ignoring it: {}", held.getKey(), ex.getMessage()); }
        }
        for (Map.Entry<ResourceLocation, String> held : ContentInherits.collect(PackManager.ITEMS).entrySet()) {
            if (reserved(held.getKey())) { continue; }
            try {
                ItemDef def = Json.within("item definition", held.getKey(), () -> ContentParser.item(held.getKey(), held.getValue()));
                if (def != null) { ITEM_DEFS.put(held.getKey(), def); }
            }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Parsing error in item definition {}, ignoring it: {}", held.getKey(), ex.getMessage()); }
        }
        Json.eachFile(PackManager.FLUIDS, "fluid definition", (key, contents) -> {
            if (reserved(key)) { return; }
            FluidDef def = ContentParser.fluid(key, contents);
            if (def != null) { LastWins.put(FLUID_DEFS, "Fluid definition", key, def); }
        });
        Json.eachFile(PackManager.MATERIALS, "material file", (key, contents) -> {
            MaterialDef def = ContentParser.material(key, contents);
            if (def != null) { LastWins.put(MATERIAL_DEFS, "Material file", key, def); }
        });
        Json.eachFile(PackManager.TABS, "creative tab", (key, contents) -> {
            TabDef def = ContentParser.tab(key, contents);
            if (def != null) { TAB_DEFS.put(def.id(), def); }
        });
        if (!BLOCK_DEFS.isEmpty() || !ITEM_DEFS.isEmpty() || !FLUID_DEFS.isEmpty() || !TAB_DEFS.isEmpty()) { Summary.info("content", "Loaded " + BLOCK_DEFS.size() + " block, " + ITEM_DEFS.size() + " item, " + FLUID_DEFS.size() + " fluid and " + TAB_DEFS.size() + " creative tab definition(s)"); }
        if (!MATERIAL_DEFS.isEmpty()) { Summary.info("materials", "Loaded " + MATERIAL_DEFS.size() + " material definition(s)"); }
    }

    private static void parseExposures() {
        Json.eachFile(PackManager.EXPOSURES, "exposure definition", (key, contents) -> {
            ExposureDef def = ContentParser.exposure(key, contents);
            if (def != null) { LastWins.put(EXPOSURE_DEFS, "Exposure definition", key, def); }
        });
    }

    public static void reloadExposures() {
        if (!loaded || Config.contentOff()) { return; }
        EXPOSURE_DEFS.clear();
        parseExposures();
    }

    public static boolean reserved(ResourceLocation key) {
        if (!ResourceDataPackLoader.MOD_ID.equals(key.getNamespace())) { return false; }
        ContentLog.LOGGER.errorOnce(CLAIMED, key.getNamespace(), "A pack is trying to define content under '{}', which belongs to this mod. Content there is ignored, because it would claim ownership of things this mod registers and confuse the whitelists that read it. Use your own namespace, such as the pack name. Overriding this mod's own assets is still fine, only registering content is not", key.getNamespace());
        return true;
    }

    public static boolean available(JsonObject json, ResourceLocation key) {
        return available(Json.strings(json, PackRequirements.REQUIRES), key);
    }

    public static boolean available(List<String> requires, ResourceLocation key) {
        for (String asked : requires) {
            if (asked.startsWith(PackRequirements.CONFIG_GATE)) { PackOptions.gating(asked.substring(PackRequirements.CONFIG_GATE.length())); }
        }
        return holds(requires, key);
    }

    public static boolean holds(List<String> requires, Object key) {
        for (String asked : requires) {
            if (asked.startsWith(PackRequirements.FILE_GATE)) {
                String path = asked.substring(PackRequirements.FILE_GATE.length()).replace('\\', '/');
                if (path.contains("..") || path.startsWith("/") || path.contains(":")) {
                    if (WARNED.add(asked)) { ContentLog.LOGGER.warn("Skipping anything that requires {}, whose path must be relative to the game folder, without '..'", asked); }
                    return false;
                }
                if (Files.exists(PackRequirements.gameDirectory().resolve(path))) { continue; }
                skipped(key, asked);
                return false;
            }
            if (asked.startsWith(PackRequirements.CONFIG_GATE)) {
                String option = asked.substring(PackRequirements.CONFIG_GATE.length());
                int split = option.indexOf(':');
                Boolean held = split < 0 ? PackOptions.anywhere(option) : PackOptions.option(option.substring(0, split), option.substring(split + 1));
                if (Boolean.TRUE.equals(held)) { continue; }
                if (held == null && WARNED.add(asked)) { ContentLog.LOGGER.warn("Skipping anything that requires {}, which no pack option file defines. Check the name against the files in rdploader/config", asked); }
                skipped(key, asked);
                return false;
            }
            if (PackRequirements.modLoaded(asked) || PackManager.get().provides(asked)) { continue; }
            if (WARNED.add(asked)) { ContentLog.LOGGER.info("Skipping anything that requires {}, which is neither an installed mod nor a loaded pack. Turn on debug logging to see each one", asked); }
            skipped(key, asked);
            return false;
        }
        return true;
    }

    private static void skipped(Object key, String asked) { ContentLog.LOGGER.debug("Skipping {}, it requires {}", key, asked); }

    public static void addDef(BlockDef def) { BLOCK_DEFS.put(def.key(), def); }

    public static boolean hasDef(ResourceLocation key) { return BLOCK_DEFS.containsKey(key); }

    public static Collection<BlockDef> blockDefs() { return Collections.unmodifiableCollection(BLOCK_DEFS.values()); }

    public static Collection<ItemDef> itemDefs() { return Collections.unmodifiableCollection(ITEM_DEFS.values()); }

    @Nullable public static ItemDef itemDef(ResourceLocation id) {
        ItemEntry entry = ITEMS.get(id);
        return entry == null ? null : entry.def();
    }

    public static Collection<FluidDef> fluidDefs() { return Collections.unmodifiableCollection(FLUID_DEFS.values()); }

    public static Collection<MaterialDef> materialDefs() { return Collections.unmodifiableCollection(MATERIAL_DEFS.values()); }

    public static Collection<TabDef> tabDefs() { return Collections.unmodifiableCollection(TAB_DEFS.values()); }

    public static Collection<ExposureDef> exposures() { return Collections.unmodifiableCollection(EXPOSURE_DEFS.values()); }

    @Nullable public static MaterialDef material(String name, Object context) {
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("{} names no material, the item is skipped", context);
            return null;
        }
        ResourceLocation key = ResourceLocation.tryParse(name);
        MaterialDef def = key == null ? null : MATERIAL_DEFS.get(key);
        if (def != null) { return available(def.requires(), def.key()) ? def : null; }
        ContentLog.LOGGER.error("Unknown material '{}' in {}, the item is skipped. Known materials are {}", name, context, MATERIAL_DEFS.keySet());
        return null;
    }

    @Nullable public static TabDef tab(String label) {
        if (label == null || label.isEmpty()) { return null; }
        ResourceLocation key = ResourceLocation.tryParse(label);
        return key == null ? null : TAB_DEFS.get(key);
    }

    public static void addBlock(ResourceLocation id, Block block, BlockDef def, BlockVariant variant, String role) {
        BlockEntry entry = new BlockEntry(id, block, def, variant, role);
        BLOCKS.put(id, entry);
        BY_BLOCK.put(block, entry);
        if (def.flammability() > 0 || def.fireSpread() > 0) { ContentOverrides.flammable(block, def.fireSpread(), def.flammability()); }
    }

    public static void addItem(ResourceLocation id, Item item, @Nullable ItemDef def, @Nullable ItemVariant variant, @Nullable BlockEntry block, String tab) {
        ItemEntry entry = new ItemEntry(id, item, def, variant, block, tabId(tab, id.getNamespace()));
        ITEMS.put(id, entry);
        if (def != null && def.firework() != null) { ContentFireworks.index(item, def); }
    }

    public static String tabId(String named, String namespace) {
        String wanted = named == null ? "" : named.trim();
        if (wanted.isEmpty() || wanted.indexOf(':') >= 0) { return wanted; }
        String vanilla = ContentFormats.vanillaTab(wanted);
        return vanilla != null ? vanilla : namespace + ":" + wanted.toLowerCase(Locale.ROOT);
    }

    public static Collection<BlockEntry> blocks() { return Collections.unmodifiableCollection(BLOCKS.values()); }

    public static Collection<ItemEntry> items() { return Collections.unmodifiableCollection(ITEMS.values()); }

    @Nullable public static BlockEntry block(ResourceLocation id) { return BLOCKS.get(id); }

    @Nullable public static BlockEntry entry(Block block) { return BY_BLOCK.get(block); }

    @Nullable public static Integer lightBlock(Block block) {
        BlockEntry entry = BY_BLOCK.get(block);
        if (entry == null || ContentBlockTypes.SLAB.equals(entry.def().type())) { return null; }
        BlockDef def = entry.def();
        if (ContentBlockTypes.CONTAINER.equals(def.type()) && def.drawnContainer()) { return 0; }
        if (ContentBlockTypes.BELL.equals(def.type())) { return 0; }
        return Mth.clamp(def.lightOpacity(), 0, 15);
    }

    public static boolean lacks(String behavior, Block block) {
        BlockEntry entry = BY_BLOCK.get(block);
        return entry == null || !entry.def().behavesAs().contains(behavior);
    }

    public static Set<Block> resolveSoil(Iterable<String> names, ResourceLocation owner) {
        Set<Block> resolved = new HashSet<>();
        for (String name : names) {
            Block block = Registered.block(name);
            if (block != null) { resolved.add(block); }
            else { ContentLog.LOGGER.error("{} names soil {}, which is not registered, leaving it out", owner, name); }
        }
        return resolved;
    }

    public static void resolveFluidReactions() {
        for (FluidDef def : FLUID_DEFS.values()) {
            for (FluidReactionDef rule : def.behavior().reactions()) { FluidReactions.resolve(rule, def.key()); }
        }
        VanillaFluidRules.resolve();
    }

    public static void resolveStacks() {
        for (BlockDef def : BLOCK_DEFS.values()) {
            if (def.weight() >= 0) { ContentWeights.define(def.key(), def.weight()); }
            for (BlockVariant variant : def.variants()) {
                for (DropDef drop : variant.drops()) { resolveDrop(def, variant, drop); }
            }
        }
        for (BlockEntry entry : BLOCKS.values()) {
            if (entry.block() instanceof ContentCropBlock crop) { crop.resolve(ContentStacks.find(entry.def().key(), entry.def().cropSeed()), ContentStacks.find(entry.def().key(), entry.def().cropProduce())); }
        }
        ContentGenerated.cropLoot();
        for (ItemDef def : ITEM_DEFS.values()) {
            if (def.weight() >= 0) { ContentWeights.define(def.key(), def.weight()); }
            if (def.upgrade() != null) { ContentContainerUpgrades.check(def); }
            if (def.bow() != null && !def.bow().repairItem.isEmpty()) { def.bow().resolveRepair(ContentStacks.parse(def.key(), def.bow().repairItem, 1)); }
            if (def.container().isEmpty()) { continue; }
            Item container = ContentStacks.find(def.key(), def.container());
            for (ItemEntry entry : ITEMS.values()) {
                if (entry.def() == def && entry.item() instanceof ContentDrinkItem drink) { drink.resolveContainer(container); }
            }
        }
        DerivedItems.resolveLate();
    }

    private static void resolveDrop(BlockDef def, BlockVariant variant, DropDef drop) {
        if (drop.entity() != null) {
            if (!BuiltInRegistries.ENTITY_TYPE.containsKey(drop.entity())) { ContentLog.LOGGER.error("Drop entity {} for {} '{}' is not registered, that drop is skipped", drop.entity(), def.key(), variant.name()); }
            return;
        }
        if (drop.item() == null || !ContentStacks.registered(drop.item())) { ContentLog.LOGGER.error("Drop {} for {} '{}' is not registered, that drop is skipped", drop.item(), def.key(), variant.name()); }
    }

    public static boolean sustains(Set<Block> soil, BlockGetter level, BlockPos ground, BlockState plant) {
        BlockState state = level.getBlockState(ground);
        if (!soil.isEmpty()) { return soil.contains(state.getBlock()); }
        TriState decided = state.canSustainPlant(level, ground, Direction.UP, plant);
        if (decided.isDefault()) { return state.is(BlockTags.DIRT) || state.getBlock() instanceof FarmBlock; }
        return decided.isTrue();
    }

    public static boolean sustains(BlockGroup soil, BlockGetter level, BlockPos ground, BlockState plant) {
        return soil.isEmpty() ? sustains(Set.of(), level, ground, plant) : soil.contains(level.getBlockState(ground));
    }

    public record BlockEntry(ResourceLocation id, Block block, BlockDef def, BlockVariant variant, String role) {
        public boolean isMain() { return MAIN.equals(role); }
    }

    public record ItemEntry(ResourceLocation id, Item item, @Nullable ItemDef def, @Nullable ItemVariant variant, @Nullable BlockEntry block, String tab) {}
}
