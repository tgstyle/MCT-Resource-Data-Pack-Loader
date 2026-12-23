package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.entity.Spawns;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.items.ItemHandlerHelper;

public final class ContentDispenseBehaviors {
    private static final String KIND = "dispenser behaviors file";
    private static final List<String> KEYS = keys();
    private static final List<String> ACTIONS = Collections.unmodifiableList(Arrays.asList("drop", "place", "shoot", "fluid", "none"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, IBehaviorDispenseItem> PREVIOUS = new LinkedHashMap<>();
    private static final Map<Item, List<Rule>> CHOSEN = new LinkedHashMap<>();
    private static final Object FAILED = new Object();

    private ContentDispenseBehaviors() {}

    private static List<String> keys() {
        List<String> keys = new ArrayList<>(Arrays.asList("item", "action", "requires", "block", "entity", "speed", "inaccuracy", "when", "food"));
        keys.addAll(ScriptRef.KEYS);
        return Collections.unmodifiableList(keys);
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        for (Map.Entry<Item, IBehaviorDispenseItem> was : PREVIOUS.entrySet()) { BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(was.getKey(), was.getValue()); }
        CHOSEN.clear();
        Json.eachEntry(PackManager.DISPENSER_BEHAVIORS, KIND, ContentDispenseBehaviors::entry);
        for (Map.Entry<Item, List<Rule>> chosen : CHOSEN.entrySet()) {
            PREVIOUS.putIfAbsent(chosen.getKey(), BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(chosen.getKey()));
            BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(chosen.getKey(), new Dispatch(chosen.getValue(), PREVIOUS.get(chosen.getKey())));
        }
        Summary.loaded("content.dispensebehaviors", CHOSEN.size(), "dispenser behavior(s)");
    }

    @SubscribeEvent public static void onWorldLoad(WorldEvent.Load event) { load(); }

    private static void entry(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String action = Json.getString(json, "action", "").trim();
        ScriptRef script = ScriptRef.read(key, json);
        if (!(action.isEmpty() && script != null) && !ACTIONS.contains(action)) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} has an unknown action '{}', skipping the entry", key, action);
            return;
        }
        Map<Item, Predicate<ItemStack>> held = new LinkedHashMap<>();
        boolean food = Json.getBoolean(json, "food", false);
        for (String text : itemTexts(json)) { held(key, text, food, held); }
        if (held.isEmpty()) { return; }
        IBehaviorDispenseItem behavior = null;
        if (!action.isEmpty()) {
            for (Item item : held.keySet()) {
                behavior = behavior(key, json, action, item);
                if (behavior == null) { return; }
            }
        }
        CardWhen when = json.has("when") ? CardParser.when(Json.getJsonObject(json, "when"), key, KIND) : null;
        Rule rule = new Rule(any(held.values()), when, behavior, script);
        for (Item item : held.keySet()) { CHOSEN.computeIfAbsent(item, ignored -> new ArrayList<>()).add(0, rule); }
    }

    private static List<String> itemTexts(JsonObject json) {
        if (!json.has("item")) { return Collections.singletonList(""); }
        if (json.get("item").isJsonArray()) { return Json.texts(json.getAsJsonArray("item"), "item"); }
        return Collections.singletonList(Json.getString(json, "item", "").trim());
    }

    private static void held(ResourceLocation key, String text, boolean food, Map<Item, Predicate<ItemStack>> into) {
        String name = text.indexOf('{') < 0 ? text : text.substring(0, text.indexOf('{'));
        ItemMatch match = ItemMatch.parseFood(key, text, food);
        if (match == null || ItemMatch.ANY.equals(text.trim())) { return; }
        boolean whole = !food && IdNames.tag(text) == null && name.split(":").length < 3;
        for (ItemStack each : match.stacks()) {
            if (each.isEmpty()) { continue; }
            Item item = each.getItem();
            Predicate<ItemStack> test = whole ? stack -> stack.getItem() == item : match::matches;
            into.merge(item, test, Predicate::or);
        }
    }

    private static Predicate<ItemStack> any(Collection<Predicate<ItemStack>> tests) {
        Predicate<ItemStack> all = stack -> false;
        for (Predicate<ItemStack> each : tests) { all = all.or(each); }
        return all;
    }

    @Nullable private static IBehaviorDispenseItem behavior(ResourceLocation key, JsonObject json, String action, Item item) {
        switch (action) {
            case "place": return place(key, json, item);
            case "shoot": return shoot(key, json);
            case "fluid": return new Fluid();
            case "none": return new Nothing();
            default: return new BehaviorDefaultDispenseItem();
        }
    }

    @Nullable private static IBehaviorDispenseItem place(ResourceLocation key, JsonObject json, Item item) {
        String named = Json.getString(json, "block", "").trim();
        if (named.isEmpty()) {
            if (item instanceof ItemBlock) { return new Place(null); }
            ContentLog.LOGGER.error("Dispenser behaviors file {} places {}, which is not a block item and names no block, skipping the entry", key, item.getRegistryName());
            return null;
        }
        IBlockState state = ContentStates.parse(named, key);
        return state == null ? null : new Place(state);
    }

    @Nullable private static IBehaviorDispenseItem shoot(ResourceLocation key, JsonObject json) {
        String named = Json.getString(json, "entity", "").trim();
        if (named.isEmpty()) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} shoots without an entity, skipping the entry", key);
            return null;
        }
        ResourceLocation id = new ResourceLocation(named);
        if (!EntityList.isRegistered(id)) {
            ContentLog.LOGGER.error("Unknown entity {} in {}, skipping the entry", id, key);
            return null;
        }
        return new Shoot(id, Json.getFloat(json, "speed", 1.1F), Json.getFloat(json, "inaccuracy", 6.0F));
    }

    private static EnumFacing facing(IBlockSource source) { return source.getBlockState().getValue(BlockDispenser.FACING); }

    private static boolean occupied(World world, BlockPos pos) { return !world.getBlockState(pos).getBlock().isReplaceable(world, pos); }

    private static final class Rule {
        private final Predicate<ItemStack> held;
        @Nullable private final CardWhen when;
        @Nullable private final IBehaviorDispenseItem action;
        @Nullable private final ScriptRef script;

        Rule(Predicate<ItemStack> held, @Nullable CardWhen when, @Nullable IBehaviorDispenseItem action, @Nullable ScriptRef script) {
            this.held = held;
            this.when = when;
            this.action = action;
            this.script = script;
        }
    }

    private static final class Dispatch implements IBehaviorDispenseItem {
        private final List<Rule> rules;
        private final IBehaviorDispenseItem previous;

        Dispatch(List<Rule> rules, IBehaviorDispenseItem previous) {
            this.rules = rules;
            this.previous = previous;
        }

        @Override @Nonnull public ItemStack dispense(@Nonnull IBlockSource source, @Nonnull ItemStack stack) {
            World world = source.getWorld();
            for (Rule rule : rules) {
                if (!rule.held.test(stack) || rule.when != null && rule.when.failsAt(world, source.getBlockPos())) { continue; }
                if (rule.script != null && world instanceof WorldServer) {
                    Object result = ScriptEngine.result(rule.script, bindings((WorldServer) world, source, stack), FAILED);
                    if (result == FAILED || Context.toBoolean(result)) { return stack; }
                }
                if (rule.action != null) { return rule.action.dispense(source, stack); }
            }
            return previous.dispense(source, stack);
        }

        private static Map<String, Object> bindings(WorldServer world, IBlockSource source, ItemStack stack) {
            Map<String, Object> values = ScriptEvents.bind(world, null);
            values.put("world", world);
            values.put(ScriptEvents.POS, source.getBlockPos());
            values.put("facing", facing(source).getName());
            values.put("stack", stack);
            return values;
        }
    }

    private static final class Place extends BehaviorDefaultDispenseItem {
        @Nullable private final IBlockState state;

        Place(@Nullable IBlockState state) {
            this.state = state;
        }

        @Override @Nonnull protected ItemStack dispenseStack(@Nonnull IBlockSource source, @Nonnull ItemStack stack) {
            World world = source.getWorld();
            BlockPos at = source.getBlockPos().offset(facing(source));
            if (occupied(world, at)) { return super.dispenseStack(source, stack); }
            IBlockState placed = state;
            if (placed == null) {
                ItemBlock block = (ItemBlock) stack.getItem();
                placed = ContentStates.of(block.getBlock(), block.getMetadata(stack.getMetadata()));
            }
            world.setBlockState(at, placed);
            stack.shrink(1);
            return stack;
        }
    }

    private static final class Shoot extends BehaviorDefaultDispenseItem {
        private final ResourceLocation entity;
        private final float speed;
        private final float inaccuracy;

        Shoot(ResourceLocation entity, float speed, float inaccuracy) {
            this.entity = entity;
            this.speed = speed;
            this.inaccuracy = inaccuracy;
        }

        @Override @Nonnull protected ItemStack dispenseStack(@Nonnull IBlockSource source, @Nonnull ItemStack stack) {
            World world = source.getWorld();
            EnumFacing facing = facing(source);
            IPosition at = BlockDispenser.getDispensePosition(source);
            Entity made = Spawns.placed(world, entity, at.getX(), at.getY(), at.getZ(), 0.0F, 0.0F, false);
            if (made == null) { return super.dispenseStack(source, stack); }
            float x = facing.getXOffset();
            float y = facing.getYOffset() + 0.1F;
            float z = facing.getZOffset();
            if (made instanceof IProjectile) { ((IProjectile) made).shoot(x, y, z, speed, inaccuracy); }
            else {
                double length = Math.sqrt(x * x + y * y + z * z);
                double spread = 0.0075D * inaccuracy;
                made.motionX = (x / length + world.rand.nextGaussian() * spread) * speed;
                made.motionY = (y / length + world.rand.nextGaussian() * spread) * speed;
                made.motionZ = (z / length + world.rand.nextGaussian() * spread) * speed;
            }
            world.spawnEntity(made);
            stack.shrink(1);
            return stack;
        }
    }

    private static final class Fluid extends BehaviorDefaultDispenseItem {
        @Override @Nonnull protected ItemStack dispenseStack(@Nonnull IBlockSource source, @Nonnull ItemStack stack) {
            World world = source.getWorld();
            BlockPos at = source.getBlockPos().offset(facing(source));
            FluidStack held = FluidUtil.getFluidContained(stack);
            if (held == null || held.amount <= 0 || occupied(world, at)) { return super.dispenseStack(source, stack); }
            FluidActionResult result = FluidUtil.tryPlaceFluid(null, world, at, ItemHandlerHelper.copyStackWithSize(stack, 1), held);
            if (!result.isSuccess()) { return super.dispenseStack(source, stack); }
            ItemStack emptied = result.getResult();
            stack.shrink(1);
            if (stack.isEmpty()) { return emptied; }
            TileEntityDispenser dispenser = source.getBlockTileEntity();
            if (!emptied.isEmpty() && dispenser.addItemStack(emptied) < 0) { super.dispenseStack(source, emptied); }
            return stack;
        }
    }

    private static final class Nothing extends BehaviorDefaultDispenseItem {
        @Override @Nonnull protected ItemStack dispenseStack(@Nonnull IBlockSource source, @Nonnull ItemStack stack) { return stack; }

        @Override protected void playDispenseSound(@Nonnull IBlockSource source) { source.getWorld().playEvent(1001, source.getBlockPos(), 0); }

        @Override protected void spawnDispenseParticles(@Nonnull IBlockSource source, @Nonnull EnumFacing facing) {}
    }
}
