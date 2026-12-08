package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

@ParametersAreNonnullByDefault
public final class ScriptInventoryListener implements ContainerListener {
    private final ServerPlayer player;
    private boolean firing;

    public ScriptInventoryListener(ServerPlayer player) { this.player = player; }

    @Override public void slotChanged(AbstractContainerMenu menu, int slotIndex, ItemStack stack) {
        if (firing || !ScriptEvents.has(ScriptEventDef.INVENTORY_CHANGE) || !(player.level() instanceof ServerLevel level) || slotIndex < 0 || slotIndex >= menu.slots.size()) { return; }
        Slot slot = menu.getSlot(slotIndex);
        if (slot.container != player.getInventory()) { return; }
        firing = true;
        try {
            ScriptEventHandlers.fireWith(ScriptEventDef.INVENTORY_CHANGE, level, player.blockPosition(), null, player, stack, player, ScriptEvents.PLAYER, player, "slot", slot.getContainerSlot(), ScriptEvents.ITEM, stack);
        } finally {
            firing = false;
        }
    }

    @Override public void dataChanged(AbstractContainerMenu menu, int slot, int value) {}
}
