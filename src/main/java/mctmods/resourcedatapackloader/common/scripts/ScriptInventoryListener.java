package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

@ParametersAreNonnullByDefault
public final class ScriptInventoryListener implements IContainerListener {
    private final EntityPlayerMP player;
    private boolean firing;

    public ScriptInventoryListener(EntityPlayerMP player) { this.player = player; }

    @Override public void sendAllContents(Container container, NonNullList<ItemStack> items) {}

    @Override public void sendSlotContents(Container container, int slotIndex, ItemStack stack) {
        if (firing || !ScriptEvents.has(ScriptEventDef.INVENTORY_CHANGE) || player.world.isRemote || slotIndex < 0 || slotIndex >= container.inventorySlots.size()) { return; }
        Slot slot = container.getSlot(slotIndex);
        if (slot.inventory != player.inventory) { return; }
        firing = true;
        try {
            ScriptEventHandlers.fireWith(ScriptEventDef.INVENTORY_CHANGE, player.world, player.getPosition(), null, player, stack, player, ScriptEvents.PLAYER, player, "slot", slot.getSlotIndex(), ScriptEvents.ITEM, stack);
        } finally {
            firing = false;
        }
    }

    @Override public void sendWindowProperty(Container container, int varToUpdate, int newValue) {}

    @Override public void sendAllWindowProperties(Container container, IInventory inventory) {}
}
