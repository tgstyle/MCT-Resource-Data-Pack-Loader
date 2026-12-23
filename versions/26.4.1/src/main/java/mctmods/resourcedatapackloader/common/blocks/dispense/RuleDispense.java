package mctmods.resourcedatapackloader.common.blocks.dispense;

import mctmods.resourcedatapackloader.common.blocks.DispenseAction;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;

@NullMarked public record RuleDispense(DispenseAction action) implements DispenseBehavior {
    @Override public DispenseResult execute(BlockSource source, ItemStack dispensed) { return DispenseResult.success(action.dispense(source, dispensed)); }

    @Override public MapCodec<RuleDispense> codec() { return MapCodec.unit(this); }

    @Override public void playSuccessSound(BlockSource source) {}

    @Override public void playAnimation(BlockSource source, Direction direction) {}
}
