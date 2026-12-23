package mctmods.resourcedatapackloader.common.blocks;

import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface public interface DispenseAction {
    ItemStack dispense(BlockSource source, ItemStack stack);
}
