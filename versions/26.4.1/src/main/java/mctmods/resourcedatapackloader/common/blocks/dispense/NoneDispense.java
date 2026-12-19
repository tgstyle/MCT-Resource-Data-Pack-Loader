package mctmods.resourcedatapackloader.common.blocks.dispense;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;

@NullMarked public final class NoneDispense implements DispenseBehavior {
    public static final NoneDispense INSTANCE = new NoneDispense();
    public static final MapCodec<NoneDispense> MAP_CODEC = MapCodec.unit(INSTANCE);

    private NoneDispense() {}

    @Override public DispenseResult execute(BlockSource source, ItemStack dispensed) { return DispenseResult.stoppingFailure(); }

    @Override public void playAnimation(BlockSource source, Direction direction) {}

    @Override public MapCodec<NoneDispense> codec() { return MAP_CODEC; }
}
