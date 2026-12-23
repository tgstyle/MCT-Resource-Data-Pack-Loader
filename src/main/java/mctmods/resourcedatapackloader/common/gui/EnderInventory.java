package mctmods.resourcedatapackloader.common.gui;

import mctmods.resourcedatapackloader.common.blocks.container.logic.TileEntityPackContainer;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;

import java.util.AbstractList;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.World;

public class EnderInventory extends StackListInventory {
    public static final int STORE = ContainerDef.MOST_ROWS * ContainerDef.MOST_COLUMNS;
    @Nullable private final EnderStore store;
    @Nullable private final IInventory chest;
    private final String key;
    private final int rows;
    private final int columns;
    private final ITextComponent title;
    private final boolean custom;
    @Nullable private final TileEntityPackContainer at;

    public EnderInventory(World world, UUID opener, @Nullable UUID placer, int rows, int columns, ITextComponent title, boolean custom, @Nullable TileEntityPackContainer at, @Nullable ContainerDef def) {
        this(world, world.isRemote ? null : EnderStore.get(world), EnderStore.keyFor(world, def == null ? EnderOwner.PLAYER : def.enderOwner, opener, placer), def == null || def.enderOwner == EnderOwner.PLAYER ? opener : null, rows, columns, title, custom, at, def);
    }

    private EnderInventory(World world, @Nullable EnderStore store, String key, @Nullable UUID vanillaFor, int rows, int columns, ITextComponent title, boolean custom, @Nullable TileEntityPackContainer at, @Nullable ContainerDef def) {
        this(store, vanilla(world, vanillaFor, def), key, rows, columns, title, custom, at, def, world);
    }

    private EnderInventory(@Nullable EnderStore store, @Nullable IInventory chest, String key, int rows, int columns, ITextComponent title, boolean custom, @Nullable TileEntityPackContainer at, @Nullable ContainerDef def, World world) {
        super(chest != null ? over(chest) : store == null ? NonNullList.withSize(STORE, ItemStack.EMPTY) : store.swept(key, world), def);
        this.store = chest == null ? store : null;
        this.chest = chest;
        this.key = key;
        this.rows = Math.max(1, rows);
        this.columns = Math.max(1, columns);
        this.title = title;
        this.custom = custom;
        this.at = at;
    }

    public int rows() { return rows; }

    public int columns() { return columns; }

    public int version() { return store == null ? 0 : store.version(key); }

    public String key() { return key; }

    @Override public int getSizeInventory() { return Math.min(STORE, rows * columns); }

    @Nullable private static IInventory vanilla(World world, @Nullable UUID vanillaFor, @Nullable ContainerDef def) {
        EntityPlayer player = world.isRemote || vanillaFor == null || def == null || !def.carry.enderChest ? null : world.getPlayerEntityByUUID(vanillaFor);
        return player == null ? null : player.getInventoryEnderChest();
    }

    private static NonNullList<ItemStack> over(IInventory chest) {
        return new NonNullList<ItemStack>(new AbstractList<ItemStack>() {
            @Override public ItemStack get(int slot) { return chest.getStackInSlot(slot); }

            @Override public ItemStack set(int slot, ItemStack stack) {
                ItemStack before = chest.getStackInSlot(slot);
                chest.setInventorySlotContents(slot, stack);
                return before;
            }

            @Override public int size() { return chest.getSizeInventory(); }
        }, ItemStack.EMPTY) {};
    }

    @Override public void markDirty() {
        if (store != null) { store.changed(key); }
        if (chest != null) { chest.markDirty(); }
    }

    @Override public boolean isUsableByPlayer(@Nonnull EntityPlayer player) { return at == null || at.isUsableByPlayer(player); }

    @Override public void openInventory(@Nonnull EntityPlayer player) { if (at != null) { at.openInventory(player); } }

    @Override public void closeInventory(@Nonnull EntityPlayer player) {
        markDirty();
        if (at != null) { at.closeInventory(player); }
    }

    @Override @Nonnull public String getName() { return title.getUnformattedText(); }

    @Override public boolean hasCustomName() { return custom; }

    @Override @Nonnull public ITextComponent getDisplayName() { return title; }
}
