package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import java.util.AbstractList;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

final class EnderChestList extends NonNullList<ItemStack> {
    private EnderChestList(Container chest) { super(new Slots(chest), ItemStack.EMPTY); }

    static NonNullList<ItemStack> of(Container chest) { return new EnderChestList(chest); }

    @Nullable static Container chest(Level level, @Nullable UUID owner, ContainerDef def) {
        Player player = owner == null || !def.carry().enderChest() ? null : level.getPlayerByUUID(owner);
        return player == null ? null : player.getEnderChestInventory();
    }

    private static final class Slots extends AbstractList<ItemStack> {
        private final Container chest;

        private Slots(Container chest) { this.chest = chest; }

        @Override @Nonnull public ItemStack get(int slot) { return chest.getItem(slot); }

        @Override public ItemStack set(int slot, ItemStack stack) {
            ItemStack before = chest.getItem(slot);
            chest.setItem(slot, stack);
            return before;
        }

        @Override public int size() { return chest.getContainerSize(); }
    }
}
