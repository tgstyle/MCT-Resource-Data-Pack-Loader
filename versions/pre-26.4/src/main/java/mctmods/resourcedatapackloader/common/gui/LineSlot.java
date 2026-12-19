package mctmods.resourcedatapackloader.common.gui;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

public class LineSlot extends Slot {
    public LineSlot(Container container, int index, int x, int y) { super(container, index, x, y); }

    public LineSlot(Inventory inventory, int index, int x, int y) { super(inventory, index, x, y); }
}
