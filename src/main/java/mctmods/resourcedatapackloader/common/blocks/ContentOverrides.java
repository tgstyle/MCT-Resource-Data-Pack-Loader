package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidOverrides;
import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndexes;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.generated.ContentGenerated;
import mctmods.resourcedatapackloader.common.items.HarvestLevels;
import mctmods.resourcedatapackloader.common.items.ItemModifiers;
import mctmods.resourcedatapackloader.common.items.MovedTabs;
import mctmods.resourcedatapackloader.common.items.RarityRules;
import mctmods.resourcedatapackloader.common.items.derived.ComponentPatch;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.OverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserEffects;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserItemKeys;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserMovement;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserShields;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserWeights;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.ContentToolTypes;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.BlockSelection;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.ItemHolders;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.ticks.RandomBecomes;
import mctmods.resourcedatapackloader.common.util.ticks.TickCounts;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.weights.WeightStacks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompostables;
import mctmods.resourcedatapackloader.core.util.LineSounds;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.DefaultDataComponentsBoundEvent;

public final class ContentOverrides {
    private static final List<String> TIERS = List.of("minecraft:needs_stone_tool", "minecraft:needs_iron_tool", "minecraft:needs_diamond_tool", ContentFormats.NEEDS_NETHERITE_TOOL);
    private static final List<String> HARVEST_TAG_PREFIXES = List.of("mineable/", "needs_", "incorrect_for_");
    private static final int DEFAULT_FIRE_SPREAD = 5;
    private static final List<String> OVERRIDE_KEYS = List.of("hardness", "resistance", "slipperiness", "light", "lightOpacity", "soundType", "harvestTool", "harvestToolLevel", "flammability", "fireSpread", "maxStackSize", "maxDamage", "containerItem", "effects", "food", "requires", "weight", "tool", "blocksSpawns", "blocksWeather", "items", "blocks", "fireResistant", "rarity", "rarityWhen", "components", "attributes", "repair", "randomTick", "collision", "speedFactor", "jumpFactor", "creativeTab", "harvestLevels", "glint", "enchantability", "full3d", "fluids", "temperature", "density", "viscosity", "luminosity", "gaseous", "color", "unlocalizedName");
    private static final List<String> FOOD_KEYS = List.of("heal", "saturation", "alwaysEdible", "effects");
    private static final List<String> TOOL_KEYS = List.of("minesWith", "speed");
    private static final Map<Identifier, OverrideDef> DEFS = new LinkedHashMap<>();
    private static final Map<Block, BlockSnapshot> BLOCKS = new IdentityHashMap<>();
    private static final Map<Block, FireSnapshot> FIRE = new IdentityHashMap<>();
    private static final Map<Item, ItemSnapshot> ITEMS = new IdentityHashMap<>();
    private static final Map<Potion, List<MobEffectInstance>> POTIONS = new IdentityHashMap<>();
    private static final PackGeneration LOADED = new PackGeneration();
    private static final PackGeneration APPLIED = new PackGeneration();
    private static final Map<Block, OverrideDef> TICKS = new IdentityHashMap<>();
    private static volatile Map<Block, Integer> lightBlocks = Collections.emptyMap();
    private static volatile Map<Block, OverrideDef> tickRules = Collections.emptyMap();
    private static volatile boolean tagsBound;

    private ContentOverrides() {}

    private static boolean byTag(@Nullable List<String> names) { return names != null && names.stream().anyMatch(name -> Settings.lower(name).startsWith("#")); }

    @Nullable public static Integer lightBlock(Block block) {
        Map<Block, Integer> held = lightBlocks;
        return held.isEmpty() ? null : held.get(block);
    }

    public static boolean forcesTick(Block block) {
        Map<Block, OverrideDef> held = tickRules;
        return !held.isEmpty() && held.containsKey(block);
    }

    public static void randomTick(ServerLevel level, BlockPos pos, Block block, RandomSource random) {
        Map<Block, OverrideDef> held = tickRules;
        if (held.isEmpty()) { return; }
        OverrideDef def = held.get(block);
        if (def == null || !level.getBlockState(pos).is(block)) { return; }
        RandomBecomes.tick(level, pos, random, def.randomTick(), def.source());
    }

    public static void reload() { if (APPLIED.stale()) { reapply(); } }

    public static void componentsBound(DefaultDataComponentsBoundEvent event) {
        if (!event.shouldUpdateStaticData()) { return; }
        tagsBound = true;
        ITEMS.replaceAll((item, held) -> new ItemSnapshot(item.components(), held.remaining()));
        reapply();
    }

    private static void reapply() {
        Map<Block, OverrideDef> ticked = tickRules;
        WeightStacks.release();
        load();
        restoreAll();
        RarityRules.clear();
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (entry.def() != null) { RarityRules.pack(entry.item(), entry.def().traits()); }
            if (entry.variant() != null || entry.block() != null) { RarityRules.keep(entry.item()); }
        }
        Map<Block, Integer> lights = new IdentityHashMap<>();
        int applied = 0;
        applyPackRepairs();
        applyCompostables();
        for (OverrideDef def : DEFS.values()) {
            if (!ContentRegistry.available(def.requires(), def.target())) { continue; }
            if (apply(def, lights)) { applied++; }
        }
        RarityRules.publish();
        lightBlocks = lights.isEmpty() ? Collections.emptyMap() : lights;
        tickRules = TICKS.isEmpty() ? Collections.emptyMap() : new IdentityHashMap<>(TICKS);
        retick(ticked);
        ShieldIndexes.rebuild();
        BlockMovement.publish();
        if (applied > 0) { Summary.info("overrides", "Applied " + applied + " override(s) to existing blocks, items, fluids and potion types"); }
        ContentGenerated.retag();
        WeightStacks.reinstall();
    }

    private static void applyPackRepairs() {
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            ItemDef def = entry.def();
            if (def == null || !ItemHolders.of(entry.item()).areComponentsBound()) { continue; }
            ItemModifiersDef modifiers = def.modifiers() == null || def.modifiers().repairable() == null ? null : def.modifiers();
            ItemTraitsDef traits = def.traits() == null || !def.traits().late() ? null : def.traits();
            if (modifiers == null && traits == null) { continue; }
            ITEMS.computeIfAbsent(entry.item(), ItemSnapshot::of);
            DataComponentMap.Builder builder = DataComponentMap.builder().addAll(entry.item().components());
            if (traits != null) { traits.on(builder, def.key()); }
            if (modifiers != null) { ItemModifiers.repair(builder, modifiers); }
            ItemHolders.of(entry.item()).bindComponents(builder.build());
        }
    }

    private static void applyCompostables() {
        if (ContentCompostables.none()) { return; }
        for (Item item : BuiltInRegistries.ITEM) {
            if (!ItemHolders.of(item).areComponentsBound()) { continue; }
            DataComponentMap.Builder builder = DataComponentMap.builder().addAll(item.components());
            if (!LineCompostables.apply(builder, item)) { continue; }
            ITEMS.computeIfAbsent(item, ItemSnapshot::of);
            ItemHolders.of(item).bindComponents(builder.build());
        }
    }

    private static void retick(Map<Block, OverrideDef> was) {
        Map<Block, OverrideDef> now = tickRules;
        if (was.keySet().equals(now.keySet())) { return; }
        Set<Block> changed = Collections.newSetFromMap(new IdentityHashMap<>());
        changed.addAll(was.keySet());
        changed.addAll(now.keySet());
        for (Block block : changed) {
            for (BlockState state : block.getStateDefinition().getPossibleStates()) { state.initCache(); }
        }
        TickCounts.recountLoaded();
    }

    public static void harvestTags(Map<String, Set<String>> tags, Map<String, Set<String>> removed) {
        load();
        for (OverrideDef def : DEFS.values()) {
            String harvest = def.harvestTool();
            if (harvest == null || !ContentRegistry.available(def.requires(), def.target())) { continue; }
            List<String> single = def.blocks();
            List<String> nested = List.of();
            if (single != null && !single.contains("*")) {
                nested = single.stream().filter(ContentOverrides::nests).toList();
                single = single.stream().filter(name -> !nests(name)).toList();
            }
            for (Block block : blocks(def, single)) { harvestTags(tags, removed, def, harvest, BuiltInRegistries.BLOCK.getKey(block).toString()); }
            for (String name : nested) { harvestTags(tags, removed, def, harvest, "#" + Registered.tagId(Settings.lower(name)) + "?"); }
        }
    }

    private static boolean nests(String name) {
        String lower = Settings.lower(name);
        Identifier tag = lower.startsWith("#") ? Registered.tagId(lower) : null;
        return tag != null && HARVEST_TAG_PREFIXES.stream().noneMatch(tag.getPath()::startsWith);
    }

    private static void harvestTags(Map<String, Set<String>> tags, Map<String, Set<String>> removed, OverrideDef def, String harvest, String entry) {
        ContentGenerated.harvestTags(tags, entry, harvest, def.harvestToolLevel());
        for (String tool : ContentToolTypes.HARVEST) {
            if (!tool.equals(harvest)) { ContentGenerated.tag(removed, HarvestLevels.mineable(tool), entry); }
        }
        int tier = Math.min(def.harvestToolLevel(), TIERS.size());
        for (int i = 0; i < TIERS.size(); i++) {
            if (i + 1 != tier) { ContentGenerated.tag(removed, TIERS.get(i), entry); }
        }
    }

    private static void load() {
        if (!LOADED.stale()) { return; }
        DEFS.clear();
        ContentWeights.clearOverrides();
        if (!Config.content.overrides()) { return; }
        Json.eachFile(PackManager.OVERRIDES, "override file", (key, contents) -> {
            Identifier source = Identifier.fromNamespaceAndPath(key.getNamespace(), PackManager.OVERRIDES + "/" + key.getPath());
            String path = key.getPath();
            int split = path.indexOf('/');
            if (split <= 0 || split == path.length() - 1) {
                ContentLog.LOGGER.error("Override file {} does not name a target. The path must be overrides/<namespace>/<name>.json, such as overrides/minecraft/stone.json", source);
                return;
            }
            Identifier target = ContentParser.location(path.substring(0, split) + ":" + path.substring(split + 1));
            if (target == null) {
                ContentLog.LOGGER.error("Override file {} names target '{}', which is not a valid id", source, path);
                return;
            }
            OverrideDef def = read(target, source, contents);
            if (def == null) { return; }
            OverrideDef previous = DEFS.put(target, def);
            if (previous != null) { ContentLog.LOGGER.debug("Override for {} from {} replaces the one from {}", target, source, previous.source()); }
        });
    }

    @Nullable private static OverrideDef read(Identifier target, Identifier source, String contents) {
        JsonObject json = Json.object(source, contents, "override file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", OVERRIDE_KEYS);
        if (json.has("rarity")) { VanillaClients.clientDrawn("Override file " + source, "rarity"); }
        String tool = json.has("harvestTool") ? Settings.lower(Json.getString(json, "harvestTool")) : null;
        if (tool != null && !ContentToolTypes.HARVEST.contains(tool)) {
            ContentLog.LOGGER.error("Override file {} names harvestTool '{}', which is not one of {}, leaving the tool alone", source, tool, ContentToolTypes.HARVEST);
            tool = null;
        }
        List<PotionEffectDef> effects = null;
        if (json.has("effects")) {
            effects = ContentParser.effects(source, json);
            if (effects.isEmpty()) {
                ContentLog.LOGGER.error("Override file {} has an effects list with no usable effects. To empty a potion type, that is not supported; remove the key instead", source);
                effects = null;
            }
        }
        OverrideDef def = new OverrideDef(target, source,
                floatOrNull(json, "hardness"), floatOrNull(json, "resistance"), floatOrNull(json, "slipperiness"),
                intOrNull(json, "light"), intOrNull(json, "lightOpacity"), stringOrNull(json, "soundType"),
                tool, Math.max(0, Json.getInt(json, "harvestToolLevel", 0)),
                intOrNull(json, "flammability"), Math.max(0, Json.getInt(json, "fireSpread", DEFAULT_FIRE_SPREAD)),
                intOrNull(json, "maxStackSize"), intOrNull(json, "maxDamage"), stringOrNull(json, "containerItem"),
                effects, json.has("food") ? food(source, Json.getJsonObject(json, "food")) : null,
                tool(source, json), Json.strings(json, "requires"), ContentParserWeights.weight(json, source), ContentParserShields.spawns(json, source), ContentParserShields.weather(json),
                json.has("items") ? Json.strings(json, "items") : null, json.has("blocks") ? Json.strings(json, "blocks") : null,
                json.has("fluids") ? null : ContentParserItemKeys.traits(source, json), json.has("components") ? Json.object(json, "components") : null, ContentParserItemKeys.modifiers(source, "", json), ContentParserEffects.randomTick(json, source.toString()),
                ContentParserMovement.movement(json, source.toString()), stringOrNull(json, "creativeTab"), HarvestLevels.read(source, json),
                json.has("fluids") ? Json.strings(json, "fluids") : null, FluidOverrides.read(source, json));
        if (json.has("full3d")) { ContentLog.LOGGER.warn("Override file {} sets full3d, which does nothing on this version: how an item is held comes from its model", source); }
        if (def.selects() && def.touchesPotionType()) { ContentLog.LOGGER.error("Override file {} picks its targets with items or blocks, so its effects, which only a potion type named by the file path takes, are ignored", source); }
        if (!def.touchesBlock() && !def.touchesItem() && !def.touchesPotionType() && !def.touchesFluid()) {
            ContentLog.LOGGER.error("Override file {} changes nothing it knows how to change, ignoring it", source);
            return null;
        }
        return def;
    }

    @Nullable private static OverrideDef.ToolDef tool(Identifier source, JsonObject json) {
        if (!json.has("tool")) { return null; }
        JsonObject held = Json.object(json, "tool");
        Json.unknownKeys(held, "tool", TOOL_KEYS);
        Identifier tag = Registered.tagId(Json.getString(held, "minesWith", ""));
        if (tag == null || !held.has("speed")) {
            ContentLog.LOGGER.error("Override file {} gives a tool that needs a speed and a minesWith block tag such as #minecraft:mineable/pickaxe, leaving it out", source);
            return null;
        }
        return new OverrideDef.ToolDef(Math.max(0.0F, Json.getFloat(held, "speed", 1.0F)), TagKey.create(Registries.BLOCK, tag));
    }

    private static OverrideDef.FoodDef food(Identifier source, JsonObject json) {
        Json.unknownKeys(json, "food", FOOD_KEYS);
        return new OverrideDef.FoodDef(Math.max(0, Json.getInt(json, "heal", 1)), Math.max(0.0F, Json.getFloat(json, "saturation", 0.6F)), Json.getBoolean(json, "alwaysEdible", false), ContentParser.effects(source, json));
    }

    private static boolean apply(OverrideDef def, Map<Block, Integer> lights) {
        boolean block = def.touchesBlock() && applyBlocks(def, lights);
        boolean item = def.touchesItem() && applyItems(def);
        boolean potion = def.touchesPotionType() && !def.selects() && applyPotion(def);
        boolean fluid = def.touchesFluid() && FluidOverrides.apply(def, lit -> BLOCKS.computeIfAbsent(lit, BlockSnapshot::of));
        if (!block && !item && !potion && !fluid) {
            if (!tagsBound && (byTag(def.items()) || byTag(def.blocks()))) { return false; }
            ContentLog.LOGGER.error("Override {} found nothing named {} it could change. Check the name and whether the mod that owns it is installed", def.source(), def.target());
            return false;
        }
        return true;
    }

    private static boolean applyBlocks(OverrideDef def, Map<Block, Integer> lights) {
        List<Block> blocks = blocks(def);
        for (Block block : blocks) { applyBlock(def, block, lights); }
        return !blocks.isEmpty();
    }

    private static boolean applyItems(OverrideDef def) {
        List<Item> items = items(def);
        for (Item item : items) { applyItem(def, item); }
        return !items.isEmpty();
    }

    private static List<Block> blocks(OverrideDef def) { return blocks(def, def.blocks()); }

    private static List<Block> blocks(OverrideDef def, @Nullable List<String> names) {
        if (!def.selects()) {
            Block block = Registered.find(BuiltInRegistries.BLOCK, def.target());
            return block == null ? List.of() : List.of(block);
        }
        if (names == null) { return List.of(); }
        BlockSelection selection = new BlockSelection("Override " + def.source(), "changes", names, def.source());
        List<Block> found = new ArrayList<>();
        for (Block block : BuiltInRegistries.BLOCK) {
            if (selection.matches(block)) { found.add(block); }
        }
        return found;
    }

    private static List<Item> items(OverrideDef def) {
        if (!def.selects()) {
            Item item = Registered.find(BuiltInRegistries.ITEM, def.target());
            return item == null ? List.of() : List.of(item);
        }
        if (def.items() == null) { return List.of(); }
        ItemSelection selection = new ItemSelection("Override " + def.source(), "changes");
        selection.readNames(def.items(), def.source());
        selection.unknown();
        List<Item> found = new ArrayList<>();
        Set<Identifier> ids = selection.items();
        for (Identifier tag : selection.tags()) { BuiltInRegistries.ITEM.getTagOrEmpty(TagKey.create(Registries.ITEM, tag)).forEach(held -> ids.add(BuiltInRegistries.ITEM.getKey(held.value()))); }
        for (Identifier id : ids) { found.add(BuiltInRegistries.ITEM.getValue(id)); }
        return found;
    }

    private static void applyBlock(OverrideDef def, Block block, Map<Block, Integer> lights) {
        BLOCKS.computeIfAbsent(block, BlockSnapshot::of);
        if (def.hardness() != null) { block.explosionResistance = Math.max(block.explosionResistance, def.hardness()); }
        if (def.resistance() != null) { block.explosionResistance = Math.max(0.0F, ContentTypes.legacyResistance(def.resistance())); }
        if (def.slipperiness() != null) { block.friction = def.slipperiness(); }
        if (def.movement() != null) { BlockMovement.override(block, def.movement()); }
        if (def.soundType() != null) { LineSounds.set(block, ContentTypes.soundType(def.soundType(), LineSounds.of(block), def.source())); }
        for (BlockState state : block.getStateDefinition().getPossibleStates()) {
            if (def.hardness() != null) { state.destroySpeed = def.hardness(); }
            if (def.light() != null) { state.lightEmission = Math.clamp(def.light(), 0, 15); }
        }
        if (def.lightOpacity() != null) { lights.put(block, Math.clamp(def.lightOpacity(), 0, 15)); }
        if (def.flammability() != null) {
            FIRE.computeIfAbsent(block, FireSnapshot::of);
            flammable(block, def.fireSpread(), Math.max(0, def.flammability()));
        }
        if (def.blocksSpawns() != null || def.blocksWeather() != null) { ShieldIndexes.override(block, def.blocksSpawns(), def.blocksWeather()); }
        if (def.randomTick() != null) { TICKS.put(block, def); }
        if (def.creativeTab() != null) { MovedTabs.move(def.source(), block.asItem(), def.creativeTab()); }
    }

    private static void applyItem(OverrideDef def, Item item) {
        if (def.weight() >= 0) { ContentWeights.override(BuiltInRegistries.ITEM.getKey(item), def.weight()); }
        if (def.creativeTab() != null) { MovedTabs.move(def.source(), item, def.creativeTab()); }
        if (def.modifiers() != null) { ItemModifiers.override(item, def.modifiers()); }
        RarityRules.override(item, def.traits());
        if (!ItemHolders.of(item).areComponentsBound()) { return; }
        ITEMS.computeIfAbsent(item, ItemSnapshot::of);
        DataComponentMap.Builder builder = DataComponentMap.builder().addAll(item.components());
        if (def.maxStackSize() != null) { builder.set(DataComponents.MAX_STACK_SIZE, Math.clamp(def.maxStackSize(), 1, 64)); }
        if (def.maxDamage() != null) {
            builder.set(DataComponents.MAX_DAMAGE, Math.max(0, def.maxDamage()));
            builder.set(DataComponents.DAMAGE, 0);
        }
        if (def.containerItem() != null) {
            Item container = ContentStacks.find(def.source(), def.containerItem());
            if (container != null) { item.craftingRemainingItem = new ItemStackTemplate(container); }
            else { ContentLog.LOGGER.error("Override {} names container item {}, which does not exist", def.source(), def.containerItem()); }
        }
        OverrideDef.ToolDef tool = def.tool();
        if (tool != null) { applyTool(def, tool, builder, item); }
        OverrideDef.FoodDef food = def.food();
        if (food != null) {
            builder.set(DataComponents.FOOD, food(food));
            if (!item.components().has(DataComponents.FOOD)) { builder.set(DataComponents.CONSUMABLE, consumable(def, food)); }
            else if (!food.effects().isEmpty()) { ContentLog.LOGGER.error("Override {} puts effects on {}, which is already food. Effects on existing food are not supported, only heal, saturation and alwaysEdible were applied", def.source(), def.target()); }
        }
        ItemTraitsDef traits = def.traits();
        HarvestLevels.apply(builder, def.harvestLevels());
        if (traits != null) { traits.on(builder, def.source()); }
        if (def.modifiers() != null) { ItemModifiers.repair(builder, def.modifiers()); }
        if (def.components() != null) { ComponentPatch.decode(builder, def.source(), def.components()); }
        ItemHolders.of(item).bindComponents(builder.build());
    }

    private static void applyTool(OverrideDef def, OverrideDef.ToolDef wanted, DataComponentMap.Builder builder, Item item) {
        Optional<HolderSet.Named<Block>> blocks = BuiltInRegistries.BLOCK.get(wanted.minesWith());
        if (blocks.isEmpty()) {
            ContentLog.LOGGER.error("Override {} names the block tag {}, which does not exist, leaving the tool of {} alone", def.source(), wanted.minesWith().location(), def.target());
            return;
        }
        Tool held = item.components().get(DataComponents.TOOL);
        List<Tool.Rule> rules = new ArrayList<>();
        rules.add(Tool.Rule.minesAndDrops(blocks.get(), wanted.speed()));
        if (held != null) { rules.addAll(held.rules()); }
        builder.set(DataComponents.TOOL, new Tool(List.copyOf(rules), held == null ? 1.0F : held.defaultMiningSpeed(), held == null ? 1 : held.damagePerBlock(), held == null || held.canDestroyBlocksInCreative()));
    }

    public static DataComponentMap validating(Item item, DataComponentMap components) {
        DataComponentMap defaults = item.components();
        if (!defaults.has(DataComponents.MAX_DAMAGE) || defaults.getOrDefault(DataComponents.MAX_STACK_SIZE, 1) <= 1) { return components; }
        return DataComponentMap.builder().addAll(components).set(DataComponents.MAX_STACK_SIZE, null).build();
    }

    private static FoodProperties food(OverrideDef.FoodDef food) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(food.heal()).saturationModifier(food.saturation());
        if (food.alwaysEdible()) { builder.alwaysEdible(); }
        return builder.build();
    }

    private static Consumable consumable(OverrideDef def, OverrideDef.FoodDef food) {
        Consumable.Builder builder = Consumables.defaultFood();
        for (PotionEffectDef entry : food.effects()) {
            MobEffectInstance made = effect(def, entry);
            if (made != null) { builder.onConsume(new ApplyStatusEffectsConsumeEffect(made, 1.0F)); }
        }
        return builder.build();
    }

    private static boolean applyPotion(OverrideDef def) {
        List<PotionEffectDef> effects = def.effects();
        Potion potion = effects == null ? null : Registered.find(BuiltInRegistries.POTION, def.target());
        if (potion == null) { return false; }
        List<MobEffectInstance> resolved = new ArrayList<>();
        for (PotionEffectDef entry : effects) {
            MobEffectInstance made = effect(def, entry);
            if (made != null) { resolved.add(made); }
        }
        POTIONS.computeIfAbsent(potion, held -> List.copyOf(held.getEffects()));
        potion.effects = List.copyOf(resolved);
        return true;
    }

    @Nullable private static MobEffectInstance effect(OverrideDef def, PotionEffectDef entry) {
        Holder<MobEffect> effect = ContentEffects.find(entry.potion());
        if (effect == null) {
            ContentLog.LOGGER.error("Override {} names effect {}, which does not exist, skipping that effect", def.source(), entry.potion());
            return null;
        }
        return new MobEffectInstance(effect, entry.duration(), entry.amplifier(), entry.ambient(), entry.showParticles());
    }

    private static void restoreAll() {
        BLOCKS.forEach((block, held) -> held.restore(block));
        FIRE.forEach((block, held) -> held.restore(block));
        ITEMS.forEach((item, held) -> held.restore(item));
        POTIONS.forEach((potion, held) -> potion.effects = held);
        ItemModifiers.clearOverrides();
        ShieldIndexes.clearOverrides();
        BlockMovement.clearOverrides();
        MovedTabs.clear();
        FluidOverrides.restoreAll();
        BLOCKS.clear();
        FIRE.clear();
        ITEMS.clear();
        POTIONS.clear();
        TICKS.clear();
        lightBlocks = Collections.emptyMap();
    }

    private static FireBlock fire() { return (FireBlock) Blocks.FIRE; }

    public static void flammable(Block block, int ignite, int burn) {
        FireBlock fire = fire();
        fire.igniteOdds.put(block, ignite);
        fire.burnOdds.put(block, burn);
    }

    @Nullable private static Float floatOrNull(JsonObject json, String key) { return json.has(key) ? Json.getFloat(json, key) : null; }

    @Nullable private static Integer intOrNull(JsonObject json, String key) { return json.has(key) ? Json.getInt(json, key) : null; }

    @Nullable private static String stringOrNull(JsonObject json, String key) { return json.has(key) ? Json.getString(json, key) : null; }

    private record BlockSnapshot(float resistance, float friction, float speedFactor, float jumpFactor, LineSounds.Sounds sound, float[] speeds, int[] lights) {
        static BlockSnapshot of(Block block) {
            List<BlockState> states = block.getStateDefinition().getPossibleStates();
            float[] speeds = new float[states.size()];
            int[] lights = new int[states.size()];
            for (int i = 0; i < states.size(); i++) {
                BlockState state = states.get(i);
                speeds[i] = state.destroySpeed;
                lights[i] = state.lightEmission;
            }
            return new BlockSnapshot(block.explosionResistance, block.friction, block.speedFactor, block.jumpFactor, LineSounds.of(block), speeds, lights);
        }

        void restore(Block block) {
            block.explosionResistance = resistance;
            block.friction = friction;
            block.speedFactor = speedFactor;
            block.jumpFactor = jumpFactor;
            LineSounds.set(block, sound);
            List<BlockState> states = block.getStateDefinition().getPossibleStates();
            for (int i = 0; i < states.size(); i++) {
                BlockState state = states.get(i);
                state.destroySpeed = speeds[i];
                state.lightEmission = lights[i];
            }
        }
    }

    private record FireSnapshot(@Nullable Integer ignite, @Nullable Integer burn) {
        static FireSnapshot of(Block block) {
            FireBlock fire = fire();
            return new FireSnapshot(fire.igniteOdds.containsKey(block) ? fire.igniteOdds.getInt(block) : null, fire.burnOdds.containsKey(block) ? fire.burnOdds.getInt(block) : null);
        }

        void restore(Block block) {
            FireBlock fire = fire();
            if (ignite == null || burn == null) {
                fire.igniteOdds.removeInt(block);
                fire.burnOdds.removeInt(block);
                return;
            }
            flammable(block, ignite, burn);
        }
    }

    private record ItemSnapshot(DataComponentMap components, @Nullable ItemStackTemplate remaining) {
        static ItemSnapshot of(Item item) { return new ItemSnapshot(item.components(), item.craftingRemainingItem); }

        void restore(Item item) {
            ItemHolders.of(item).bindComponents(components);
            item.craftingRemainingItem = remaining;
        }
    }
}
