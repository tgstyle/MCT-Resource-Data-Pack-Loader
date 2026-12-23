package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ConversionGate;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class PistonConversions {
    private static final String KIND = "piston conversions file";
    private static final List<String> KEYS = Lists.plus(Arrays.asList("requires", "block", "item", "becomes", "minHarvestLevel", "maxPerPush"), ConversionGate.KEYS);
    private static final List<String> BECOMES_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Rule, Integer> USED = new IdentityHashMap<>();
    private static volatile Map<Block, BlockRule> wholeBlocks = Collections.emptyMap();
    private static volatile Map<IBlockState, BlockRule> metaStates = Collections.emptyMap();
    private static volatile Map<Item, List<ItemRule>> itemRules = Collections.emptyMap();

    private PistonConversions() {}

    private abstract static class Rule {
        final int minHarvest;
        final int maxPerPush;
        @Nullable final ConversionGate gate;

        Rule(int minHarvest, int maxPerPush, @Nullable ConversionGate gate) {
            this.minHarvest = minHarvest;
            this.maxPerPush = maxPerPush;
            this.gate = gate;
        }

        boolean serverOnly() { return maxPerPush > 0 || gate != null; }

        boolean skips(World world, BlockPos moved, Map<String, Object> bindings) { return maxPerPush > 0 && USED.getOrDefault(this, 0) >= maxPerPush || ConversionGate.blocks(gate, world, moved, bindings); }

        void counted() {
            if (maxPerPush > 0) { USED.merge(this, 1, Integer::sum); }
        }
    }

    private static final class BlockRule extends Rule {
        final IBlockState becomes;

        BlockRule(IBlockState becomes, int minHarvest, int maxPerPush, @Nullable ConversionGate gate) {
            super(minHarvest, maxPerPush, gate);
            this.becomes = becomes;
        }
    }

    private static final class ItemRule extends Rule {
        final ItemStack input;
        final ItemStack becomes;

        ItemRule(ItemStack input, ItemStack becomes, int maxPerPush, @Nullable ConversionGate gate) {
            super(Integer.MIN_VALUE, maxPerPush, gate);
            this.input = input;
            this.becomes = becomes;
        }
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        Map<Block, BlockRule> blocks = new IdentityHashMap<>();
        Map<IBlockState, BlockRule> metas = new IdentityHashMap<>();
        Map<Item, List<ItemRule>> items = new IdentityHashMap<>();
        Json.eachEntry(PackManager.PISTON_CONVERSIONS, KIND, (key, json) -> read(key, json, blocks, metas, items));
        wholeBlocks = blocks;
        metaStates = metas;
        itemRules = items;
        int itemCount = items.values().stream().mapToInt(List::size).sum();
        Summary.loaded("content.pistonconversions", blocks.size() + metas.size() + itemCount, "piston conversion(s)");
    }

    public static void beginMove() {
        USED.clear();
    }

    public static IBlockState pushed(World world, IBlockState state, BlockPos moved) {
        if (!world.isRemote) { load(); }
        IBlockState converted = convertBlock(world, state, moved);
        if (!world.isRemote) { convertItems(world, moved); }
        return converted;
    }

    private static IBlockState convertBlock(World world, IBlockState state, BlockPos moved) {
        BlockRule rule = ruleFor(state);
        if (rule == null || world.isRemote && rule.serverOnly()) { return state; }
        if (state.getBlock().getHarvestLevel(state) < rule.minHarvest || rule.skips(world, moved, Collections.emptyMap())) { return state; }
        rule.counted();
        return rule.becomes;
    }

    @Nullable private static BlockRule ruleFor(IBlockState state) {
        Map<IBlockState, BlockRule> metas = metaStates;
        BlockRule byMeta = metas.isEmpty() ? null : metas.get(stored(state));
        return byMeta != null ? byMeta : wholeBlocks.get(state.getBlock());
    }

    private static void convertItems(World world, BlockPos moved) {
        if (itemRules.isEmpty()) { return; }
        for (EntityItem dropped : world.getEntitiesWithinAABB(EntityItem.class, new AxisAlignedBB(moved))) {
            if (dropped.isDead) { continue; }
            ItemStack stack = dropped.getItem();
            List<ItemRule> rules = itemRules.get(stack.getItem());
            ItemRule rule = rules == null ? null : first(rules, stack);
            if (rule == null || rule.skips(world, moved, Collections.emptyMap())) { continue; }
            rule.counted();
            ItemWorldConversions.convert(dropped, stack, rule.becomes, false);
        }
    }

    @Nullable private static ItemRule first(List<ItemRule> rules, ItemStack stack) {
        for (ItemRule rule : rules) {
            if (ContentStacks.matches(stack, rule.input.getItem(), rule.input.getItemDamage())) { return rule; }
        }
        return null;
    }

    public static List<ViewerRecipe> viewed() {
        load();
        List<ViewerRecipe> views = new ArrayList<>();
        wholeBlocks.forEach((block, rule) -> addView(views, ViewerRecipe.ofBlock(block, null, rule.becomes), rule));
        metaStates.forEach((state, rule) -> addView(views, ViewerRecipe.ofBlock(state.getBlock(), state, rule.becomes), rule));
        for (List<ItemRule> rules : itemRules.values()) {
            for (ItemRule rule : rules) { addView(views, ViewerRecipe.ofItem(rule.input, rule.becomes), rule); }
        }
        return views;
    }

    private static void addView(List<ViewerRecipe> views, ViewerRecipe view, Rule rule) {
        view.maxPerPush = rule.maxPerPush;
        view.minHarvest = rule.minHarvest;
        view.conditional = rule.gate != null;
        if (!view.empty()) { views.add(view); }
    }

    @SuppressWarnings("deprecation") static IBlockState stored(IBlockState state) {
        Block block = state.getBlock();
        return block.getStateFromMeta(block.getMetaFromState(state));
    }

    private static void read(ResourceLocation key, JsonObject json, Map<Block, BlockRule> blocks, Map<IBlockState, BlockRule> metas, Map<Item, List<ItemRule>> items) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String block = Json.trimmed(json, "block", "");
        String item = Json.trimmed(json, "item", "");
        if (block.isEmpty() == item.isEmpty()) {
            ContentLog.LOGGER.error("Piston conversions file {} needs exactly one of block and item, skipping the entry", key);
            return;
        }
        int maxPerPush = Json.atLeast(json, "maxPerPush", 0, 0);
        ConversionGate gate = ConversionGate.read(key, json, "Piston conversion");
        if (block.isEmpty()) { readItem(key, json, item, maxPerPush, gate, items); }
        else { readBlock(key, json, block, minHarvest(json), maxPerPush, gate, blocks, metas); }
    }

    private static int minHarvest(JsonObject json) {
        return json.has("minHarvestLevel") ? Json.getInt(json, "minHarvestLevel") : Integer.MIN_VALUE;
    }

    private static void readBlock(ResourceLocation key, JsonObject json, String named, int minHarvest, int maxPerPush, @Nullable ConversionGate gate, Map<Block, BlockRule> blocks, Map<IBlockState, BlockRule> metas) {
        String written = Json.trimmed(json, "becomes", "");
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Piston conversions file {} gives no becomes, skipping the entry", key);
            return;
        }
        IBlockState becomes = ContentStates.parse(written, key + " becomes");
        if (becomes == null) { return; }
        if (named.split(":").length < 3) {
            Block block = ContentStates.block(named, key + " block");
            if (block != null) { blocks.put(block, new BlockRule(becomes, minHarvest, maxPerPush, gate)); }
            return;
        }
        IBlockState state = ContentStates.parse(named, key + " block");
        if (state != null) { metas.put(stored(state), new BlockRule(becomes, minHarvest, maxPerPush, gate)); }
    }

    private static void readItem(ResourceLocation key, JsonObject json, String id, int maxPerPush, @Nullable ConversionGate gate, Map<Item, List<ItemRule>> items) {
        if (json.has("minHarvestLevel")) {
            ContentLog.LOGGER.error("Piston conversions file {} gives minHarvestLevel on an item entry, ignoring it", key);
        }
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        if (becomes == null) {
            ContentLog.LOGGER.error("Piston conversions file {} needs a becomes object for an item, skipping the entry", key);
            return;
        }
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        ItemStack input = ContentStacks.parse(key, id, 1);
        ItemStack result = ContentStacks.parse(key, Json.trimmed(becomes, "item", ""), Json.atLeast(becomes, "count", 1, 1));
        if (input.isEmpty() || result.isEmpty()) { return; }
        items.computeIfAbsent(input.getItem(), entry -> new ArrayList<>()).add(new ItemRule(input, result, maxPerPush, gate));
    }
}
