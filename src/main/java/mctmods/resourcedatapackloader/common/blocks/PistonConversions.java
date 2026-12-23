package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ConversionGate;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.block.BlockHarvest;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public final class PistonConversions {
    private static final String KIND = "piston conversions file";
    private static final String BLOCK = "block";
    private static final String MIN_HARVEST = "minHarvestLevel";
    private static final List<String> KEYS = Lists.plus(List.of("requires", BLOCK, "item", "becomes", MIN_HARVEST, "maxPerPush"), ConversionGate.KEYS);
    private static final List<String> BECOMES_KEYS = List.of("item", "count");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Terms, Integer> USED = new IdentityHashMap<>();
    private static volatile Map<Block, BlockRule> wholeBlocks = Collections.emptyMap();
    private static volatile Map<BlockState, BlockRule> exactStates = Collections.emptyMap();
    private static volatile Map<Item, List<ItemRule>> itemRules = Collections.emptyMap();

    private PistonConversions() {}

    private record Terms(int maxPerPush, @Nullable ConversionGate gate) {
        boolean serverOnly() { return maxPerPush > 0 || gate != null; }

        boolean skips(Level level, BlockPos moved) { return maxPerPush > 0 && USED.getOrDefault(this, 0) >= maxPerPush || ConversionGate.blocks(gate, level, moved, Map.of()); }

        void counted() {
            if (maxPerPush > 0) { USED.merge(this, 1, Integer::sum); }
        }
    }

    private record BlockRule(BlockState becomes, int minHarvest, Terms terms) {
        boolean tooSoft(BlockState state) { return minHarvest > Integer.MIN_VALUE && BlockHarvest.of(state) < minHarvest; }
    }

    private record ItemRule(ItemStack input, ItemStack becomes, Terms terms) {}

    public static synchronized void load() {
        if (!GENERATION.stale()) { return; }
        Map<Block, BlockRule> blocks = new IdentityHashMap<>();
        Map<BlockState, BlockRule> states = new IdentityHashMap<>();
        Map<Item, List<ItemRule>> items = new IdentityHashMap<>();
        Json.eachEntry(PackManager.PISTON_CONVERSIONS, KIND, (key, json) -> read(key, json, blocks, states, items));
        wholeBlocks = blocks;
        exactStates = states;
        itemRules = items;
        int count = blocks.size() + states.size() + items.values().stream().mapToInt(List::size).sum();
        if (count > 0) { Summary.info("content.pistonconversions", "Loaded " + count + " piston conversion(s)"); }
    }

    public static synchronized List<ViewerRecipe> viewed() {
        load();
        List<ViewerRecipe> views = new ArrayList<>();
        wholeBlocks.forEach((block, rule) -> addView(views, ViewerRecipe.ofBlock(block, rule.becomes()), rule.terms(), rule.minHarvest()));
        exactStates.forEach((state, rule) -> addView(views, ViewerRecipe.ofBlock(state.getBlock(), rule.becomes()), rule.terms(), rule.minHarvest()));
        for (List<ItemRule> rules : itemRules.values()) {
            for (ItemRule rule : rules) { addView(views, ViewerRecipe.ofItem(rule.input(), rule.becomes()), rule.terms(), Integer.MIN_VALUE); }
        }
        return views;
    }

    private static void addView(List<ViewerRecipe> views, ViewerRecipe view, Terms terms, int minHarvest) {
        view.maxPerPush = terms.maxPerPush();
        view.minHarvest = minHarvest;
        view.conditional = terms.gate() != null;
        if (!view.empty()) { views.add(view); }
    }

    public static void beginMove() { USED.clear(); }

    public static BlockState pushed(Level level, BlockState state, BlockPos moved) {
        if (!level.isClientSide()) { load(); }
        BlockState converted = convertBlock(level, state, moved);
        if (!level.isClientSide()) { convertItems(level, moved); }
        return converted;
    }

    private static BlockState convertBlock(Level level, BlockState state, BlockPos moved) {
        BlockRule rule = ruleFor(state);
        if (rule == null || level.isClientSide() && rule.terms().serverOnly()) { return state; }
        if (rule.tooSoft(state) || rule.terms().skips(level, moved)) { return state; }
        rule.terms().counted();
        return rule.becomes();
    }

    @Nullable private static BlockRule ruleFor(BlockState state) {
        Map<BlockState, BlockRule> states = exactStates;
        BlockRule exact = states.isEmpty() ? null : states.get(state);
        return exact != null ? exact : wholeBlocks.get(state.getBlock());
    }

    private static void convertItems(Level level, BlockPos moved) {
        if (itemRules.isEmpty()) { return; }
        for (ItemEntity dropped : level.getEntitiesOfClass(ItemEntity.class, new AABB(moved))) {
            if (!dropped.isAlive()) { continue; }
            ItemStack stack = dropped.getItem();
            List<ItemRule> rules = itemRules.get(stack.getItem());
            ItemRule rule = rules == null ? null : first(rules, stack);
            if (rule == null || rule.terms().skips(level, moved)) { continue; }
            rule.terms().counted();
            ItemWorldConversions.convert(level, dropped, stack, rule.becomes(), false);
        }
    }

    @Nullable private static ItemRule first(List<ItemRule> rules, ItemStack stack) {
        for (ItemRule rule : rules) {
            if (ContentStacks.matches(stack, rule.input())) { return rule; }
        }
        return null;
    }

    private static void read(ResourceLocation key, JsonObject json, Map<Block, BlockRule> blocks, Map<BlockState, BlockRule> states, Map<Item, List<ItemRule>> items) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        boolean block = json.has(BLOCK);
        String item = Json.text(json, "item", "");
        if (block == !item.isEmpty()) {
            ContentLog.LOGGER.error("Piston conversions file {} needs exactly one of block and item, skipping the entry", key);
            return;
        }
        Terms terms = new Terms(Json.atLeast(json, "maxPerPush", 0, 0), ConversionGate.read(key, json, "Piston conversion"));
        if (block) { readBlock(key, json, terms, blocks, states); }
        else { readItem(key, json, item, terms, items); }
    }

    private static void readBlock(ResourceLocation key, JsonObject json, Terms terms, Map<Block, BlockRule> blocks, Map<BlockState, BlockRule> states) {
        String written = Json.text(json, "becomes", "");
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Piston conversions file {} gives no becomes, skipping the entry", key);
            return;
        }
        BlockState becomes = ContentStates.parse(written, key + " becomes");
        if (becomes == null) {
            ContentLog.LOGGER.error("Piston conversions file {} names becomes {}, which is not a registered block, skipping the entry", key, written);
            return;
        }
        BlockMatchDef match = ContentParser.match(key, json.get(BLOCK));
        if (match == null) { return; }
        BlockRule rule = new BlockRule(becomes, json.has(MIN_HARVEST) ? Json.getInt(json, MIN_HARVEST) : Integer.MIN_VALUE, terms);
        ContentStates.bind(match, key, BLOCK, found -> blocks.put(found, rule), state -> states.put(state, rule));
    }

    private static void readItem(ResourceLocation key, JsonObject json, String id, Terms terms, Map<Item, List<ItemRule>> items) {
        if (json.has(MIN_HARVEST)) { ContentLog.LOGGER.error("Piston conversions file {} gives minHarvestLevel on an item entry, ignoring it", key); }
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        if (becomes == null) {
            ContentLog.LOGGER.error("Piston conversions file {} needs a becomes object for an item, skipping the entry", key);
            return;
        }
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        ItemStack input = ContentStacks.parse(key, id, 1);
        ItemStack result = ContentStacks.parse(key, Json.text(becomes, "item", ""), Json.atLeast(becomes, "count", 1, 1));
        if (input.isEmpty() || result.isEmpty()) { return; }
        items.computeIfAbsent(input.getItem(), entry -> new ArrayList<>()).add(new ItemRule(input, result, terms));
    }
}
