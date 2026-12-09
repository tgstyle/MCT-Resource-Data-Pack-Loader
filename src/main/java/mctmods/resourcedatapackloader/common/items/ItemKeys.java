package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import net.minecraft.item.Item;

public final class ItemKeys {
    private ItemKeys() {}

    public static void index(Item item, ItemDef def) {
        ItemTraits.index(item, def.traits);
        ItemModifiers.index(item, def.modifiers);
    }
}
