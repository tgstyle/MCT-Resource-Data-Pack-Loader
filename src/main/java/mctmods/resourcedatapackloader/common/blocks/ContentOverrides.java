package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndexes;
import mctmods.resourcedatapackloader.common.items.ItemModifiers;
import mctmods.resourcedatapackloader.common.items.ItemTraits;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.OverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserEffects;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserItemKeys;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserMovement;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserShields;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserWeights;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.ticks.RandomBecomes;
import mctmods.resourcedatapackloader.common.util.ticks.TickCounts;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentOverrides {
    private static final Map<ResourceLocation, OverrideDef> DEFS = new LinkedHashMap<>();
    private static final Map<Block, BlockSnapshot> BLOCKS = new IdentityHashMap<>();
    private static final Map<Block, FireSnapshot> FIRE = new IdentityHashMap<>();
    private static final Map<Item, ItemSnapshot> ITEMS = new IdentityHashMap<>();
    private static final Map<Item, FoodSnapshot> FOODS = new IdentityHashMap<>();
    private static final Map<PotionType, ImmutableList<PotionEffect>> TYPES = new IdentityHashMap<>();
    private static final Map<Item, OverrideDef.FoodDef> EDIBLE = new IdentityHashMap<>();
    private static final Map<Block, OverrideDef> RANDOM_TICKS = new IdentityHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<String> OVERRIDE_KEYS = Collections.unmodifiableList(Arrays.asList("hardness", "resistance", "slipperiness", "light", "lightOpacity", "soundType", "harvestTool", "harvestToolLevel", "flammability", "fireSpread", "maxStackSize", "maxDamage", "containerItem", "effects", "food", "requires", "weight", "blocksSpawns", "blocksWeather", "items", "blocks", "fireResistant", "rarity", "attributes", "repair", "randomTick", "collision", "speedFactor", "jumpFactor"));
    private static final List<String> FOOD_KEYS = Collections.unmodifiableList(Arrays.asList("heal", "saturation", "alwaysEdible", "effects"));

    private ContentOverrides() {}

    @Nullable public static OverrideDef.FoodDef edible(Item item) { return EDIBLE.isEmpty() ? null : EDIBLE.get(item); }

    public static void randomTick(World world, BlockPos pos, Block block, Random random) {
        if (RANDOM_TICKS.isEmpty()) { return; }
        OverrideDef def = RANDOM_TICKS.get(block);
        if (def == null || world.getBlockState(pos).getBlock() != block) { return; }
        RandomBecomes.tick(world, pos, random, def.randomTick, def.source);
    }

    public static boolean ticksOnItsOwn(Block block) {
        if (RANDOM_TICKS.isEmpty()) { return true; }
        BlockSnapshot snapshot = BLOCKS.get(block);
        return snapshot == null || snapshot.tickRandomly;
    }

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        Set<Block> ticked = new HashSet<>(RANDOM_TICKS.keySet());
        restoreAll();
        DEFS.clear();
        EDIBLE.clear();
        ContentWeights.clearOverrides();
        if (Config.content.overrides) { applyAll(); }
        BlockMovement.publish();
        ShieldIndexes.rebuild();
        if (!ticked.equals(RANDOM_TICKS.keySet())) { TickCounts.recountLoaded(); }
    }

    private static void applyAll() {
        PackManager.get().forEach(PackManager.OVERRIDES, PackManager.JSON, (namespace, path, contents) -> {
            ResourceLocation source = new ResourceLocation(namespace, PackManager.OVERRIDES + "/" + path);
            int split = path.indexOf('/');
            if (split <= 0 || split == path.length() - 1) {
                ContentLog.LOGGER.error("Override file {} does not name a target. The path must be overrides/<namespace>/<name>.json, such as overrides/minecraft/stone.json", source);
                return;
            }
            ResourceLocation target = new ResourceLocation(path.substring(0, split), path.substring(split + 1));
            try {
                OverrideDef def = Json.within("override file", source, () -> read(target, source, contents));
                if (def == null) { return; }
                OverrideDef previous = DEFS.put(target, def);
                if (previous != null) { ContentLog.LOGGER.debug("Override for {} from {} replaces the one from {}", target, source, previous.source); }
            }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Parsing error in override file {}, ignoring it: {}", source, ex.getMessage()); }
        });
        int applied = 0;
        for (OverrideDef def : DEFS.values()) {
            if (!ContentRegistry.available(def.requires, def.target)) { continue; }
            if (apply(def)) { applied++; }
        }
        if (applied > 0) { Summary.info("overrides", "Applied " + applied + " override(s) to existing blocks, items and potion types"); }
    }

    @Nullable private static OverrideDef read(ResourceLocation target, ResourceLocation source, String contents) {
        JsonObject json = Json.object(source, contents, "override file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", OVERRIDE_KEYS);
        OverrideDef def = new OverrideDef(target, source,
                Json.floatOrNull(json, "hardness"),
                Json.floatOrNull(json, "resistance"),
                Json.floatOrNull(json, "slipperiness"),
                Json.intOrNull(json, "light"),
                Json.intOrNull(json, "lightOpacity"),
                Json.stringOrNull(json, "soundType"),
                Json.stringOrNull(json, "harvestTool"),
                Json.getInt(json, "harvestToolLevel", 0),
                Json.intOrNull(json, "flammability"),
                Json.getInt(json, "fireSpread", 5),
                Json.intOrNull(json, "maxStackSize"),
                Json.intOrNull(json, "maxDamage"),
                Json.stringOrNull(json, "containerItem"),
                json.has("effects") ? effects(source, json) : null,
                json.has("food") ? food(source, Json.getJsonObject(json, "food")) : null,
                Json.strings(json, "requires"),
                ContentParserWeights.weight(json, source),
                ContentParserShields.spawns(json, source),
                ContentParserShields.weather(json),
                json.has("items") ? Json.strings(json, "items") : null,
                json.has("blocks") ? Json.strings(json, "blocks") : null,
                ContentParserItemKeys.traits(source, json),
                ContentParserItemKeys.modifiers(source, "", json),
                ContentParserEffects.randomTick(json, source.toString()),
                ContentParserMovement.movement(json, source.toString()));
        if (!def.touchesBlock() && !def.touchesItem() && !def.touchesPotionType()) {
            ContentLog.LOGGER.error("Override file {} changes nothing it knows how to change, ignoring it", source);
            return null;
        }
        if (def.selects() && def.touchesPotionType()) { ContentLog.LOGGER.error("Override file {} picks its targets with items or blocks, so its effects, which only a potion type named by the file path takes, are ignored", source); }
        return def;
    }

    private static boolean apply(OverrideDef def) {
        boolean block = def.touchesBlock() && applyBlocks(def);
        boolean item = def.touchesItem() && applyItems(def);
        boolean type = def.touchesPotionType() && !def.selects() && applyPotionType(def);
        if (!block && !item && !type) {
            ContentLog.LOGGER.error("Override {} found nothing named {} it could change. Check the name and whether the mod that owns it is installed", def.source, def.target);
            return false;
        }
        return true;
    }

    private static boolean applyBlocks(OverrideDef def) {
        List<Block> blocks = blocks(def);
        for (Block block : blocks) { applyBlock(def, block); }
        return !blocks.isEmpty();
    }

    private static boolean applyItems(OverrideDef def) {
        Collection<Item> items = items(def);
        for (Item item : items) { applyItem(def, item); }
        return !items.isEmpty();
    }

    private static List<Block> blocks(OverrideDef def) {
        if (!def.selects()) {
            Block block = Registries.find(ForgeRegistries.BLOCKS, def.target);
            return block == null ? Collections.emptyList() : Collections.singletonList(block);
        }
        if (def.blocks == null) { return Collections.emptyList(); }
        ItemSelection selection = ItemSelection.fromText("Override " + def.source, def.source, def.blocks);
        List<Block> found = new ArrayList<>();
        for (Block block : ForgeRegistries.BLOCKS) {
            if (selection.matches(block)) { found.add(block); }
        }
        return found;
    }

    private static Collection<Item> items(OverrideDef def) {
        if (!def.selects()) {
            Item item = Registries.find(ForgeRegistries.ITEMS, def.target);
            return item == null ? Collections.emptyList() : Collections.singletonList(item);
        }
        if (def.items == null) { return Collections.emptyList(); }
        Set<Item> found = new LinkedHashSet<>();
        ItemSelection.fromText("Override " + def.source, def.source, def.items).eachStack(stack -> found.add(stack.getItem()));
        return found;
    }

    private static void applyBlock(OverrideDef def, Block block) {
        BLOCKS.computeIfAbsent(block, BlockSnapshot::of);
        if (def.hardness != null) { block.setHardness(def.hardness); }
        if (def.resistance != null) { block.setResistance(def.resistance); }
        if (def.slipperiness != null) { block.setDefaultSlipperiness(def.slipperiness); }
        if (def.light != null) { block.setLightLevel(ContentSetup.lightLevel(def.light)); }
        if (def.lightOpacity != null) { block.setLightOpacity(MathHelper.clamp(def.lightOpacity, 0, 255)); }
        if (def.soundType != null) { block.blockSoundType = ContentTypes.soundType(def.soundType, block.blockSoundType, def.source.toString()); }
        if (def.harvestTool != null) { block.setHarvestLevel(def.harvestTool, def.harvestToolLevel); }
        if (def.flammability != null) {
            FIRE.computeIfAbsent(block, FireSnapshot::of);
            fire().setFireInfo(block, def.fireSpread, def.flammability);
        }
        if (def.blocksSpawns != null || def.blocksWeather != null) { ShieldIndexes.override(block, def.blocksSpawns, def.blocksWeather); }
        if (def.randomTick != null) {
            block.setTickRandomly(true);
            RANDOM_TICKS.put(block, def);
        }
        if (def.movement != null) { BlockMovement.override(block, def.movement); }
    }

    private static BlockFire fire() { return Objects.requireNonNull(Blocks.FIRE); }

    private static void applyItem(OverrideDef def, Item item) {
        ITEMS.computeIfAbsent(item, ItemSnapshot::of);
        if (def.maxStackSize != null) { item.setMaxStackSize(MathHelper.clamp(def.maxStackSize, 1, 64)); }
        if (def.maxDamage != null) { item.setMaxDamage(Math.max(0, def.maxDamage)); }
        if (def.containerItem != null) {
            ItemStack container = ContentStacks.parse(def.source, def.containerItem, 1);
            if (container.isEmpty()) { ContentLog.LOGGER.error("Override {} names container item {}, which does not exist", def.source, def.containerItem); }
            else { item.setContainerItem(container.getItem()); }
        }
        if (def.food != null) { applyFood(def, def.food, item); }
        if (def.weight >= 0) { ContentWeights.override(Objects.requireNonNull(item.getRegistryName()), def.weight); }
        if (def.traits != null) { ItemTraits.override(item, def.traits); }
        if (def.modifiers != null) { ItemModifiers.override(item, def.modifiers); }
    }

    private static void applyFood(OverrideDef def, OverrideDef.FoodDef food, Item item) {
        if (item instanceof ItemFood) {
            ItemFood eaten = (ItemFood) item;
            FOODS.computeIfAbsent(item, key -> FoodSnapshot.of(eaten));
            eaten.healAmount = food.heal;
            eaten.saturationModifier = food.saturation;
            eaten.alwaysEdible = food.alwaysEdible;
            if (!food.effects.isEmpty()) { ContentLog.LOGGER.error("Override {} puts effects on {}, which is already food. Effects on existing food are not supported, only heal, saturation and alwaysEdible were applied", def.source, def.target); }
            return;
        }
        EDIBLE.put(item, food);
    }

    private static boolean applyPotionType(OverrideDef def) {
        List<PotionEffectDef> effects = def.effects;
        if (effects == null) { return false; }
        PotionType type = Registries.find(ForgeRegistries.POTION_TYPES, def.target);
        if (type == null) { return false; }
        List<PotionEffect> resolved = new ArrayList<>(effects.size());
        for (PotionEffectDef effect : effects) {
            Potion potion = Registries.find(ForgeRegistries.POTIONS, effect.potion);
            if (potion == null) {
                ContentLog.LOGGER.error("Override {} names effect {}, which does not exist, skipping that effect", def.source, effect.potion);
                continue;
            }
            resolved.add(new PotionEffect(potion, effect.duration, effect.amplifier, effect.ambient, effect.showParticles));
        }
        TYPES.computeIfAbsent(type, key -> ImmutableList.copyOf(key.effects));
        type.effects = ImmutableList.copyOf(resolved);
        return true;
    }

    private static void restoreAll() {
        for (Map.Entry<Block, BlockSnapshot> entry : BLOCKS.entrySet()) { entry.getValue().restore(entry.getKey()); }
        for (Map.Entry<Block, FireSnapshot> entry : FIRE.entrySet()) { entry.getValue().restore(entry.getKey()); }
        for (Map.Entry<Item, ItemSnapshot> entry : ITEMS.entrySet()) { entry.getValue().restore(entry.getKey()); }
        for (Map.Entry<Item, FoodSnapshot> entry : FOODS.entrySet()) { entry.getValue().restore((ItemFood) entry.getKey()); }
        for (Map.Entry<PotionType, ImmutableList<PotionEffect>> entry : TYPES.entrySet()) { entry.getKey().effects = entry.getValue(); }
        BLOCKS.clear();
        FIRE.clear();
        ITEMS.clear();
        FOODS.clear();
        TYPES.clear();
        RANDOM_TICKS.clear();
        ShieldIndexes.clearOverrides();
        ItemTraits.clearOverrides();
        ItemModifiers.clearOverrides();
        BlockMovement.clearOverrides();
    }

    @Nullable private static List<PotionEffectDef> effects(ResourceLocation source, JsonObject json) {
        List<PotionEffectDef> effects = readEffects(source, json);
        if (effects.isEmpty()) {
            ContentLog.LOGGER.error("Override file {} has an effects list with no usable effects. To empty a potion type, that is not supported; remove the key instead", source);
            return null;
        }
        return effects;
    }

    private static OverrideDef.FoodDef food(ResourceLocation source, JsonObject json) {
        Json.unknownKeys(json, "food", FOOD_KEYS);
        return new OverrideDef.FoodDef(
                Math.max(0, Json.getInt(json, "heal", 1)),
                Math.max(0.0F, Json.getFloat(json, "saturation", 0.6F)),
                Json.getBoolean(json, "alwaysEdible", false),
                readEffects(source, json));
    }

    private static List<PotionEffectDef> readEffects(ResourceLocation source, JsonObject json) {
        if (!json.has("effects")) { return Collections.emptyList(); }
        return Collections.unmodifiableList(ContentParser.effects(source, Json.getJsonArray(json, "effects"), ContentParser.DEFAULT_EFFECT_TICKS, true));
    }

    private static final class BlockSnapshot {
        private final float hardness;
        private final float resistance;
        private final float slipperiness;
        private final int light;
        private final int lightOpacity;
        private final SoundType soundType;
        private final String[] harvestTools;
        private final int[] harvestLevels;
        private final List<IBlockState> states;
        private final boolean tickRandomly;

        private BlockSnapshot(float hardness, float resistance, float slipperiness, int light, int lightOpacity, SoundType soundType, String[] harvestTools, int[] harvestLevels, List<IBlockState> states, boolean tickRandomly) {
            this.hardness = hardness;
            this.resistance = resistance;
            this.slipperiness = slipperiness;
            this.light = light;
            this.lightOpacity = lightOpacity;
            this.soundType = soundType;
            this.harvestTools = harvestTools;
            this.harvestLevels = harvestLevels;
            this.states = states;
            this.tickRandomly = tickRandomly;
        }

        @SuppressWarnings("deprecation") static BlockSnapshot of(Block block) {
            List<IBlockState> states = new ArrayList<>(block.getBlockState().getValidStates());
            String[] tools = new String[states.size()];
            int[] levels = new int[states.size()];
            for (int i = 0; i < states.size(); i++) {
                tools[i] = block.getHarvestTool(states.get(i));
                levels[i] = block.getHarvestLevel(states.get(i));
            }
            return new BlockSnapshot(block.blockHardness, block.blockResistance, block.slipperiness, block.lightValue, block.lightOpacity, block.blockSoundType, tools, levels, states, block.getTickRandomly());
        }

        void restore(Block block) {
            block.blockHardness = hardness;
            block.blockResistance = resistance;
            block.setDefaultSlipperiness(slipperiness);
            block.lightValue = light;
            block.setLightOpacity(lightOpacity);
            block.blockSoundType = soundType;
            for (int i = 0; i < states.size(); i++) { block.setHarvestLevel(harvestTools[i], harvestLevels[i], states.get(i)); }
            block.setTickRandomly(tickRandomly);
        }
    }

    private static final class FireSnapshot {
        @Nullable private final Integer encouragement;
        @Nullable private final Integer flammability;

        private FireSnapshot(@Nullable Integer encouragement, @Nullable Integer flammability) {
            this.encouragement = encouragement;
            this.flammability = flammability;
        }

        static FireSnapshot of(Block block) {
            BlockFire fire = fire();
            return new FireSnapshot(fire.encouragements.get(block), fire.flammabilities.get(block));
        }

        void restore(Block block) {
            BlockFire fire = fire();
            if (encouragement == null || flammability == null) {
                fire.encouragements.remove(block);
                fire.flammabilities.remove(block);
                return;
            }
            fire().setFireInfo(block, encouragement, flammability);
        }
    }

    private static final class ItemSnapshot {
        private final int maxStackSize;
        private final int maxDamage;
        @Nullable private final Item containerItem;

        private ItemSnapshot(int maxStackSize, int maxDamage, @Nullable Item containerItem) {
            this.maxStackSize = maxStackSize;
            this.maxDamage = maxDamage;
            this.containerItem = containerItem;
        }

        static ItemSnapshot of(Item item) { return new ItemSnapshot(item.maxStackSize, item.maxDamage, item.getContainerItem()); }

        void restore(Item item) {
            item.setMaxStackSize(maxStackSize);
            item.setMaxDamage(maxDamage);
            item.containerItem = containerItem;
        }
    }

    private static final class FoodSnapshot {
        private final int heal;
        private final float saturation;
        private final boolean alwaysEdible;

        private FoodSnapshot(int heal, float saturation, boolean alwaysEdible) {
            this.heal = heal;
            this.saturation = saturation;
            this.alwaysEdible = alwaysEdible;
        }

        static FoodSnapshot of(ItemFood item) { return new FoodSnapshot(item.healAmount, item.saturationModifier, item.alwaysEdible); }

        void restore(ItemFood item) {
            item.healAmount = heal;
            item.saturationModifier = saturation;
            item.alwaysEdible = alwaysEdible;
        }
    }
}
