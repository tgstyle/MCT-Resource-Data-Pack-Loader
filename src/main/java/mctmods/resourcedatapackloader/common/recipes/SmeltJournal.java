package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.core.config.Config;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;

public final class SmeltJournal {
    private static final List<Runnable> UNDO = new ArrayList<>();

    private SmeltJournal() {}

    static void removed(ItemStack in, ItemStack out, Float xp) {
        if (!Config.reload.recipes) { return; }
        UNDO.add(() -> {
            net.minecraft.item.crafting.FurnaceRecipes furnace = net.minecraft.item.crafting.FurnaceRecipes.instance();
            furnace.getSmeltingList().put(in, out);
            if (xp != null) { furnace.experienceList.put(out, xp); }
        });
    }

    static void added(ItemStack in, ItemStack out) {
        if (!Config.reload.recipes) { return; }
        UNDO.add(() -> {
            net.minecraft.item.crafting.FurnaceRecipes furnace = net.minecraft.item.crafting.FurnaceRecipes.instance();
            furnace.getSmeltingList().remove(in);
            FurnaceTimes.drop(in);
            furnace.experienceList.remove(out);
        });
    }

    static void undo() {
        for (int i = UNDO.size() - 1; i >= 0; i--) { UNDO.get(i).run(); }
        UNDO.clear();
    }

    static int size() { return UNDO.size(); }
}
