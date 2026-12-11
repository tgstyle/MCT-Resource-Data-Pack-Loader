package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.Unsafes;

import java.lang.reflect.Field;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public final class ItemCopier {
    private ItemCopier() {}

    public static Item copy(Item base, Class<?> type, ResourceLocation key) {
        Item copy = (Item) Unsafes.allocate(type);
        FieldCopy.all(base, copy);
        try { field("descriptionId").set(copy, null); }
        catch (ReflectiveOperationException e) { throw new IllegalStateException("Could not copy item " + key + ": " + e, e); }
        return copy;
    }

    public static void attach(Item copy) {
        try { field("builtInRegistryHolder").set(copy, IntrusiveHolders.create(Registries.ITEM, copy)); }
        catch (ReflectiveOperationException e) { throw new IllegalStateException("Could not attach item " + copy + ": " + e, e); }
    }

    public static void release(Item copy) { IntrusiveHolders.release(Registries.ITEM, copy); }

    private static Field field(String name) { return FieldCopy.field(Item.class, name); }
}
