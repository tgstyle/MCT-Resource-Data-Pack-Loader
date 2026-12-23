package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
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
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ExplosionConversions {
    private static final String KIND = "explosion conversions file";
    private static final List<String> KEYS = Lists.plus(Arrays.asList("requires", "block", "item", "becomes", "chance"), ConversionGate.KEYS);
    private static final List<String> BECOMES_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Block, BlockRule> WHOLE_BLOCKS = new IdentityHashMap<>();
    private static final Map<IBlockState, BlockRule> META_STATES = new IdentityHashMap<>();
    private static final Map<Item, List<ItemRule>> ITEMS = new IdentityHashMap<>();

    private ExplosionConversions() {}

    private abstract static class Rule {
        final float chance;
        @Nullable final ConversionGate gate;

        Rule(float chance, @Nullable ConversionGate gate) {
            this.chance = chance;
            this.gate = gate;
        }

        boolean skips(World world, BlockPos pos, Map<String, Object> bindings) { return chance < 1.0F && world.rand.nextFloat() >= chance || ConversionGate.blocks(gate, world, pos, bindings); }
    }

    private static final class BlockRule extends Rule {
        final IBlockState becomes;

        BlockRule(IBlockState becomes, float chance, @Nullable ConversionGate gate) {
            super(chance, gate);
            this.becomes = becomes;
        }
    }

    private static final class ItemRule extends Rule {
        final ItemStack input;
        final ItemStack becomes;

        ItemRule(ItemStack input, ItemStack becomes, float chance, @Nullable ConversionGate gate) {
            super(chance, gate);
            this.input = input;
            this.becomes = becomes;
        }
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        WHOLE_BLOCKS.clear();
        META_STATES.clear();
        ITEMS.clear();
        Json.eachEntry(PackManager.EXPLOSION_CONVERSIONS, KIND, ExplosionConversions::read);
        int items = ITEMS.values().stream().mapToInt(List::size).sum();
        Summary.loaded("content.explosionconversions", WHOLE_BLOCKS.size() + META_STATES.size() + items, "explosion conversion(s)");
    }

    public static List<ViewerRecipe> viewed() {
        load();
        List<ViewerRecipe> views = new ArrayList<>();
        WHOLE_BLOCKS.forEach((block, rule) -> addView(views, ViewerRecipe.ofBlock(block, null, rule.becomes), rule));
        META_STATES.forEach((state, rule) -> addView(views, ViewerRecipe.ofBlock(state.getBlock(), state, rule.becomes), rule));
        for (List<ItemRule> rules : ITEMS.values()) {
            for (ItemRule rule : rules) { addView(views, ViewerRecipe.ofItem(rule.input, rule.becomes), rule); }
        }
        return views;
    }

    private static void addView(List<ViewerRecipe> views, ViewerRecipe view, Rule rule) {
        view.chance = rule.chance;
        view.conditional = rule.gate != null;
        if (!view.empty()) { views.add(view); }
    }

    @SubscribeEvent public static void onDetonate(ExplosionEvent.Detonate event) {
        if (event.getWorld().isRemote) { return; }
        load();
        if (!WHOLE_BLOCKS.isEmpty() || !META_STATES.isEmpty()) { convertBlocks(event); }
        if (!ITEMS.isEmpty()) { convertItems(event); }
    }

    private static void convertBlocks(ExplosionEvent.Detonate event) {
        Iterator<BlockPos> each = event.getAffectedBlocks().iterator();
        while (each.hasNext()) {
            BlockPos pos = each.next();
            IBlockState state = event.getWorld().getBlockState(pos);
            BlockRule byMeta = META_STATES.isEmpty() ? null : META_STATES.get(PistonConversions.stored(state));
            BlockRule rule = byMeta != null ? byMeta : WHOLE_BLOCKS.get(state.getBlock());
            if (rule == null || rule.skips(event.getWorld(), pos, Collections.emptyMap())) { continue; }
            each.remove();
            event.getWorld().setBlockState(pos, rule.becomes, 3);
        }
    }

    private static void convertItems(ExplosionEvent.Detonate event) {
        Iterator<Entity> each = event.getAffectedEntities().iterator();
        while (each.hasNext()) {
            Entity entity = each.next();
            if (!(entity instanceof EntityItem) || entity.isDead) { continue; }
            EntityItem dropped = (EntityItem) entity;
            ItemStack stack = dropped.getItem();
            List<ItemRule> rules = ITEMS.get(stack.getItem());
            ItemRule rule = rules == null ? null : first(rules, stack);
            if (rule == null || rule.skips(dropped.world, new BlockPos(dropped), Collections.singletonMap(ScriptEvents.ENTITY, dropped))) { continue; }
            ItemWorldConversions.convert(dropped, stack, rule.becomes, false);
            each.remove();
        }
    }

    @Nullable private static ItemRule first(List<ItemRule> rules, ItemStack stack) {
        for (ItemRule rule : rules) {
            if (ContentStacks.matches(stack, rule.input.getItem(), rule.input.getItemDamage())) { return rule; }
        }
        return null;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String block = Json.trimmed(json, "block", "");
        String item = Json.trimmed(json, "item", "");
        if (block.isEmpty() == item.isEmpty()) {
            ContentLog.LOGGER.error("Explosion conversions file {} needs exactly one of block and item, skipping the entry", key);
            return;
        }
        float chance = Json.chance(json, "chance", 1.0F);
        ConversionGate gate = ConversionGate.read(key, json, "Explosion conversion");
        if (block.isEmpty()) { readItem(key, json, item, chance, gate); }
        else { readBlock(key, json, block, chance, gate); }
    }

    private static void readBlock(ResourceLocation key, JsonObject json, String named, float chance, @Nullable ConversionGate gate) {
        String written = Json.trimmed(json, "becomes", "");
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Explosion conversions file {} gives no becomes, skipping the entry", key);
            return;
        }
        IBlockState becomes = ContentStates.parse(written, key + " becomes");
        if (becomes == null) { return; }
        if (named.split(":").length < 3) {
            Block block = ContentStates.block(named, key + " block");
            if (block != null) { WHOLE_BLOCKS.put(block, new BlockRule(becomes, chance, gate)); }
            return;
        }
        IBlockState state = ContentStates.parse(named, key + " block");
        if (state != null) { META_STATES.put(PistonConversions.stored(state), new BlockRule(becomes, chance, gate)); }
    }

    private static void readItem(ResourceLocation key, JsonObject json, String id, float chance, @Nullable ConversionGate gate) {
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        if (becomes == null) {
            ContentLog.LOGGER.error("Explosion conversions file {} needs a becomes object for an item, skipping the entry", key);
            return;
        }
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        ItemStack input = ContentStacks.parse(key, id, 1);
        ItemStack result = ContentStacks.parse(key, Json.trimmed(becomes, "item", ""), Json.atLeast(becomes, "count", 1, 1));
        if (input.isEmpty() || result.isEmpty()) { return; }
        ITEMS.computeIfAbsent(input.getItem(), item -> new ArrayList<>()).add(new ItemRule(input, result, chance, gate));
    }
}
