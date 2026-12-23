package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.loot.BlockDrops;
import mctmods.resourcedatapackloader.common.loot.MobDrops;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobDropsDef;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;

public final class ViewerDrops {
    private ViewerDrops() {}

    public static Map<ItemStack, List<String>> pages() {
        Map<ItemStack, List<String>> pages = new LinkedHashMap<>();
        for (MobDropsDef rule : MobDrops.rules()) {
            String source = "Dropped by " + String.join(", ", rule.entities);
            for (MobDropsDef.Add add : rule.adds) { line(pages, add.item, source, add.chance); }
        }
        BlockDrops.eachDrop((item, block, chance) -> line(pages, item, "Dropped when breaking " + block, chance));
        return pages;
    }

    private static void line(Map<ItemStack, List<String>> pages, ItemStack stack, String source, float chance) {
        if (stack.isEmpty()) { return; }
        String text = chance >= 1.0F ? source : source + " (" + Math.round(chance * 100.0F) + "% chance)";
        for (Map.Entry<ItemStack, List<String>> held : pages.entrySet()) {
            if (ItemStack.areItemsEqual(held.getKey(), stack)) {
                held.getValue().add(text);
                return;
            }
        }
        List<String> lines = new ArrayList<>();
        lines.add(text);
        pages.put(stack, lines);
    }
}
