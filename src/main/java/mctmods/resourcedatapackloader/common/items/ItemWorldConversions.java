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
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.items.ItemHandlerHelper;

public final class ItemWorldConversions {
    private static final String FLUID_KIND = "item in fluid file";
    private static final String BURN_KIND = "burn conversions file";
    private static final int BURN_GAP = 40;
    private static final List<String> FLUID_KEYS = Lists.plus(Arrays.asList("item", "fluid", "becomes", "ticks", "requires", "inputs", "fluidConsume"), ConversionGate.KEYS);
    private static final List<String> BURN_KEYS = Lists.plus(Arrays.asList("item", "becomes", "requires", "ticks"), ConversionGate.KEYS);
    private static final List<String> INPUT_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count", "consume"));
    private static final List<String> BECOMES_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count"));
    private static final List<String> FLUID_BECOMES_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count", "block", "fluid"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, List<Conversion>> IN_FLUID = new IdentityHashMap<>();
    private static final Map<Item, List<Conversion>> BURN = new IdentityHashMap<>();
    private static final Map<EntityItem, Burning> BURNING = new WeakHashMap<>();

    private ItemWorldConversions() {}

    private static final class Input {
        final ItemStack stack;
        final int count;
        final boolean consume;

        Input(ItemStack stack, int count, boolean consume) {
            this.stack = stack;
            this.count = count;
            this.consume = consume;
        }

        boolean matches(ItemStack other) { return ContentStacks.matches(other, stack.getItem(), stack.getItemDamage()); }
    }

    private static final class Burning {
        final long start;
        final boolean blocked;
        long last;

        Burning(long start, boolean blocked) {
            this.start = start;
            this.last = start;
            this.blocked = blocked;
        }
    }

    private static final class Conversion {
        final ItemStack input;
        @Nullable final List<Input> inputs;
        @Nullable final Fluid fluid;
        final ItemStack becomes;
        @Nullable final IBlockState block;
        final boolean fluidConsume;
        final int ticks;
        @Nullable final ConversionGate gate;

        Conversion(ItemStack input, @Nullable List<Input> inputs, @Nullable Fluid fluid, ItemStack becomes, @Nullable IBlockState block, boolean fluidConsume, int ticks, @Nullable ConversionGate gate) {
            this.input = input;
            this.inputs = inputs;
            this.fluid = fluid;
            this.becomes = becomes;
            this.block = block;
            this.fluidConsume = fluidConsume;
            this.ticks = ticks;
            this.gate = gate;
        }

        boolean matches(ItemStack stack, @Nullable Fluid in) {
            if (fluid != null && (in == null || !fluid.getName().equals(in.getName()))) { return false; }
            if (inputs == null) { return ContentStacks.matches(stack, input.getItem(), input.getItemDamage()); }
            for (Input each : inputs) {
                if (each.matches(stack)) { return true; }
            }
            return false;
        }

        boolean changesBlock() { return block != null || fluidConsume; }
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        IN_FLUID.clear();
        BURN.clear();
        BURNING.clear();
        Json.eachObject(PackManager.ITEM_IN_FLUID, FLUID_KIND, ItemWorldConversions::readFluid);
        Json.eachObject(PackManager.BURN_CONVERSIONS, BURN_KIND, ItemWorldConversions::readBurn);
        Summary.loaded("content.iteminfluid", count(IN_FLUID), "item in fluid conversion(s)");
        Summary.loaded("content.burnconversions", count(BURN), "burn conversion(s)");
    }

    @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) { load(); }
    }

    public static int fluidTicks(EntityItem entity, int counted) {
        if (IN_FLUID.isEmpty() || entity.world.isRemote) { return 0; }
        ItemStack stack = entity.getItem();
        List<Conversion> rules = IN_FLUID.get(stack.getItem());
        if (rules == null) { return 0; }
        BlockPos pos = new BlockPos(entity);
        Fluid fluid = FluidTouch.fluidOf(entity.world.getBlockState(pos).getBlock());
        Conversion rule = fluid == null ? null : first(rules, stack, fluid);
        if (rule == null) { return 0; }
        if (counted + 1 < rule.ticks) { return counted + 1; }
        if (ConversionGate.blocks(rule.gate, entity.world, pos, Collections.singletonMap(ScriptEvents.ENTITY, entity))) { return 0; }
        if (rule.inputs == null) { convert(entity, stack, rule.becomes, false); }
        else { craft(entity, pos, rule); }
        return 0;
    }

    public static boolean fireSpared(EntityItem entity, DamageSource source) {
        if (BURN.isEmpty() || !source.isFireDamage() || entity.world.isRemote || entity.isDead) { return false; }
        ItemStack stack = entity.getItem();
        List<Conversion> rules = BURN.get(stack.getItem());
        Conversion rule = rules == null ? null : first(rules, stack, null);
        if (rule == null) { return false; }
        if (rule.ticks > 0) {
            long now = entity.world.getTotalWorldTime();
            Burning burning = BURNING.get(entity);
            if (burning == null || now - burning.last > BURN_GAP) {
                burning = new Burning(now, burnBlocked(entity, rule));
                BURNING.put(entity, burning);
            }
            burning.last = now;
            if (burning.blocked) { return false; }
            if (now - burning.start < rule.ticks) { return true; }
            BURNING.remove(entity);
        } else if (burnBlocked(entity, rule)) { return false; }
        convert(entity, stack, rule.becomes, true);
        entity.isImmuneToFire = true;
        entity.extinguish();
        return true;
    }

    private static boolean burnBlocked(EntityItem entity, Conversion rule) { return ConversionGate.blocks(rule.gate, entity.world, new BlockPos(entity), Collections.singletonMap(ScriptEvents.ENTITY, entity)); }

    private static void readFluid(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FLUID_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String name = Json.getString(json, "fluid", "").trim();
        Fluid fluid = name.isEmpty() ? null : FluidTouch.named(name);
        if (fluid == null) {
            ContentLog.LOGGER.error("Item in fluid file {} names the fluid '{}', which is no placeable fluid, skipping it", key, name);
            return;
        }
        Conversion conversion = parse(key, json, fluid, Json.atLeast(json, "ticks", 20, 1));
        if (conversion == null) { return; }
        if (conversion.inputs == null) {
            IN_FLUID.computeIfAbsent(conversion.input.getItem(), item -> new ArrayList<>()).add(conversion);
            return;
        }
        List<Item> seen = new ArrayList<>();
        for (Input each : conversion.inputs) {
            if (seen.contains(each.stack.getItem())) { continue; }
            seen.add(each.stack.getItem());
            IN_FLUID.computeIfAbsent(each.stack.getItem(), item -> new ArrayList<>()).add(conversion);
        }
    }

    private static void readBurn(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", BURN_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        Conversion conversion = parse(key, json, null, Json.atLeast(json, "ticks", 0, 0));
        if (conversion != null) { BURN.computeIfAbsent(conversion.input.getItem(), item -> new ArrayList<>()).add(conversion); }
    }

    @Nullable private static Conversion parse(ResourceLocation key, JsonObject json, @Nullable Fluid fluid, int ticks) {
        String id = Json.getString(json, "item", "").trim();
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        boolean listed = fluid != null && json.has("inputs");
        if (id.isEmpty() != listed || becomes == null) {
            ContentLog.LOGGER.error("Item conversion file {} needs one of item and inputs, and a becomes object, skipping it", key);
            return null;
        }
        Json.unknownKeys(becomes, "becomes", fluid == null ? BECOMES_KEYS : FLUID_BECOMES_KEYS);
        boolean asksBlock = fluid != null && (becomes.has("block") || becomes.has("fluid"));
        IBlockState block = asksBlock ? placed(key, becomes) : null;
        if (asksBlock && block == null) { return null; }
        String made = Json.getString(becomes, "item", "").trim();
        ItemStack result = made.isEmpty() && block != null ? ItemStack.EMPTY : ContentStacks.parse(key, made, Json.atLeast(becomes, "count", 1, 1));
        if (result.isEmpty() && block == null) { return null; }
        boolean fluidConsume = fluid != null && Json.getBoolean(json, "fluidConsume", false);
        ConversionGate gate = ConversionGate.read(key, json, "Item conversion");
        if (listed) {
            List<Input> inputs = inputs(key, json);
            return inputs == null ? null : new Conversion(inputs.get(0).stack, inputs, fluid, result, block, fluidConsume, ticks, gate);
        }
        ItemStack input = ContentStacks.parse(key, id, 1);
        if (input.isEmpty()) { return null; }
        List<Input> single = block != null || fluidConsume ? Collections.singletonList(new Input(input, 1, true)) : null;
        return new Conversion(input, single, fluid, result, block, fluidConsume, ticks, gate);
    }

    @Nullable private static List<Input> inputs(ResourceLocation key, JsonObject json) {
        List<Input> inputs = new ArrayList<>();
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "inputs"), "An input in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "inputs", INPUT_KEYS);
            ItemStack stack = ContentStacks.parse(key, Json.getString(entry, "item", "").trim(), 1);
            if (stack.isEmpty()) { return null; }
            inputs.add(new Input(stack, Json.atLeast(entry, "count", 1, 1), Json.getBoolean(entry, "consume", true)));
        }
        if (inputs.isEmpty()) {
            ContentLog.LOGGER.error("Item in fluid file {} has an empty inputs list, skipping it", key);
            return null;
        }
        return inputs;
    }

    @Nullable private static IBlockState placed(ResourceLocation key, JsonObject becomes) {
        if (becomes.has("block") && becomes.has("fluid")) {
            ContentLog.LOGGER.error("Item in fluid file {} becomes both a block and a fluid, skipping it", key);
            return null;
        }
        if (becomes.has("block")) { return ContentStates.parse(Json.trimmed(becomes, "block", ""), key + " becomes block"); }
        String written = Json.trimmed(becomes, "fluid", "");
        Fluid made = FluidTouch.named(written);
        if (made == null) { ContentLog.LOGGER.error("Item in fluid file {} becomes the fluid '{}', which is no placeable fluid, skipping it", key, written); }
        return made == null ? null : made.getBlock().getDefaultState();
    }

    private static void craft(EntityItem trigger, BlockPos pos, Conversion rule) {
        World world = trigger.world;
        List<EntityItem> here = new ArrayList<>();
        for (EntityItem found : world.getEntitiesWithinAABB(EntityItem.class, new AxisAlignedBB(pos))) {
            if (!found.isDead) { here.add(found); }
        }
        int crafts = rule.changesBlock() ? 1 : Integer.MAX_VALUE;
        List<Input> inputs = rule.inputs == null ? Collections.emptyList() : rule.inputs;
        for (Input each : inputs) { crafts = Math.min(crafts, have(here, each) / each.count); }
        if (crafts < 1) { return; }
        for (Input each : inputs) {
            if (each.consume) { take(here, each, each.count * crafts); }
        }
        if (!rule.becomes.isEmpty()) {
            int max = rule.becomes.getMaxStackSize();
            for (int left = rule.becomes.getCount() * crafts; left > 0; left -= max) { spill(trigger, ItemHandlerHelper.copyStackWithSize(rule.becomes, Math.min(left, max)), false); }
        }
        if (rule.block != null) { world.setBlockState(pos, rule.block, 3); }
        else if (rule.fluidConsume) { world.setBlockToAir(pos); }
    }

    private static int have(List<EntityItem> here, Input input) {
        int total = 0;
        for (EntityItem each : here) {
            if (input.matches(each.getItem())) { total += each.getItem().getCount(); }
        }
        return total;
    }

    private static void take(List<EntityItem> here, Input input, int amount) {
        int left = amount;
        for (EntityItem each : here) {
            if (left <= 0) { return; }
            ItemStack held = each.getItem();
            if (each.isDead || !input.matches(held)) { continue; }
            int used = Math.min(left, held.getCount());
            left -= used;
            ItemStack rest = held.copy();
            rest.shrink(used);
            if (rest.isEmpty()) { each.setDead(); }
            else { each.setItem(rest); }
        }
    }

    @Nullable private static Conversion first(List<Conversion> rules, ItemStack stack, @Nullable Fluid fluid) {
        for (Conversion rule : rules) {
            if (rule.matches(stack, fluid)) { return rule; }
        }
        return null;
    }

    public static void convert(EntityItem entity, ItemStack input, ItemStack becomes, boolean fireproof) {
        int max = becomes.getMaxStackSize();
        int total = input.getCount() * becomes.getCount();
        entity.setItem(ItemHandlerHelper.copyStackWithSize(becomes, Math.min(total, max)));
        for (int left = total - max; left > 0; left -= max) { spill(entity, ItemHandlerHelper.copyStackWithSize(becomes, Math.min(left, max)), fireproof); }
    }

    private static void spill(EntityItem from, ItemStack stack, boolean fireproof) {
        EntityItem extra = new EntityItem(from.world, from.posX, from.posY, from.posZ, stack);
        extra.setDefaultPickupDelay();
        extra.isImmuneToFire = fireproof;
        from.world.spawnEntity(extra);
    }

    public static List<ViewerRecipe> viewedInFluid() { return viewed(IN_FLUID); }

    public static List<ViewerRecipe> viewedBurn() { return viewed(BURN); }

    private static List<ViewerRecipe> viewed(Map<Item, List<Conversion>> rules) {
        load();
        List<Conversion> seen = new ArrayList<>();
        List<ViewerRecipe> views = new ArrayList<>();
        for (List<Conversion> each : rules.values()) {
            for (Conversion rule : each) {
                if (seen.contains(rule)) { continue; }
                seen.add(rule);
                ViewerRecipe view = new ViewerRecipe();
                if (rule.inputs == null) { view.input(rule.input); }
                else {
                    for (Input in : rule.inputs) { view.input(ItemHandlerHelper.copyStackWithSize(in.stack, in.count)); }
                }
                view.catalystFluid = rule.fluid;
                view.output(rule.becomes);
                if (rule.block != null) { view.outputBlock(rule.block, FluidTouch.fluidOf(rule.block.getBlock())); }
                view.ticks = rule.ticks;
                view.conditional = rule.gate != null;
                if (!view.empty()) { views.add(view); }
            }
        }
        return views;
    }

    private static int count(Map<Item, List<Conversion>> rules) { return (int) rules.values().stream().flatMap(List::stream).distinct().count(); }
}
