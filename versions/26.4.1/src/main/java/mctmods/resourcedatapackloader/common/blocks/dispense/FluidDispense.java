package mctmods.resourcedatapackloader.common.blocks.dispense;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import org.jspecify.annotations.NullMarked;

@NullMarked public final class FluidDispense implements DispenseBehavior {
    public static final FluidDispense INSTANCE = new FluidDispense();
    public static final MapCodec<FluidDispense> MAP_CODEC = MapCodec.unit(INSTANCE);

    private FluidDispense() {}

    @Override public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        Level level = source.level();
        BlockPos at = DispenseFront.pos(source);
        if (DispenseFront.occupied(level, at)) { return DispenseResult.failure(); }
        ItemStacksResourceHandler holder = new ItemStacksResourceHandler(2);
        holder.set(0, ItemResource.of(dispensed), dispensed.getCount());
        ResourceHandler<FluidResource> fluids = ItemAccess.forHandlerIndex(holder, 0).oneByOne().getCapability(Capabilities.Fluid.ITEM);
        if (fluids == null || FluidUtil.tryPlaceFluid(fluids, null, level, at, false, null).isEmpty()) { return DispenseResult.failure(); }
        ItemStack kept = ItemUtil.getStack(holder, 0);
        kept.grow(1);
        return DispenseBehavior.consumeWithRemainder(source, kept, ItemUtil.getStack(holder, 1));
    }

    @Override public MapCodec<FluidDispense> codec() { return MAP_CODEC; }
}
