package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

public final class BridgeText {
    private BridgeText() {}

    public static ItemStack stack(String text) {
        String trimmed = text.trim();
        int space = trimmed.indexOf(' ');
        String name = space < 0 ? trimmed : trimmed.substring(0, space);
        String rest = space < 0 ? "" : trimmed.substring(space + 1).trim();
        int star = rest.indexOf('*');
        String meta = star < 0 ? rest : rest.substring(0, star).trim();
        String count = star < 0 ? "" : rest.substring(star + 1).trim();
        if (star == 0 && count.isEmpty()) { meta = "*"; }
        String[] parts = (meta.isEmpty() ? name : name + ":" + meta).split(":");
        if (parts.length < 2) { return ItemStack.EMPTY; }
        Item item = ContentStacks.find(parts[0] + ":" + parts[1]);
        if (item == null) { return ItemStack.EMPTY; }
        int damage = parts.length < 3 ? 0 : "*".equals(parts[2]) ? OreDictionary.WILDCARD_VALUE : Integer.parseInt(parts[2]);
        return new ItemStack(item, count.isEmpty() ? 1 : Integer.parseInt(count), damage);
    }
}
