package mctmods.resourcedatapackloader.common.gui;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;

public class ContainerPouch extends ContainerPack {
    public interface ISource { ItemStack held(EntityPlayer player); }
    private final ISource source;
    private final ItemStack opened;
    private int worn = -1;
    private int guiId;
    private int guiX;

    public int worn() { return worn; }

    public ItemStack opened() { return opened; }

    public ContainerPouch worn(int slot) {
        worn = slot;
        return this;
    }

    public ContainerPouch from(int id, int x) {
        guiId = id;
        guiX = x;
        return this;
    }

    public int guiId() { return guiId; }

    public int guiX() { return guiX; }

    public ContainerPouch(InventoryPlayer player, IInventory held, ItemStack opened, ISource source, int rows, int columns, ContainerDef def) {
        super(player, held, rows, columns, def);
        this.source = source;
        this.opened = opened;
    }

    @Override protected Slot playerSlot(InventoryPlayer player, int index, int x, int y) {
        return new Slot(player, index, x, y) {
            @Override public boolean canTakeStack(@Nonnull EntityPlayer taking) { return getStack() != opened; }
            @Override public boolean isItemValid(@Nonnull ItemStack stack) { return getStack() != opened; }
        };
    }

    public ItemStack held(EntityPlayer player) { return source.held(player); }

    @Override public boolean canInteractWith(@Nonnull EntityPlayer player) { return held(player) == opened; }

    @Override @Nonnull public ItemStack transferStackInSlot(@Nonnull EntityPlayer player, int index) {
        Slot slot = inventorySlots.get(index);
        if (slot != null && slot.getStack() == opened) { return ItemStack.EMPTY; }
        return super.transferStackInSlot(player, index);
    }
}
