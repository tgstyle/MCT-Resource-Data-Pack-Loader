package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;

public final class ContentPouchInventory extends SimpleContainer {
    public static final String HELD = "RdplHeld";
    private static final String ITEMS = "Items";
    private final ItemStack pouch;
    private final ContainerDef def;
    private boolean loading;

    public ContentPouchInventory(ItemStack pouch, ContainerDef def) {
        super(def.size());
        this.pouch = pouch;
        this.def = def;
        NonNullList<ItemStack> items = NonNullList.withSize(def.size(), ItemStack.EMPTY);
        load(pouch, items);
        loading = true;
        for (int at = 0; at < items.size(); at++) { setItem(at, items.get(at)); }
        loading = false;
    }

    public static void load(ItemStack stack, NonNullList<ItemStack> items) {
        CompoundTag held = stack.getTagElement(HELD);
        if (held != null) { ContainerHelper.loadAllItems(held, items); }
    }

    public static List<ItemStack> held(ItemStack stack) {
        List<ItemStack> held = new ArrayList<>();
        CompoundTag tag = stack.getTagElement(HELD);
        if (tag == null) { return held; }
        ListTag items = tag.getList(ITEMS, Tag.TAG_COMPOUND);
        for (int index = 0; index < items.size(); index++) { held.add(ItemStack.of(items.getCompound(index))); }
        return held;
    }

    public static void store(ItemStack stack, NonNullList<ItemStack> items) {
        CompoundTag held = new CompoundTag();
        ContainerHelper.saveAllItems(held, items, true);
        CompoundTag saved = stack.getTagElement(HELD);
        if (saved != null) { keepBeyond(saved, held, items.size()); }
        stack.getOrCreateTag().put(HELD, held);
    }

    private static void keepBeyond(CompoundTag saved, CompoundTag held, int size) {
        ListTag old = saved.getList(ITEMS, Tag.TAG_COMPOUND);
        ListTag now = held.getList(ITEMS, Tag.TAG_COMPOUND);
        for (int index = 0; index < old.size(); index++) {
            CompoundTag entry = old.getCompound(index);
            if ((entry.getByte("Slot") & 255) >= size) { now.add(entry.copy()); }
        }
    }

    @Override public boolean canPlaceItem(int slot, @Nonnull ItemStack stack) { return ContentContainerMenu.storable(stack, def); }

    @Override public void setChanged() {
        super.setChanged();
        if (loading) { return; }
        NonNullList<ItemStack> items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        for (int at = 0; at < getContainerSize(); at++) { items.set(at, getItem(at)); }
        store(pouch, items);
    }
}
