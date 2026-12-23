package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;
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
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.entity.EntityInvulnerabilityCheckEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

public final class ItemWorldConversions {
    private static final String FLUID_KIND = "item in fluid file";
    private static final String BURN_KIND = "burn conversions file";
    private static final String FIREPROOF = "rdplFireproof";
    private static final String FLUID_TICKS = "rdplFluidTicks";
    private static final int BURN_GAP = 40;
    private static final List<String> FLUID_KEYS = Lists.plus(List.of("item", "fluid", "becomes", "ticks", "requires", "inputs", "fluidConsume"), ConversionGate.KEYS);
    private static final List<String> BURN_KEYS = Lists.plus(List.of("item", "becomes", "requires", "ticks"), ConversionGate.KEYS);
    private static final List<String> INPUT_KEYS = List.of("item", "count", "consume");
    private static final List<String> BECOMES_KEYS = List.of("item", "count");
    private static final List<String> FLUID_BECOMES_KEYS = List.of("item", "count", "block", "fluid");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, List<Conversion>> IN_FLUID = new IdentityHashMap<>();
    private static final Map<Item, List<Conversion>> BURN = new IdentityHashMap<>();
    private static final Map<ItemEntity, Burning> BURNING = new WeakHashMap<>();

    private ItemWorldConversions() {}

    private record Input(ItemStack stack, int count, boolean consume) {
        boolean matches(ItemStack other) { return ContentStacks.matches(other, stack); }
    }

    private static final class Burning {
        private final long start;
        private final boolean blocked;
        private long last;

        Burning(long start, boolean blocked) {
            this.start = start;
            this.last = start;
            this.blocked = blocked;
        }
    }

    private record Conversion(ItemStack input, @Nullable List<Input> inputs, @Nullable Fluid fluid, ItemStack becomes, @Nullable BlockState block, boolean fluidConsume, int ticks, @Nullable ConversionGate gate) {
        boolean matches(ItemStack stack, @Nullable Fluid in) {
            if (fluid != null && fluid != in) { return false; }
            if (inputs == null) { return ContentStacks.matches(stack, input); }
            for (Input each : inputs) {
                if (each.matches(stack)) { return true; }
            }
            return false;
        }

        boolean changesBlock() { return block != null || fluidConsume; }
    }

    public static synchronized void load() {
        if (!GENERATION.stale()) { return; }
        IN_FLUID.clear();
        BURN.clear();
        BURNING.clear();
        Json.eachObject(PackManager.ITEM_IN_FLUID, FLUID_KIND, ItemWorldConversions::readFluid);
        Json.eachObject(PackManager.BURN_CONVERSIONS, BURN_KIND, ItemWorldConversions::readBurn);
        int fluids = count(IN_FLUID);
        int burns = count(BURN);
        if (fluids > 0) { Summary.info("content.iteminfluid", "Loaded " + fluids + " item in fluid conversion(s)"); }
        if (burns > 0) { Summary.info("content.burnconversions", "Loaded " + burns + " burn conversion(s)"); }
    }

    public static void onEntityTick(EntityTickEvent.Pre event) {
        if (IN_FLUID.isEmpty() || !(event.getEntity() instanceof ItemEntity item) || item.level().isClientSide()) { return; }
        int counted = item.getPersistentData().getInt(FLUID_TICKS);
        int next = fluidTicks(item, counted);
        if (next == counted) { return; }
        if (next == 0) { item.getPersistentData().remove(FLUID_TICKS); }
        else { item.getPersistentData().putInt(FLUID_TICKS, next); }
    }

    private static int fluidTicks(ItemEntity entity, int counted) {
        ItemStack stack = entity.getItem();
        List<Conversion> rules = IN_FLUID.get(stack.getItem());
        if (rules == null) { return 0; }
        BlockPos pos = entity.blockPosition();
        Fluid fluid = FluidTouch.fluidOf(entity.level().getBlockState(pos).getBlock());
        Conversion rule = fluid == null ? null : first(rules, stack, fluid);
        if (rule == null) { return 0; }
        if (counted + 1 < rule.ticks()) { return counted + 1; }
        if (ConversionGate.blocks(rule.gate(), entity.level(), pos, Map.of(ScriptEvents.ENTITY, entity))) { return 0; }
        if (rule.inputs() == null) { convert(entity.level(), entity, stack, rule.becomes(), false); }
        else { craft(entity, pos, rule); }
        return 0;
    }

    public static void onInvulnerability(EntityInvulnerabilityCheckEvent event) {
        if (event.isInvulnerable() || !(event.getEntity() instanceof ItemEntity item) || !event.getSource().is(DamageTypeTags.IS_FIRE) || item.level().isClientSide() || !item.isAlive()) { return; }
        if (item.getPersistentData().getBoolean(FIREPROOF) || fireSpared(item)) { event.setInvulnerable(true); }
    }

    private static boolean fireSpared(ItemEntity entity) {
        if (BURN.isEmpty()) { return false; }
        ItemStack stack = entity.getItem();
        List<Conversion> rules = BURN.get(stack.getItem());
        Conversion rule = rules == null ? null : first(rules, stack, null);
        if (rule == null) { return false; }
        if (rule.ticks() > 0) {
            long now = entity.level().getGameTime();
            Burning burning = BURNING.get(entity);
            if (burning == null || now - burning.last > BURN_GAP) {
                burning = new Burning(now, burnBlocked(entity, rule));
                BURNING.put(entity, burning);
            }
            burning.last = now;
            if (burning.blocked) { return false; }
            if (now - burning.start < rule.ticks()) { return true; }
            BURNING.remove(entity);
        }
        else if (burnBlocked(entity, rule)) { return false; }
        convert(entity.level(), entity, stack, rule.becomes(), true);
        entity.clearFire();
        return true;
    }

    private static boolean burnBlocked(ItemEntity entity, Conversion rule) { return ConversionGate.blocks(rule.gate(), entity.level(), entity.blockPosition(), Map.of(ScriptEvents.ENTITY, entity)); }

    private static void readFluid(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FLUID_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String name = Json.text(json, "fluid", "");
        Fluid fluid = name.isEmpty() ? null : FluidTouch.named(name);
        if (fluid == null) {
            ContentLog.LOGGER.error("Item in fluid file {} names the fluid '{}', which is no placeable fluid, skipping it", key, name);
            return;
        }
        Conversion conversion = parse(key, json, fluid, Json.atLeast(json, "ticks", 20, 1));
        if (conversion == null) { return; }
        List<Input> inputs = conversion.inputs();
        if (inputs == null) {
            IN_FLUID.computeIfAbsent(conversion.input().getItem(), item -> new ArrayList<>()).add(conversion);
            return;
        }
        List<Item> seen = new ArrayList<>();
        for (Input each : inputs) {
            if (seen.contains(each.stack().getItem())) { continue; }
            seen.add(each.stack().getItem());
            IN_FLUID.computeIfAbsent(each.stack().getItem(), item -> new ArrayList<>()).add(conversion);
        }
    }

    private static void readBurn(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", BURN_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        Conversion conversion = parse(key, json, null, Json.atLeast(json, "ticks", 0, 0));
        if (conversion != null) { BURN.computeIfAbsent(conversion.input().getItem(), item -> new ArrayList<>()).add(conversion); }
    }

    @Nullable private static Conversion parse(ResourceLocation key, JsonObject json, @Nullable Fluid fluid, int ticks) {
        String id = Json.text(json, "item", "");
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        boolean listed = fluid != null && json.has("inputs");
        if (id.isEmpty() != listed || becomes == null) {
            ContentLog.LOGGER.error("Item conversion file {} needs one of item and inputs, and a becomes object, skipping it", key);
            return null;
        }
        Json.unknownKeys(becomes, "becomes", fluid == null ? BECOMES_KEYS : FLUID_BECOMES_KEYS);
        boolean asksBlock = fluid != null && (becomes.has("block") || becomes.has("fluid"));
        BlockState block = asksBlock ? placed(key, becomes) : null;
        if (asksBlock && block == null) { return null; }
        String made = Json.text(becomes, "item", "");
        ItemStack result = made.isEmpty() && block != null ? ItemStack.EMPTY : ContentStacks.parse(key, made, Json.atLeast(becomes, "count", 1, 1));
        if (result.isEmpty() && block == null) { return null; }
        boolean fluidConsume = fluid != null && Json.getBoolean(json, "fluidConsume", false);
        ConversionGate gate = ConversionGate.read(key, json, "Item conversion");
        if (listed) {
            List<Input> inputs = inputs(key, json);
            return inputs == null ? null : new Conversion(inputs.getFirst().stack(), inputs, fluid, result, block, fluidConsume, ticks, gate);
        }
        ItemStack input = ContentStacks.parse(key, id, 1);
        if (input.isEmpty()) { return null; }
        List<Input> single = block != null || fluidConsume ? List.of(new Input(input, 1, true)) : null;
        return new Conversion(input, single, fluid, result, block, fluidConsume, ticks, gate);
    }

    @Nullable private static List<Input> inputs(ResourceLocation key, JsonObject json) {
        List<Input> inputs = new ArrayList<>();
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "inputs"), "An input in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "inputs", INPUT_KEYS);
            ItemStack stack = ContentStacks.parse(key, Json.text(entry, "item", ""), 1);
            if (stack.isEmpty()) { return null; }
            inputs.add(new Input(stack, Json.atLeast(entry, "count", 1, 1), Json.getBoolean(entry, "consume", true)));
        }
        if (inputs.isEmpty()) {
            ContentLog.LOGGER.error("Item in fluid file {} has an empty inputs list, skipping it", key);
            return null;
        }
        return inputs;
    }

    @Nullable private static BlockState placed(ResourceLocation key, JsonObject becomes) {
        if (becomes.has("block") && becomes.has("fluid")) {
            ContentLog.LOGGER.error("Item in fluid file {} becomes both a block and a fluid, skipping it", key);
            return null;
        }
        if (becomes.has("block")) { return ContentStates.parse(Json.text(becomes, "block", ""), key + " becomes block"); }
        String written = Json.text(becomes, "fluid", "");
        Fluid made = FluidTouch.named(written);
        if (made == null) { ContentLog.LOGGER.error("Item in fluid file {} becomes the fluid '{}', which is no placeable fluid, skipping it", key, written); }
        return made == null ? null : made.defaultFluidState().createLegacyBlock();
    }

    private static void craft(ItemEntity trigger, BlockPos pos, Conversion rule) {
        Level level = trigger.level();
        List<ItemEntity> here = level.getEntitiesOfClass(ItemEntity.class, new AABB(pos), ItemEntity::isAlive);
        int crafts = rule.changesBlock() ? 1 : Integer.MAX_VALUE;
        List<Input> inputs = rule.inputs() == null ? List.of() : rule.inputs();
        for (Input each : inputs) { crafts = Math.min(crafts, have(here, each) / each.count()); }
        if (crafts < 1) { return; }
        for (Input each : inputs) {
            if (each.consume()) { take(here, each, each.count() * crafts); }
        }
        if (!rule.becomes().isEmpty()) {
            int max = rule.becomes().getMaxStackSize();
            for (int left = rule.becomes().getCount() * crafts; left > 0; left -= max) { spill(level, trigger, rule.becomes().copyWithCount(Math.min(left, max)), false); }
        }
        if (rule.block() != null) { level.setBlock(pos, rule.block(), 3); }
        else if (rule.fluidConsume()) { level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3); }
    }

    private static int have(List<ItemEntity> here, Input input) {
        int total = 0;
        for (ItemEntity each : here) {
            if (input.matches(each.getItem())) { total += each.getItem().getCount(); }
        }
        return total;
    }

    private static void take(List<ItemEntity> here, Input input, int amount) {
        int left = amount;
        for (ItemEntity each : here) {
            if (left <= 0) { return; }
            ItemStack held = each.getItem();
            if (!each.isAlive() || !input.matches(held)) { continue; }
            int used = Math.min(left, held.getCount());
            left -= used;
            ItemStack rest = held.copy();
            rest.shrink(used);
            if (rest.isEmpty()) { each.discard(); }
            else { each.setItem(rest); }
        }
    }

    @Nullable private static Conversion first(List<Conversion> rules, ItemStack stack, @Nullable Fluid fluid) {
        for (Conversion rule : rules) {
            if (rule.matches(stack, fluid)) { return rule; }
        }
        return null;
    }

    public static void convert(Level level, ItemEntity entity, ItemStack input, ItemStack becomes, boolean fireproof) {
        int max = becomes.getMaxStackSize();
        int total = input.getCount() * becomes.getCount();
        entity.setItem(becomes.copyWithCount(Math.min(total, max)));
        if (fireproof) { entity.getPersistentData().putBoolean(FIREPROOF, true); }
        for (int left = total - max; left > 0; left -= max) { spill(level, entity, becomes.copyWithCount(Math.min(left, max)), fireproof); }
    }

    private static void spill(Level level, ItemEntity from, ItemStack stack, boolean fireproof) {
        ItemEntity extra = new ItemEntity(level, from.getX(), from.getY(), from.getZ(), stack);
        extra.setDefaultPickUpDelay();
        if (fireproof) { extra.getPersistentData().putBoolean(FIREPROOF, true); }
        level.addFreshEntity(extra);
    }

    public static List<ViewerRecipe> viewedInFluid() { return viewed(IN_FLUID); }

    public static List<ViewerRecipe> viewedBurn() { return viewed(BURN); }

    private static synchronized List<ViewerRecipe> viewed(Map<Item, List<Conversion>> rules) {
        load();
        List<ViewerRecipe> views = new ArrayList<>();
        for (Conversion rule : rules.values().stream().flatMap(List::stream).distinct().toList()) {
            ViewerRecipe view = new ViewerRecipe();
            if (rule.inputs() == null) { view.input(rule.input()); }
            else {
                for (Input in : rule.inputs()) { view.input(in.stack().copyWithCount(in.count())); }
            }
            view.catalystFluid = rule.fluid();
            view.output(rule.becomes());
            if (rule.block() != null) { view.outputBlock(rule.block(), FluidTouch.fluidOf(rule.block().getBlock())); }
            view.ticks = rule.ticks();
            view.conditional = rule.gate() != null;
            if (!view.empty()) { views.add(view); }
        }
        return views;
    }

    private static int count(Map<Item, List<Conversion>> rules) { return (int) rules.values().stream().flatMap(List::stream).distinct().count(); }
}
