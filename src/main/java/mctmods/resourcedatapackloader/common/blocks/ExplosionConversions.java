package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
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
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.level.ExplosionEvent;

public final class ExplosionConversions {
    private static final String KIND = "explosion conversions file";
    private static final String BLOCK = "block";
    private static final List<String> KEYS = Lists.plus(List.of("requires", BLOCK, "item", "becomes", "chance"), ConversionGate.KEYS);
    private static final List<String> BECOMES_KEYS = List.of("item", "count");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Block, BlockRule> WHOLE_BLOCKS = new IdentityHashMap<>();
    private static final Map<BlockState, BlockRule> EXACT_STATES = new IdentityHashMap<>();
    private static final Map<Item, List<ItemRule>> ITEMS = new IdentityHashMap<>();

    private ExplosionConversions() {}

    private record Terms(float chance, @Nullable ConversionGate gate) {
        boolean skips(Level level, BlockPos pos, Map<String, Object> bindings) { return chance < 1.0F && level.random.nextFloat() >= chance || ConversionGate.blocks(gate, level, pos, bindings); }
    }

    private record BlockRule(BlockState becomes, Terms terms) {}

    private record ItemRule(ItemStack input, ItemStack becomes, Terms terms) {}

    public static synchronized void load() {
        if (!GENERATION.stale()) { return; }
        WHOLE_BLOCKS.clear();
        EXACT_STATES.clear();
        ITEMS.clear();
        Json.eachEntry(PackManager.EXPLOSION_CONVERSIONS, KIND, ExplosionConversions::read);
        int count = WHOLE_BLOCKS.size() + EXACT_STATES.size() + ITEMS.values().stream().mapToInt(List::size).sum();
        if (count > 0) { Summary.info("content.explosionconversions", "Loaded " + count + " explosion conversion(s)"); }
    }

    public static synchronized List<ViewerRecipe> viewed() {
        load();
        List<ViewerRecipe> views = new ArrayList<>();
        WHOLE_BLOCKS.forEach((block, rule) -> addView(views, ViewerRecipe.ofBlock(block, rule.becomes()), rule.terms()));
        EXACT_STATES.forEach((state, rule) -> addView(views, ViewerRecipe.ofBlock(state.getBlock(), rule.becomes()), rule.terms()));
        for (List<ItemRule> rules : ITEMS.values()) {
            for (ItemRule rule : rules) { addView(views, ViewerRecipe.ofItem(rule.input(), rule.becomes()), rule.terms()); }
        }
        return views;
    }

    private static void addView(List<ViewerRecipe> views, ViewerRecipe view, Terms terms) {
        view.chance = terms.chance();
        view.conditional = terms.gate() != null;
        if (!view.empty()) { views.add(view); }
    }

    public static void onDetonate(ExplosionEvent.Detonate event) {
        Level level = event.getLevel();
        if (level.isClientSide()) { return; }
        load();
        if (!WHOLE_BLOCKS.isEmpty() || !EXACT_STATES.isEmpty()) { convertBlocks(level, event.getAffectedBlocks()); }
        if (!ITEMS.isEmpty()) { convertItems(level, event.getAffectedEntities()); }
    }

    private static void convertBlocks(Level level, List<BlockPos> affected) {
        Iterator<BlockPos> each = affected.iterator();
        while (each.hasNext()) {
            BlockPos pos = each.next();
            BlockState state = level.getBlockState(pos);
            BlockRule exact = EXACT_STATES.get(state);
            BlockRule rule = exact != null ? exact : WHOLE_BLOCKS.get(state.getBlock());
            if (rule == null || rule.terms().skips(level, pos, Map.of())) { continue; }
            each.remove();
            level.setBlock(pos, rule.becomes(), 3);
        }
    }

    private static void convertItems(Level level, List<Entity> affected) {
        Iterator<Entity> each = affected.iterator();
        while (each.hasNext()) {
            if (!(each.next() instanceof ItemEntity dropped) || !dropped.isAlive()) { continue; }
            ItemStack stack = dropped.getItem();
            List<ItemRule> rules = ITEMS.get(stack.getItem());
            ItemRule rule = rules == null ? null : first(rules, stack);
            if (rule == null || rule.terms().skips(level, dropped.blockPosition(), Map.of(ScriptEvents.ENTITY, dropped))) { continue; }
            ItemWorldConversions.convert(level, dropped, stack, rule.becomes(), false);
            each.remove();
        }
    }

    @Nullable private static ItemRule first(List<ItemRule> rules, ItemStack stack) {
        for (ItemRule rule : rules) {
            if (ContentStacks.matches(stack, rule.input())) { return rule; }
        }
        return null;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        boolean block = json.has(BLOCK);
        String item = Json.text(json, "item", "");
        if (block == !item.isEmpty()) {
            ContentLog.LOGGER.error("Explosion conversions file {} needs exactly one of block and item, skipping the entry", key);
            return;
        }
        Terms terms = new Terms(Json.clamped(json, "chance", 1.0F, 0.0F, 1.0F), ConversionGate.read(key, json, "Explosion conversion"));
        if (block) { readBlock(key, json, terms); }
        else { readItem(key, json, item, terms); }
    }

    private static void readBlock(ResourceLocation key, JsonObject json, Terms terms) {
        String written = Json.text(json, "becomes", "");
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Explosion conversions file {} gives no becomes, skipping the entry", key);
            return;
        }
        BlockState becomes = ContentStates.parse(written, key + " becomes");
        if (becomes == null) { return; }
        BlockMatchDef match = ContentParser.match(key, json.get(BLOCK));
        if (match == null) { return; }
        BlockRule rule = new BlockRule(becomes, terms);
        ContentStates.bind(match, key, BLOCK, block -> WHOLE_BLOCKS.put(block, rule), state -> EXACT_STATES.put(state, rule));
    }

    private static void readItem(ResourceLocation key, JsonObject json, String id, Terms terms) {
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        if (becomes == null) {
            ContentLog.LOGGER.error("Explosion conversions file {} needs a becomes object for an item, skipping the entry", key);
            return;
        }
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        ItemStack input = ContentStacks.parse(key, id, 1);
        ItemStack result = ContentStacks.parse(key, Json.text(becomes, "item", ""), Json.atLeast(becomes, "count", 1, 1));
        if (input.isEmpty() || result.isEmpty()) { return; }
        ITEMS.computeIfAbsent(input.getItem(), item -> new ArrayList<>()).add(new ItemRule(input, result, terms));
    }
}
