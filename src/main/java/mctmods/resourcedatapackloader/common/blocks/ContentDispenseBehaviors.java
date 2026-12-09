package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public final class ContentDispenseBehaviors {
    private static final String KIND = "dispenser behaviors file";
    private static final List<String> KEYS = List.of("item", "action", "requires", "block", "entity", "speed", "inaccuracy");
    private static final List<String> ACTIONS = List.of("drop", "place", "shoot", "fluid", "none");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, DispenseItemBehavior> PREVIOUS = new LinkedHashMap<>();
    private static final Map<Item, DispenseItemBehavior> CHOSEN = new LinkedHashMap<>();

    private ContentDispenseBehaviors() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        for (Map.Entry<Item, DispenseItemBehavior> was : PREVIOUS.entrySet()) {
            if (was.getValue() == null) { DispenserBlock.DISPENSER_REGISTRY.remove(was.getKey()); }
            else { DispenserBlock.DISPENSER_REGISTRY.put(was.getKey(), was.getValue()); }
        }
        CHOSEN.clear();
        Json.eachEntry(PackManager.DISPENSER_BEHAVIORS, KIND, ContentDispenseBehaviors::entry);
        for (Map.Entry<Item, DispenseItemBehavior> chosen : CHOSEN.entrySet()) {
            Item item = chosen.getKey();
            PREVIOUS.putIfAbsent(item, DispenserBlock.DISPENSER_REGISTRY.getOrDefault(item, null));
            DispenserBlock.registerBehavior(item, chosen.getValue());
        }
        if (!CHOSEN.isEmpty()) { Summary.info("content.dispensebehaviors", "Loaded " + CHOSEN.size() + " dispenser behavior(s)"); }
    }

    private static void entry(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String action = Json.text(json, "action", "");
        if (!ACTIONS.contains(action)) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} has an unknown action '{}', skipping the entry", key, action);
            return;
        }
        ItemStack stack = ContentStacks.parse(key, Json.text(json, "item", ""), 1);
        if (stack.isEmpty()) { return; }
        DispenseItemBehavior behavior = behavior(key, json, action, stack.getItem());
        if (behavior != null) { CHOSEN.put(stack.getItem(), behavior); }
    }

    @Nullable private static DispenseItemBehavior behavior(Identifier key, JsonObject json, String action, Item item) {
        return switch (action) {
            case "place" -> place(key, json, item);
            case "shoot" -> shoot(key, json);
            case "fluid" -> new Fluid();
            case "none" -> new Nothing();
            default -> new DefaultDispenseItemBehavior();
        };
    }

    @Nullable private static DispenseItemBehavior place(Identifier key, JsonObject json, Item item) {
        String named = Json.text(json, "block", "");
        if (named.isEmpty()) {
            if (item instanceof BlockItem) { return new Place(null); }
            ContentLog.LOGGER.error("Dispenser behaviors file {} places {}, which is not a block item and names no block, skipping the entry", key, BuiltInRegistries.ITEM.getKey(item));
            return null;
        }
        BlockState state = ContentStates.parse(named, key);
        return state == null ? null : new Place(state);
    }

    @Nullable private static DispenseItemBehavior shoot(Identifier key, JsonObject json) {
        String named = Json.text(json, "entity", "");
        if (named.isEmpty()) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} shoots without an entity, skipping the entry", key);
            return null;
        }
        Identifier id = Identifier.tryParse(named);
        EntityType<?> type = id == null ? null : BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null);
        if (type == null) {
            ContentLog.LOGGER.error("Unknown entity {} in {}, skipping the entry", named, key);
            return null;
        }
        return new Shoot(type, Json.getFloat(json, "speed", 1.1F), Json.getFloat(json, "inaccuracy", 6.0F));
    }

    private static Direction facing(BlockSource source) { return source.state().getValue(DispenserBlock.FACING); }

    private static void click(Level level, BlockPos pos) { level.levelEvent(1001, pos, 0); }

    private static boolean occupied(Level level, BlockPos pos) { return !level.getBlockState(pos).canBeReplaced(); }

    private static final class Place extends DefaultDispenseItemBehavior {
        @Nullable private final BlockState state;

        Place(@Nullable BlockState state) {
            this.state = state;
        }

        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            Level level = source.level();
            BlockPos at = source.pos().relative(facing(source));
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
            Level level = source.level();
            Direction facing = facing(source);
            Position at = DispenserBlock.getDispensePosition(source);
            Entity made = type.create(level, EntitySpawnReason.DISPENSER);
            if (made == null) { return super.execute(source, stack); }
            made.snapTo(at.x(), at.y(), at.z(), 0.0F, 0.0F);
            float x = facing.getStepX();
            float y = facing.getStepY() + 0.1F;
            float z = facing.getStepZ();
            if (made instanceof Projectile projectile) { projectile.shoot(x, y, z, speed, inaccuracy); }
            else {
                double length = Math.sqrt(x * x + y * y + z * z);
                double spread = 0.0075D * inaccuracy;
                made.setDeltaMovement((x / length + level.getRandom().nextGaussian() * spread) * speed, (y / length + level.getRandom().nextGaussian() * spread) * speed, (z / length + level.getRandom().nextGaussian() * spread) * speed);
            }
            level.addFreshEntity(made);
            stack.shrink(1);
            return stack;
        }
    }

    private static final class Fluid extends DefaultDispenseItemBehavior {
        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            Level level = source.level();
            BlockPos at = source.pos().relative(facing(source));
            if (occupied(level, at)) { return super.execute(source, stack); }
            ItemStacksResourceHandler holder = new ItemStacksResourceHandler(2);
            holder.set(0, ItemResource.of(stack), stack.getCount());
            ResourceHandler<FluidResource> fluids = ItemAccess.forHandlerIndex(holder, 0).oneByOne().getCapability(Capabilities.Fluid.ITEM);
            if (fluids == null || FluidUtil.tryPlaceFluid(fluids, null, level, at, false, null).isEmpty()) { return super.execute(source, stack); }
            ItemStack kept = ItemUtil.getStack(holder, 0);
            kept.grow(1);
            return consumeWithRemainder(source, kept, ItemUtil.getStack(holder, 1));
        }
    }

    private static final class Nothing extends DefaultDispenseItemBehavior {
        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) { return stack; }

        @Override protected void playSound(@Nonnull BlockSource source) { click(source.level(), source.pos()); }

        @Override protected void playAnimation(@Nonnull BlockSource source, @Nonnull Direction direction) {}
    }
}
