package mctmods.resourcedatapackloader.common.blocks.container.logic;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.containers.IContentContainer;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.items.ContentEnderInventory;
import mctmods.resourcedatapackloader.common.items.ContentEnderStore;
import mctmods.resourcedatapackloader.common.items.ContentPouchInventory;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;
import mctmods.resourcedatapackloader.common.util.loot.StructureLoot;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.serialization.Codec;
import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestLidController;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.FakePlayer;

public final class ContentContainerBlockEntity extends RandomizableContainerBlockEntity implements LidBlockEntity, WorldlyContainer {
    private static final String STOCKED = "RdplStocked";
    private static final String ROWS = "RdplRows";
    private static final String COLUMNS = "RdplColumns";
    private static final String OWNER = "RdplOwner";
    private static final String OPENS_TO = "RdplOpensTo";
    private final ChestLidController lid = new ChestLidController();
    private NonNullList<ItemStack> items;
    private int openers;
    private int rows;
    private int columns;
    private boolean stocked;
    private boolean creative;
    @Nullable private UUID owner;
    @Nullable private ContentEnderInventory pipes;
    private int seen = -1;
    @Nullable private Direction opensTo;
    private int used;
    private boolean keeps = true;

    public ContentContainerBlockEntity(BlockPos pos, BlockState state) {
        super(ContentContainers.TYPE.get(), pos, state);
        reshape(def(state));
    }

    public void reshape(ContainerDef def) {
        this.rows = def.rows();
        this.columns = def.columns();
        this.items = NonNullList.withSize(def.size(), ItemStack.EMPTY);
    }

    private static ContainerDef def(BlockState state) { return state.getBlock() instanceof IContentContainer held ? held.container() : ContentContainers.FALLBACK; }

    public ContainerDef def() { return def(getBlockState()); }

    public ContainerDef shape() { return def().ender() ? def() : def().sized(rows, columns); }

    @Override public int getContainerSize() { return items.size(); }

    @Override @Nonnull public int[] getSlotsForFace(@Nonnull Direction side) { return ContentEnderInventory.every(items.size()); }

    @Override public boolean canPlaceItemThroughFace(int slot, @Nonnull ItemStack stack, @Nullable Direction side) { return canPlaceItem(slot, stack); }

    @Override public boolean canTakeItemThroughFace(int slot, @Nonnull ItemStack stack, @Nonnull Direction side) { return true; }

    @Override @Nonnull protected NonNullList<ItemStack> getItems() { return items; }

    @Override protected void setItems(@Nonnull NonNullList<ItemStack> held) { this.items = held; }

    @Override @Nonnull protected Component getDefaultName() { return getBlockState().getBlock().getName(); }

    @Override @Nonnull protected AbstractContainerMenu createMenu(int id, @Nonnull Inventory inventory) { return new ContentContainerMenu(id, inventory, def().ender() ? new ContentEnderInventory(inventory.player.level(), inventory.player.getUUID(), owner, def(), this) : this, shape()); }

    @Override public void startOpen(@Nonnull ContainerUser user) {
        if (user.getLivingEntity().isSpectator()) { return; }
        openers++;
        onOpenerCountChanged();
    }

    @Override public void stopOpen(@Nonnull ContainerUser user) {
        if (user.getLivingEntity().isSpectator()) { return; }
        openers = Math.max(0, openers - 1);
        onOpenerCountChanged();
    }

    private void onOpenerCountChanged() {
        if (level == null) { return; }
        if (openers == 1) { sound(def().shulkerModel() ? SoundEvents.SHULKER_BOX_OPEN : SoundEvents.CHEST_OPEN); }
        if (openers == 0) { sound(def().shulkerModel() ? SoundEvents.SHULKER_BOX_CLOSE : SoundEvents.CHEST_CLOSE); }
        level.blockEvent(getBlockPos(), getBlockState().getBlock(), 1, openers);
        level.updateNeighborsAt(getBlockPos(), getBlockState().getBlock());
    }

    private void sound(SoundEvent event) {
        if (level == null || !def().drawn()) { return; }
        BlockPos at = getBlockPos();
        level.playSound(null, at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, event, SoundSource.BLOCKS, 0.5F, level.getRandom().nextFloat() * 0.1F + 0.9F);
    }

    public Direction opensTo() { return def().shulkerModel() && opensTo != null ? opensTo : Direction.UP; }

    public void face(Direction turned) { opensTo = turned; }

    @Override public float getOpenNess(float partial) { return lid.getOpenness(partial); }

    public static void lidTick(Level ignoredLevel, BlockPos ignoredPos, BlockState ignoredState, ContentContainerBlockEntity held) { held.lid.tickLid(); }

    @Override public boolean triggerEvent(int id, int value) {
        if (id != 1) { return super.triggerEvent(id, value); }
        openers = value;
        lid.shouldBeOpen(value > 0);
        return true;
    }

    @Override protected void loadAdditional(@Nonnull ValueInput input) {
        super.loadAdditional(input);
        ContainerDef def = def();
        this.rows = input.getInt(ROWS).map(held -> Math.max(1, held)).orElse(def.rows());
        this.columns = input.getInt(COLUMNS).map(held -> Math.max(1, held)).orElse(def.columns());
        readOpensTo(input);
        this.owner = input.read(OWNER, UUIDUtil.CODEC).orElse(null);
        this.used = input.getIntOr(ContentContainerItem.USES, 0);
        this.pipes = null;
        this.items = NonNullList.withSize(rows * columns, ItemStack.EMPTY);
        this.stocked = input.getBooleanOr(STOCKED, false);
        if (!tryLoadLootTable(input)) { ContainerHelper.loadAllItems(input, this.items); }
    }

    @Override protected void saveAdditional(@Nonnull ValueOutput output) {
        super.saveAdditional(output);
        output.putBoolean(STOCKED, stocked);
        saveSize(output);
        if (opensTo != null) { output.putByte(OPENS_TO, (byte) opensTo.get3DDataValue()); }
        output.storeNullable(OWNER, UUIDUtil.CODEC, owner);
        if (used > 0) { output.putInt(ContentContainerItem.USES, used); }
        if (!trySaveLootTable(output)) { ContainerHelper.saveAllItems(output, this.items); }
    }

    private void saveSize(ValueOutput output) {
        output.putInt(ROWS, rows);
        output.putInt(COLUMNS, columns);
    }

    private void readOpensTo(ValueInput input) { opensTo = input.read(OPENS_TO, Codec.BYTE).map(Direction::from3DDataValue).orElse(null); }

    @Override @Nonnull public CompoundTag getUpdateTag(@Nonnull HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        if (opensTo != null) { tag.putByte(OPENS_TO, (byte) opensTo.get3DDataValue()); }
        return tag;
    }

    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }

    @Override public void handleUpdateTag(@Nonnull ValueInput input) { readOpensTo(input); }

    @Override public void onDataPacket(@Nonnull Connection net, @Nonnull ValueInput input) { readOpensTo(input); }

    public void placed() {
        stocked = true;
        setChanged();
    }

    public void own(UUID placer) {
        owner = placer;
        pipes = null;
        setChanged();
    }

    @Nullable private ContentEnderInventory pipes() {
        boolean moved = pipes != null && owner != null && level != null && def().enderOwner() == EnderOwner.TEAM && !pipes.holds(ContentEnderStore.keyFor(level, EnderOwner.TEAM, owner, owner));
        if (moved) { pipes = null; seen = -1; }
        if (pipes == null && owner != null && level != null && !level.isClientSide() && def().ender() && def().enderAutomation()) { pipes = new ContentEnderInventory(level, owner, owner, def(), null); }
        if (moved) { invalidateCapabilities(); }
        return pipes;
    }

    public WorldlyContainer automation() {
        ContentEnderInventory held = pipes();
        return held == null ? this : held;
    }

    public static void storeTick(Level ignoredLevel, BlockPos ignoredPos, BlockState ignoredState, ContentContainerBlockEntity held) { held.signal(); }

    private void signal() {
        ContentEnderInventory held = pipes();
        if (held == null || level == null || held.version() == seen) { return; }
        seen = held.version();
        level.updateNeighbourForOutputSignal(worldPosition, getBlockState().getBlock());
    }

    @Override public boolean canOpen(@Nonnull Player player) { return true; }

    @Override public boolean stillValid(@Nonnull Player player) { return Container.stillValidBlockEntity(this, player); }

    @Override public boolean canPlaceItem(int slot, @Nonnull ItemStack stack) { return !def().ender() && (!def().keepContents() || ContentContainerMenu.storable(stack)) && def().allows(stack); }

    public void brokenBy(Player player) {
        creative = player.isCreative();
        unpackLootTable(player);
    }

    @Override public void preRemoveSideEffects(@Nonnull BlockPos pos, @Nonnull BlockState state) {
        if (level != null && keeps && def(state).keepContents() && !ContentContainerUpgrades.swapping() && state.getBlock() instanceof ContentContainerBlock block) { Block.popResource(level, pos, kept(level, pos, ContainerLinks.dropFor(block))); }
        super.preRemoveSideEffects(pos, state);
    }

    public void wear(ItemStack stack) {
        used = ContentContainerItem.used(stack);
        setChanged();
    }

    public ItemStack worn(ItemStack stack) { return ContentContainerItem.worn(stack, used); }

    public boolean opens(ServerPlayer player, @Nullable ContainerDef wears) {
        if (level == null || wears == null || wears.uses() <= 0 || player.isCreative() || player instanceof FakePlayer) { return true; }
        if (used >= wears.uses() && !wears.breaks()) {
            player.sendOverlayMessage(Component.translatable("rdpl.container.worn_out"));
            return false;
        }
        used = Math.min(used + 1, wears.uses());
        setChanged();
        if (!wears.breaks() || used < wears.uses()) { return true; }
        keeps = false;
        level.playSound(null, worldPosition.getX() + 0.5D, worldPosition.getY() + 0.5D, worldPosition.getZ() + 0.5D, SoundEvents.ITEM_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
        unpackLootTable(player);
        level.removeBlock(worldPosition, false);
        return false;
    }

    private ItemStack kept(Level world, BlockPos pos, ItemStack block) {
        unpackLootTable(null);
        for (int at = 0; at < items.size(); at++) {
            if (items.get(at).isEmpty() || ContentContainerMenu.storable(items.get(at))) { continue; }
            Containers.dropItemStack(world, pos.getX(), pos.getY(), pos.getZ(), items.get(at));
            items.set(at, ItemStack.EMPTY);
        }
        Component named = getCustomName();
        if (creative && named == null && isEmpty()) { return ItemStack.EMPTY; }
        worn(block);
        if (!isEmpty()) { ContentPouchInventory.store(block, items); }
        if (rows != def().rows() || columns != def().columns()) {
            TagValueOutput size = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
            saveSize(size);
            BlockItem.setBlockEntityData(block, getType(), size);
        }
        if (named != null) { block.set(DataComponents.CUSTOM_NAME, named); }
        clearContent();
        return block;
    }

    public boolean watched() { return openers > 0; }

    public boolean pendingLoot() { return lootTable != null || (!stocked && !def().lootTable().isEmpty()); }

    public CompoundTag vacate() {
        if (!stocked && level != null) { stock(level.getRandom().nextLong()); }
        stocked = true;
        CompoundTag tag = saveWithFullMetadata(Objects.requireNonNull(level).registryAccess());
        lootTable = null;
        Collections.fill(items, ItemStack.EMPTY);
        return tag;
    }

    public void adopt(CompoundTag tag) {
        if (rows * columns >= tag.getIntOr(ROWS, 0) * tag.getIntOr(COLUMNS, 0)) {
            tag.putInt(ROWS, rows);
            tag.putInt(COLUMNS, columns);
        }
        lootTable = null;
        loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, Objects.requireNonNull(level).registryAccess(), tag));
        stocked = true;
        setChanged();
    }

    public void unloot() {
        lootTable = null;
        stocked = true;
    }

    @Override public void unpackLootTable(@Nullable Player player) {
        if (!stocked && level != null && !level.isClientSide()) { stock(level.getRandom().nextLong()); }
        super.unpackLootTable(player);
    }

    private void stock(long seed) {
        stocked = true;
        setChanged();
        String named = def().lootTable();
        if (named.isEmpty() || this.lootTable != null) { return; }
        Identifier table = Identifier.tryParse(named);
        if (table == null) {
            ContentLog.LOGGER.error("The container at {} names the loot table '{}', which is not a valid id, so it starts empty", getBlockPos(), named);
            return;
        }
        StructureLoot.stock(this, table, seed);
    }

    public static int comparatorOutput(BlockEntity held) { return held instanceof ContentContainerBlockEntity pack ? AbstractContainerMenu.getRedstoneSignalFromContainer(pack.automation()) : held instanceof Container container ? AbstractContainerMenu.getRedstoneSignalFromContainer(container) : 0; }
}
