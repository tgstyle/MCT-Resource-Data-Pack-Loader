package mctmods.resourcedatapackloader.common.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public final class ItemHandlers {
    private ItemHandlers() {}

    public static List<ItemStack> stacks(IItemHandler handler) {
        List<ItemStack> all = new ArrayList<>();
        for (int slot = 0; slot < handler.getSlots(); slot++) { all.add(handler.getStackInSlot(slot)); }
        return all;
    }

    public static List<ItemStack> stacks(IInventory inventory) {
        List<ItemStack> all = new ArrayList<>();
        for (int slot = 0; slot < inventory.getSizeInventory(); slot++) { all.add(inventory.getStackInSlot(slot)); }
        return all;
    }

    public static boolean any(IItemHandler handler, Predicate<ItemStack> test) {
        for (int slot = 0; slot < handler.getSlots(); slot++) {
            if (test.test(handler.getStackInSlot(slot))) { return true; }
        }
        return false;
    }

    public static long sum(IItemHandler handler, ToLongFunction<ItemStack> value) {
        long total = 0L;
        for (int slot = 0; slot < handler.getSlots(); slot++) { total += value.applyAsLong(handler.getStackInSlot(slot)); }
        return total;
    }
}
