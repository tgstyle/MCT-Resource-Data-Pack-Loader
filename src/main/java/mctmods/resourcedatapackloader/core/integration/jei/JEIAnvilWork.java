package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.anvils.ContentAnvils;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AnvilDef;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.ItemStack;

record JEIAnvilWork(AnvilDef def, ItemStack left, List<ItemStack> rights, ItemStack output) {
    static List<JEIAnvilWork> all() {
        List<JEIAnvilWork> works = new ArrayList<>();
        for (AnvilDef def : ContentAnvils.defs()) {
            List<ItemStack> rights = sized(ContentAnvils.rights(def), def.withCount());
            if (rights.isEmpty()) { continue; }
            for (ItemStack left : sized(ContentAnvils.lefts(def), def.itemCount())) {
                ItemStack output = ContentAnvils.shown(def, left);
                if (!output.isEmpty()) { works.add(new JEIAnvilWork(def, left, rights, output)); }
            }
        }
        return works;
    }

    private static List<ItemStack> sized(List<ItemStack> stacks, int count) {
        List<ItemStack> sized = new ArrayList<>(stacks.size());
        for (ItemStack stack : stacks) {
            if (!stack.isEmpty()) { sized.add(stack.copyWithCount(count)); }
        }
        return sized;
    }
}
