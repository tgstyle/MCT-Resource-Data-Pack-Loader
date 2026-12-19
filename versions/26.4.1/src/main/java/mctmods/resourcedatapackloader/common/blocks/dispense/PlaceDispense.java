package mctmods.resourcedatapackloader.common.blocks.dispense;

import com.mojang.serialization.MapCodec;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NullMarked;

@NullMarked public record PlaceDispense(Optional<BlockState> state) implements DispenseBehavior {
    public static final MapCodec<PlaceDispense> MAP_CODEC = BlockState.CODEC.optionalFieldOf("state").xmap(PlaceDispense::new, PlaceDispense::state);

    @Override public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        Level level = source.level();
        BlockPos at = DispenseFront.pos(source);
        if (DispenseFront.occupied(level, at)) { return DispenseResult.failure(); }
        BlockState placed = state.orElseGet(() -> ((BlockItem) dispensed.getItem()).getBlock().defaultBlockState());
        level.setBlockAndUpdate(at, placed);
        dispensed.shrink(1);
        return DispenseResult.success(dispensed);
    }

    @Override public MapCodec<PlaceDispense> codec() { return MAP_CODEC; }
}
