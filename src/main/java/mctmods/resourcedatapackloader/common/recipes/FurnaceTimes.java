package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;

public final class FurnaceTimes {
    public static final int VANILLA = 200;
    private static final List<ItemStack> INPUTS = new ArrayList<>();
    private static final List<Integer> TIMES = new ArrayList<>();

    private FurnaceTimes() {}

    public static void clear() {
        INPUTS.clear();
        TIMES.clear();
    }

    public static void put(ItemStack input, int time) {
        drop(input);
        INPUTS.add(input.copy());
        TIMES.add(time);
    }

    public static void drop(ItemStack input) {
        for (int index = INPUTS.size() - 1; index >= 0; index--) {
            if (ContentStacks.matches(input, INPUTS.get(index).getItem(), INPUTS.get(index).getMetadata())) {
                INPUTS.remove(index);
                TIMES.remove(index);
            }
        }
    }

    public static int of(ItemStack input) {
        for (int index = INPUTS.size() - 1; index >= 0; index--) {
            if (ContentStacks.matches(input, INPUTS.get(index).getItem(), INPUTS.get(index).getMetadata())) { return TIMES.get(index); }
        }
        return VANILLA;
    }
}
