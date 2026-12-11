package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.Unsafes;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public final class ItemCopier {
    private ItemCopier() {}

    static Item copy(Item base, Class<?> type) {
        Item copy = (Item) Unsafes.allocate(type);
        FieldCopy.all(base, copy);
        FieldCopy.write(Item.class, copy, "descriptionId", null);
        return copy;
    }

    static void holder(Item copy) { FieldCopy.write(Item.class, copy, "builtInRegistryHolder", BuiltInRegistries.ITEM.createIntrusiveHolder(copy)); }
}
