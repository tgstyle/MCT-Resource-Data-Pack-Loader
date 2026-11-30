package mctmods.resourcedatapackloader.common.gui;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerCarryDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.util.ItemSelection;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

public final class ContentContainerMenu extends AbstractContainerMenu {
    public static final int SLOT = 18;
    public static final int TOP = 18;

    public interface IMerge { boolean into(ItemStack stack, int from, int to, boolean reverse); }

    private final Container held;
    private final ContainerDef def;
    private final ItemStack open;
    @Nullable private final Supplier<ItemStack> source;
    private final int worn;

    public ContentContainerMenu(int id, Inventory inventory, RegistryFriendlyByteBuf extra) { this(id, inventory, read(extra), extra.readVarInt(), ItemStack.OPTIONAL_STREAM_CODEC.decode(extra)); }

    private ContentContainerMenu(int id, Inventory inventory, ContainerDef def, int worn, ItemStack named) { this(id, inventory, new SimpleContainer(def.size()), def, named, null, worn); }

    public ContentContainerMenu(int id, Inventory inventory, Container held, ContainerDef def) { this(id, inventory, held, def, ItemStack.EMPTY, null, -1); }

    public ContentContainerMenu(int id, Inventory inventory, Container held, ContainerDef def, ItemStack open, @Nullable Supplier<ItemStack> source, int worn) {
        super(ContentContainers.MENU.get(), id);
        this.open = open;
        this.held = held;
        this.def = def;
        this.source = source;
        this.worn = worn;
        held.startOpen(inventory.player);
        for (Slot slot : gridSlots(width(def), def.columns(), def.rows() * def.columns(), (index, x, y) -> new Slot(held, index, x, y) {
            @Override public boolean mayPlace(@Nonnull ItemStack stack) { return storable(stack, def); }
        })) { addSlot(slot); }
        for (Slot slot : playerSlots(inventory, width(def), height(def), this::locking)) { addSlot(slot); }
    }

    public interface IGridSlot { Slot create(int index, int x, int y); }

    public static List<Slot> gridSlots(int wide, int columns, int count, IGridSlot factory) {
        List<Slot> slots = new ArrayList<>();
        int left = (wide - columns * SLOT) / 2 + 1;
        for (int index = 0; index < count; index++) { slots.add(factory.create(index, left + index % columns * SLOT, TOP + index / columns * SLOT)); }
        return slots;
    }

    public interface IPlayerSlot { Slot create(Inventory inventory, int index, int x, int y); }

    public static List<Slot> playerSlots(Inventory inventory, int wide, int tall, IPlayerSlot factory) {
        List<Slot> slots = new ArrayList<>();
        int left = (wide - 9 * SLOT) / 2 + 1;
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) { slots.add(factory.create(inventory, column + row * 9 + 9, left + column * SLOT, tall - 83 + row * SLOT)); }
        }
        for (int column = 0; column < 9; column++) { slots.add(factory.create(inventory, column, left + column * SLOT, tall - 25)); }
        return slots;
    }

    public static void write(RegistryFriendlyByteBuf extra, ContainerDef def) { write(extra, def, -1); }

    public static void write(RegistryFriendlyByteBuf extra, ContainerDef def, int worn) { write(extra, def, worn, ItemStack.EMPTY); }

    public static void write(RegistryFriendlyByteBuf extra, ContainerDef def, int worn, ItemStack open) {
        extra.writeVarInt(def.rows());
        extra.writeVarInt(def.columns());
        extra.writeBoolean(def.guiTexture() != null);
        if (def.guiTexture() != null) {
            extra.writeResourceLocation(def.guiTexture());
            extra.writeVarInt(def.guiWidth());
            extra.writeVarInt(def.guiHeight());
        }
        extra.writeBoolean(def.blacklist() != null);
        if (def.blacklist() != null) { def.blacklist().write(extra); }
        extra.writeBoolean(def.carry().rename());
        extra.writeVarInt(worn);
        ItemStack.OPTIONAL_STREAM_CODEC.encode(extra, def.carry().rename() ? named(open) : ItemStack.EMPTY);
    }

    private static ItemStack named(ItemStack open) {
        if (open.isEmpty()) { return ItemStack.EMPTY; }
        ItemStack named = new ItemStack(open.getItem());
        if (open.has(DataComponents.CUSTOM_NAME)) { named.set(DataComponents.CUSTOM_NAME, open.get(DataComponents.CUSTOM_NAME)); }
        return named;
    }

    private static ContainerDef read(RegistryFriendlyByteBuf extra) {
        int rows = Mth.clamp(extra.readVarInt(), 1, ContainerDef.MOST_ROWS);
        int columns = Mth.clamp(extra.readVarInt(), 1, ContainerDef.MOST_COLUMNS);
        boolean textured = extra.readBoolean();
        ResourceLocation gui = textured ? extra.readResourceLocation() : null;
        int guiWidth = textured ? extra.readVarInt() : 0;
        int guiHeight = textured ? extra.readVarInt() : 0;
        ItemSelection blacklist = extra.readBoolean() ? ItemSelection.read(extra, "Container blacklist", "matches") : null;
        boolean rename = extra.readBoolean();
        return new ContainerDef(rows, columns, "", false, false, null, gui, guiWidth, guiHeight, false, false, false, false, 0, false, blacklist, rename ? new ContainerCarryDef("", "", true, false) : ContainerCarryDef.NONE);
    }

    public static boolean storable(ItemStack stack) {
        if (stack.isEmpty()) { return true; }
        if (stack.getItem() instanceof ContentContainerItem) { return false; }
        return !(stack.getItem() instanceof BlockItem placed && placed.getBlock() instanceof ContentContainerBlock);
    }

    public static boolean storable(ItemStack stack, @Nullable ContainerDef def) { return storable(stack) && (def == null || def.allows(stack)); }

    private Slot locking(Inventory inventory, int index, int x, int y) {
        return new Slot(inventory, index, x, y) {
            @Override public boolean mayPickup(@Nonnull Player player) { return open.isEmpty() || getItem() != open; }

            @Override public boolean mayPlace(@Nonnull ItemStack stack) { return open.isEmpty() || getItem() != open; }
        };
    }

    public static int width(ContainerDef def) { return Math.max(176, def.columns() * SLOT + 14); }

    public static int height(ContainerDef def) { return 114 + def.rows() * SLOT; }

    public ContainerDef def() { return def; }

    public int worn() { return worn; }

    public ItemStack opened() { return open; }

    @Nullable public Supplier<ItemStack> source() { return source; }

    @Override public boolean stillValid(@Nonnull Player player) { return source == null ? held.stillValid(player) : source.get() == open; }

    @Override @Nonnull public ItemStack quickMoveStack(@Nonnull Player player, int index) {
        int size = held.getContainerSize();
        return transfer(this, player, index, size, this::moveItemStackTo, stack -> storable(stack, def) && moveItemStackTo(stack, 0, size, false));
    }

    @Nonnull public static ItemStack transfer(AbstractContainerMenu menu, Player player, int index, int mine, IMerge merge, Predicate<ItemStack> store) {
        Slot slot = menu.slots.get(index);
        if (!slot.hasItem()) { return ItemStack.EMPTY; }
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();
        if (!slot.mayPickup(player)) { return ItemStack.EMPTY; }
        boolean done = index < mine ? merge.into(stack, mine, menu.slots.size(), true) : store.test(stack);
        if (!done) { return ItemStack.EMPTY; }
        if (stack.isEmpty()) { slot.set(ItemStack.EMPTY); }
        else { slot.setChanged(); }
        return copy;
    }

    @Override public void removed(@Nonnull Player player) {
        super.removed(player);
        held.stopOpen(player);
    }
}
