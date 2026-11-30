package mctmods.resourcedatapackloader.common.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public final class ItemHandlers {
    private ItemHandlers() {}

    public static List<ItemStack> stacks(ResourceHandler<ItemResource> handler) {
        List<ItemStack> all = new ArrayList<>();
        for (int slot = 0; slot < handler.size(); slot++) { all.add(ItemUtil.getStack(handler, slot)); }
        return all;
    }

    public static List<ItemStack> stacks(Container container) {
        List<ItemStack> all = new ArrayList<>();
        for (int slot = 0; slot < container.getContainerSize(); slot++) { all.add(container.getItem(slot)); }
        return all;
    }

    public static boolean any(ResourceHandler<ItemResource> handler, Predicate<ItemStack> test) {
        for (int slot = 0; slot < handler.size(); slot++) {
            if (test.test(ItemUtil.getStack(handler, slot))) { return true; }
        }
        return false;
    }

    public static long sum(ResourceHandler<ItemResource> handler, ToLongFunction<ItemStack> value) {
        long total = 0L;
        for (int slot = 0; slot < handler.size(); slot++) { total += value.applyAsLong(ItemUtil.getStack(handler, slot)); }
        return total;
    }
}
