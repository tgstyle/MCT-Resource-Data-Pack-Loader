package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public final class ContentPouchInventory extends SimpleContainer {
    private final ItemStack pouch;
    private final ContainerDef def;
    private boolean loading;

    public ContentPouchInventory(ItemStack pouch, ContainerDef def) {
        super(def.size());
        this.pouch = pouch;
        this.def = def;
        NonNullList<ItemStack> items = NonNullList.withSize(def.size(), ItemStack.EMPTY);
        pouch.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(items);
        loading = true;
        for (int at = 0; at < items.size(); at++) { setItem(at, items.get(at)); }
        loading = false;
    }

    public static List<ItemStack> held(ItemStack stack) {
        List<ItemStack> held = new ArrayList<>();
        for (ItemStack each : stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).nonEmptyItemsCopy()) { held.add(each); }
        return held;
    }

    @Override public boolean canPlaceItem(int slot, @Nonnull ItemStack stack) { return ContentContainerMenu.storable(stack, def); }

    @Override public void setChanged() {
        super.setChanged();
        if (loading) { return; }
        store(pouch, getItems());
    }

    public static void store(ItemStack stack, List<ItemStack> items) {
        List<ItemStack> all = new ArrayList<>(items);
        ItemContainerContents saved = stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        for (int index = items.size(); index < saved.getSlots(); index++) { all.add(saved.getStackInSlot(index)); }
        stack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(all));
    }
}
