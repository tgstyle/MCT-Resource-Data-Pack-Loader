package mctmods.resourcedatapackloader.common.gui;

import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public final class LineHandlerSlot extends ResourceHandlerSlot {
    public LineHandlerSlot(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> modifier, int index, int x, int y) { super(handler, modifier, index, x, y, Slot.Section.CONTAINER); }
}
