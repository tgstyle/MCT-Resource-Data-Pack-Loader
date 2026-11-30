package mctmods.resourcedatapackloader.common.fireworks;

import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;

import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

public final class FireworkDispensing {
    private FireworkDispensing() {}

    public static void register() {
        for (Map.Entry<Item, FireworkDef> entry : ContentFireworks.dispensing().entrySet()) {
            DispenserBlock.registerBehavior(entry.getKey(), new Launch(entry.getValue()));
        }
    }

    private static final class Launch extends DefaultDispenseItemBehavior {
        private final FireworkDef def;

        Launch(FireworkDef def) {
            this.def = def;
        }

        @Override @Nonnull protected ItemStack execute(@Nonnull BlockSource source, @Nonnull ItemStack stack) {
            Direction facing = source.getBlockState().getValue(DispenserBlock.FACING);
            FireworkRockets.dispense(source.getLevel(), source.getPos(), facing, FireworkRockets.stack(stack, def), def.burstMode());
            stack.shrink(1);
            return stack;
        }

        @Override protected void playSound(@Nonnull BlockSource source) {}
    }
}
