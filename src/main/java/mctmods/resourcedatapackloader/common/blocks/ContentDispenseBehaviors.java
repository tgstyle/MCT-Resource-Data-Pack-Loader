package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentDispenseBehaviors {
    private static final String KIND = "dispenser behaviors file";
    private static final List<String> KEYS = keys();
    private static final List<String> ACTIONS = List.of("drop", "place", "shoot", "fluid", "none");
    private static final Map<Item, DispenseItemBehavior> PREVIOUS = new LinkedHashMap<>();
    private static final Map<Item, List<Rule>> CHOSEN = new LinkedHashMap<>();
    private static final Object FAILED = new Object();

    private ContentDispenseBehaviors() {}

    private static List<String> keys() {
        List<String> keys = new ArrayList<>(List.of("item", "action", "requires", "block", "entity", "speed", "inaccuracy", "when", "food"));
        keys.addAll(ScriptRef.KEYS);
        return List.copyOf(keys);
    }

    public static void load() {
        for (Map.Entry<Item, DispenseItemBehavior> was : PREVIOUS.entrySet()) {
            if (was.getValue() == null) { DispenserBlock.DISPENSER_REGISTRY.remove(was.getKey()); }
            else { DispenserBlock.DISPENSER_REGISTRY.put(was.getKey(), was.getValue()); }
        }
        PREVIOUS.clear();
        CHOSEN.clear();
        Json.eachEntry(PackManager.DISPENSER_BEHAVIORS, KIND, ContentDispenseBehaviors::entry);
        for (Map.Entry<Item, List<Rule>> chosen : CHOSEN.entrySet()) { install(chosen.getKey(), List.copyOf(chosen.getValue())); }
        if (!CHOSEN.isEmpty()) { Summary.info("content.dispensebehaviors", "Loaded " + CHOSEN.size() + " dispenser behavior(s)"); }
    }

    private static void install(Item item, List<Rule> rules) {
        DispenseItemBehavior was = DispenserBlock.DISPENSER_REGISTRY.getOrDefault(item, null);
        PREVIOUS.put(item, was);
        DispenseItemBehavior earlier = was == null ? new DefaultDispenseItemBehavior() : was;
        DispenserBlock.registerBehavior(item, (source, stack) -> dispense(rules, earlier, source, stack));
    }

    private static ItemStack dispense(List<Rule> rules, DispenseItemBehavior earlier, BlockSource source, ItemStack stack) {
        ServerLevel level = source.getLevel();
        for (Rule rule : rules) {
            if (!rule.held().test(stack) || rule.when() != null && rule.when().failsAt(level, source.getPos())) { continue; }
            if (rule.script() != null) {
                Object result = ScriptEngine.result(rule.script(), bindings(source, stack), FAILED);
                if (result == FAILED || Context.toBoolean(result)) { return stack; }
            }
            if (rule.action() != null) { return rule.action().dispense(source, stack); }
        }
        return earlier.dispense(source, stack);
    }

    private static Map<String, Object> bindings(BlockSource source, ItemStack stack) {
        Map<String, Object> values = ScriptEvents.bind(source.getLevel(), null);
        values.put("world", source.getLevel());
        values.put(ScriptEvents.POS, source.getPos());
        values.put("facing", facing(source).getName());
        values.put("stack", stack);
        return values;
    }

    private static void entry(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String action = Json.text(json, "action", "");
        ScriptRef script = ScriptRef.read(key, json);
        if (!(action.isEmpty() && script != null) && !ACTIONS.contains(action)) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} has an unknown action '{}', skipping the entry", key, action);
            return;
        }
        Map<Item, Predicate<ItemStack>> held = new LinkedHashMap<>();
        boolean food = Json.getBoolean(json, "food", false);
        for (String text : itemTexts(json)) { held(key, text, food, held); }
        if (held.isEmpty()) { return; }
        DispenseItemBehavior behavior = null;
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
        if (json.has("item") && json.get("item").isJsonArray()) { return Json.texts(json.getAsJsonArray("item"), "item"); }
        return List.of(Json.text(json, "item", ""));
    }

    private static void held(ResourceLocation key, String text, boolean food, Map<Item, Predicate<ItemStack>> into) {
        int brace = text.indexOf('{');
        ItemStack wanted = brace < 0 ? ItemStack.EMPTY : ContentStacks.parse(key, text, 1);
        if (brace >= 0 && wanted.isEmpty()) { return; }
        ItemMatch match = ItemMatch.parseFood(key, brace < 0 ? text : text.substring(0, brace).trim(), food);
        if (match == null || ItemMatch.ANY.equals(text.trim())) { return; }
        Predicate<ItemStack> test = wanted.isEmpty() ? match::matches : stack -> match.matches(stack) && ContentStacks.matches(stack, wanted);
        for (ItemStack each : match.stacks()) {
            if (!each.isEmpty()) { into.merge(each.getItem(), test, Predicate::or); }
        }
    }

    private static Predicate<ItemStack> any(Collection<Predicate<ItemStack>> tests) {
        Predicate<ItemStack> all = stack -> false;
        for (Predicate<ItemStack> each : tests) { all = all.or(each); }
        return all;
    }

    @Nullable private static DispenseItemBehavior behavior(ResourceLocation key, JsonObject json, String action, Item item) {
        return switch (action) {
            case "place" -> place(key, json, item);
            case "shoot" -> shoot(key, json);
            case "fluid" -> new Fluid();
            case "none" -> new Nothing();
            default -> new DefaultDispenseItemBehavior();
        };
    }

    @Nullable private static DispenseItemBehavior place(ResourceLocation key, JsonObject json, Item item) {
        String named = Json.text(json, "block", "");
        if (named.isEmpty()) {
            if (item instanceof BlockItem) { return new Place(null); }
            ContentLog.LOGGER.error("Dispenser behaviors file {} places {}, which is not a block item and names no block, skipping the entry", key, ContentStacks.id(item));
            return null;
        }
        BlockState state = ContentStates.parse(named, key);
        return state == null ? null : new Place(state);
    }

    @Nullable private static DispenseItemBehavior shoot(ResourceLocation key, JsonObject json) {
        String named = Json.text(json, "entity", "");
        if (named.isEmpty()) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} shoots without an entity, skipping the entry", key);
            return null;
        }
        ResourceLocation id = ResourceLocation.tryParse(named);
        EntityType<?> type = Registered.find(ForgeRegistries.ENTITY_TYPES, id);
        if (type == null) {
            ContentLog.LOGGER.error("Unknown entity {} in {}, skipping the entry", named, key);
            return null;
        }
        return new Shoot(type, Json.getFloat(json, "speed", 1.1F), Json.getFloat(json, "inaccuracy", 6.0F));
    }

    private static Direction facing(BlockSource source) { return source.getBlockState().getValue(DispenserBlock.FACING); }

    private static void click(Level level, BlockPos pos) { level.levelEvent(1001, pos, 0); }

    private static boolean occupied(Level level, BlockPos pos) { return !level.getBlockState(pos).canBeReplaced(); }

    private static final class Place extends DefaultDispenseItemBehavior {
        @Nullable private final BlockState state;

        Place(@Nullable BlockState state) {
            this.state = state;
        }

        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            Level level = source.getLevel();
            BlockPos at = source.getPos().relative(facing(source));
            if (occupied(level, at)) { return super.execute(source, stack); }
            BlockState placed = state == null ? ((BlockItem) stack.getItem()).getBlock().defaultBlockState() : state;
            level.setBlockAndUpdate(at, placed);
            stack.shrink(1);
            return stack;
        }
    }

    private static final class Shoot extends DefaultDispenseItemBehavior {
        private final EntityType<?> type;
        private final float speed;
        private final float inaccuracy;

        Shoot(EntityType<?> type, float speed, float inaccuracy) {
            this.type = type;
            this.speed = speed;
            this.inaccuracy = inaccuracy;
        }

        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            Level level = source.getLevel();
            Direction facing = facing(source);
            Position at = DispenserBlock.getDispensePosition(source);
            Entity made = type.create(level);
            if (made == null) { return super.execute(source, stack); }
            made.moveTo(at.x(), at.y(), at.z(), 0.0F, 0.0F);
            float x = facing.getStepX();
            float y = facing.getStepY() + 0.1F;
            float z = facing.getStepZ();
            if (made instanceof Projectile projectile) { projectile.shoot(x, y, z, speed, inaccuracy); }
            else {
                double length = Math.sqrt(x * x + y * y + z * z);
                double spread = 0.0075D * inaccuracy;
                made.setDeltaMovement((x / length + level.random.nextGaussian() * spread) * speed, (y / length + level.random.nextGaussian() * spread) * speed, (z / length + level.random.nextGaussian() * spread) * speed);
            }
            level.addFreshEntity(made);
            stack.shrink(1);
            return stack;
        }
    }

    private static final class Fluid extends DefaultDispenseItemBehavior {
        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            Level level = source.getLevel();
            BlockPos at = source.getPos().relative(facing(source));
            FluidStack held = FluidUtil.getFluidContained(stack).orElse(FluidStack.EMPTY);
            if (held.isEmpty() || occupied(level, at)) { return super.execute(source, stack); }
            FluidActionResult result = FluidUtil.tryPlaceFluid(null, level, InteractionHand.MAIN_HAND, at, stack, held);
            if (!result.isSuccess()) { return super.execute(source, stack); }
            ItemStack emptied = result.getResult();
            stack.shrink(1);
            if (emptied.isEmpty()) { return stack; }
            if (stack.isEmpty()) { return emptied; }
            if (source.<DispenserBlockEntity>getEntity().addItem(emptied) < 0) { super.execute(source, emptied); }
            return stack;
        }
    }

    private static final class Nothing extends DefaultDispenseItemBehavior {
        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) { return stack; }

        @Override protected void playSound(@Nonnull BlockSource source) { click(source.getLevel(), source.getPos()); }

        @Override protected void playAnimation(@Nonnull BlockSource source, @Nonnull Direction direction) {}
    }

    private record Rule(Predicate<ItemStack> held, @Nullable CardWhen when, @Nullable DispenseItemBehavior action, @Nullable ScriptRef script) {}
}
