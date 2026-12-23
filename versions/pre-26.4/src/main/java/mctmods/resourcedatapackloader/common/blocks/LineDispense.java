package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.fireworks.ContentFireworks;
import mctmods.resourcedatapackloader.common.fireworks.FireworkRockets;
import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.UnaryOperator;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.core.dispenser.EquipmentDispenseItemBehavior;
import net.minecraft.core.dispenser.SpawnEggItemBehavior;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.DispenseFluidContainer;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public final class LineDispense {
    private static final Map<Item, DispenseItemBehavior> PREVIOUS = new LinkedHashMap<>();

    private LineDispense() {}

    public static void restore() {
        for (Map.Entry<Item, DispenseItemBehavior> was : PREVIOUS.entrySet()) {
            if (was.getValue() == null) { DispenserBlock.DISPENSER_REGISTRY.remove(was.getKey()); }
            else { DispenserBlock.DISPENSER_REGISTRY.put(was.getKey(), was.getValue()); }
        }
        PREVIOUS.clear();
    }

    public static DispenseAction action(DispenseSpec spec) { return behavior(spec)::dispense; }

    public static void install(Item item, UnaryOperator<DispenseAction> over) {
        DispenseItemBehavior was = DispenserBlock.DISPENSER_REGISTRY.getOrDefault(item, null);
        PREVIOUS.put(item, was);
        DispenseAction earlier = was != null ? was::dispense : (source, stack) -> unregistered(stack).dispense(source, stack);
        DispenserBlock.registerBehavior(item, over.apply(earlier)::dispense);
    }

    private static DispenseItemBehavior unregistered(ItemStack stack) {
        if (stack.has(DataComponents.EQUIPPABLE)) { return EquipmentDispenseItemBehavior.INSTANCE; }
        if (stack.getItem() instanceof SpawnEggItem && stack.has(DataComponents.ENTITY_DATA)) { return SpawnEggItemBehavior.INSTANCE; }
        return new DefaultDispenseItemBehavior();
    }

    public static void launch(Item item) { DispenserBlock.registerBehavior(item, new Launch(item)); }

    public static void container(Item item) { DispenserBlock.registerBehavior(item, DispenseFluidContainer.getInstance()); }

    private static DispenseItemBehavior behavior(DispenseSpec spec) {
        return switch (spec.action()) {
            case "place" -> new Place(spec.state());
            case "shoot" -> new Shoot(spec.entity(), spec.speed(), spec.inaccuracy());
            case "fluid" -> new Fluid();
            case "none" -> new Nothing();
            default -> new DefaultDispenseItemBehavior();
        };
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

    private static final class Launch extends DefaultDispenseItemBehavior {
        private final Item item;

        Launch(Item item) {
            this.item = item;
        }

        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            FireworkDef def = ContentFireworks.dispensing().get(item);
            if (def == null) { return super.execute(source, stack); }
            FireworkRockets.dispense(source.level(), source.pos(), facing(source), FireworkRockets.stack(stack, def), def.burstMode());
            stack.shrink(1);
            return stack;
        }

        @Override protected void playSound(@Nonnull BlockSource source) {}
    }
}
