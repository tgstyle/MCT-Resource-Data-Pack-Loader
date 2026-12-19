package mctmods.resourcedatapackloader.common.fireworks;

import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import org.jspecify.annotations.NullMarked;

@NullMarked public record LaunchDispense(Item item) implements DispenseBehavior {
    public static final MapCodec<LaunchDispense> MAP_CODEC = BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").xmap(LaunchDispense::new, LaunchDispense::item);

    @Override public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        FireworkDef def = ContentFireworks.dispensing().get(item);
        if (def == null) { return DispenseResult.failure(); }
        Direction facing = source.state().getValue(DispenserBlock.FACING);
        FireworkRockets.dispense(source.level(), source.pos(), facing, FireworkRockets.stack(dispensed, def), def.burstMode());
        dispensed.shrink(1);
        return DispenseResult.success(dispensed);
    }

    @Override public void playSuccessSound(BlockSource source) {}

    @Override public MapCodec<LaunchDispense> codec() { return MAP_CODEC; }
}
