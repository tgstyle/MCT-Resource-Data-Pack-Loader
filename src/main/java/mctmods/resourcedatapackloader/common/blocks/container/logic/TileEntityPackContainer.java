package mctmods.resourcedatapackloader.common.blocks.container.logic;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.gui.ContainerPack;
import mctmods.resourcedatapackloader.common.gui.EnderInventory;
import mctmods.resourcedatapackloader.common.gui.PouchInventory;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;
import mctmods.resourcedatapackloader.common.util.StackLists;

import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntityLockableLoot;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

public class TileEntityPackContainer extends TileEntityLockableLoot implements ITickable {
    private static final String ROWS = "RdplRows";
    private static final String COLUMNS = "RdplColumns";
    private static final String NAMED = "RdplNamed";
    private static final String FACING = "RdplFacing";
    private static final String OPENS_TO = "RdplOpensTo";
    private static final String CUSTOM_NAME = "CustomName";
    private static final String OWNER = "RdplOwner";
    private NonNullList<ItemStack> items = NonNullList.withSize(27, ItemStack.EMPTY);
    private int rows = 3;
    private int columns = 9;
    private String named = "";
    private int watchers;
    private EnumFacing facing = EnumFacing.SOUTH;
    @Nullable private EnumFacing opensTo;
    private float lid;
    private float lidBefore;
    private boolean creative;
    @Nullable private UUID owner;
    @Nullable private EnderInventory pipes;
    @Nullable private IItemHandler piped;
    private int seen;
    private String told = "";
    private int used;
    private boolean keeps = true;

    public void shape(ContainerDef def, String named) {
        this.rows = def.rows;
        this.columns = def.columns;
        this.named = named;
        this.items = NonNullList.withSize(def.size(), ItemStack.EMPTY);
    }

    public int rows() { return rows; }

    public int columns() { return columns; }

    public float lid(float partial) { return lidBefore + (lid - lidBefore) * partial; }

    @Nullable private ContainerDef def() {
        IBlockState state = world == null ? null : world.getBlockState(pos);
        return state != null && state.getBlock() instanceof ContentContainerBlock ? ((ContentContainerBlock) state.getBlock()).container(state) : null;
    }

    @Nullable public ContainerDef containerDef() { return def(); }

    @Override public int getSizeInventory() { return items.size(); }

    @Override public boolean isEmpty() { return StackLists.empty(items, items.size()); }

    @Override @Nonnull protected NonNullList<ItemStack> getItems() { return items; }

    @Override @Nonnull public String getGuiID() { return ResourceDataPackLoader.MOD_ID + ":container"; }

    @Override public int getInventoryStackLimit() { return 64; }

    @Override public boolean isItemValidForSlot(int index, @Nonnull ItemStack stack) {
        ContainerDef def = def();
        return def == null || (!def.ender && (!def.keepContents || ContainerPack.storable(stack)) && def.allows(stack));
    }

    @Override @Nonnull public String getName() {
        if (hasCustomName() && customName != null) { return customName; }
        return named.isEmpty() ? "container.rdpl" : named;
    }

    @Override @Nonnull public Container createContainer(@Nonnull InventoryPlayer player, @Nonnull EntityPlayer opening) {
        EnderInventory ender = ender(opening);
        if (ender != null) { return new ContainerPack(player, ender); }
        fillWithLoot(opening);
        return new ContainerPack(player, this);
    }

    @Nullable public EnderInventory ender(EntityPlayer opening) {
        ContainerDef def = def();
        return def == null || !def.ender ? null : new EnderInventory(world, opening.getUniqueID(), owner, def.rows, def.columns, getDisplayName(), hasCustomName(), this, def);
    }

    public void own(UUID placer) {
        owner = placer;
        pipes = null;
        piped = null;
        markDirty();
    }

    private boolean teamWide() {
        ContainerDef def = def();
        return def != null && def.enderOwner == EnderOwner.TEAM;
    }

    @Nullable private EnderInventory pipes() {
        if (teamWide()) { pipes = null; }
        if (pipes != null || owner == null || world == null || world.isRemote) { return pipes; }
        ContainerDef def = def();
        if (def != null && def.ender && def.enderAutomation) { pipes = new EnderInventory(world, owner, owner, def.rows, def.columns, getDisplayName(), hasCustomName(), null, def); }
        return pipes;
    }

    public IInventory automation() {
        EnderInventory held = pipes();
        return held == null ? this : held;
    }

    @Override @Nullable public <T> T getCapability(@Nonnull Capability<T> capability, @Nullable EnumFacing side) {
        EnderInventory held = capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? pipes() : null;
        if (held == null) { return super.getCapability(capability, side); }
        if (teamWide()) { return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(new InvWrapper(held)); }
        if (piped == null) { piped = new InvWrapper(held); }
        return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(piped);
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound tag) {
        super.readFromNBT(tag);
        readShape(tag);
        owner = tag.hasUniqueId(OWNER) ? tag.getUniqueId(OWNER) : null;
        used = tag.getInteger(ContentContainerItem.USES);
        pipes = null;
        piped = null;
        items = NonNullList.withSize(rows * columns, ItemStack.EMPTY);
        if (!checkLootAndRead(tag)) { net.minecraft.inventory.ItemStackHelper.loadAllItems(tag, items); }
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound tag) {
        super.writeToNBT(tag);
        writeShape(tag);
        if (owner != null) { tag.setUniqueId(OWNER, owner); }
        if (used > 0) { tag.setInteger(ContentContainerItem.USES, used); }
        if (!checkLootAndWrite(tag)) { net.minecraft.inventory.ItemStackHelper.saveAllItems(tag, items); }
        return tag;
    }

    @Override @Nonnull public NBTTagCompound getUpdateTag() {
        NBTTagCompound tag = new NBTTagCompound();
        super.writeToNBT(tag);
        writeShape(tag);
        return tag;
    }

    @Override @Nullable public SPacketUpdateTileEntity getUpdatePacket() { return new SPacketUpdateTileEntity(pos, 0, getUpdateTag()); }

    @Override public void onDataPacket(@Nonnull NetworkManager net, @Nonnull SPacketUpdateTileEntity packet) {
        EnumFacing before = facing;
        readShape(packet.getNbtCompound());
        fit();
        if (facing != before) { world.markBlockRangeForRenderUpdate(pos, pos); }
    }

    private void fit() { if (items.size() != rows * columns) { items = NonNullList.withSize(rows * columns, ItemStack.EMPTY); } }

    private void readShape(NBTTagCompound tag) {
        readSize(tag);
        named = tag.getString(NAMED);
        facing = EnumFacing.byHorizontalIndex(tag.getInteger(FACING));
        opensTo = tag.hasKey(OPENS_TO, Constants.NBT.TAG_BYTE) ? EnumFacing.byIndex(tag.getByte(OPENS_TO)) : null;
        customName = tag.hasKey(CUSTOM_NAME, Constants.NBT.TAG_STRING) ? tag.getString(CUSTOM_NAME) : null;
    }

    private void writeShape(NBTTagCompound tag) {
        writeSize(tag);
        tag.setString(NAMED, named);
        tag.setInteger(FACING, facing.getHorizontalIndex());
        if (opensTo != null) { tag.setByte(OPENS_TO, (byte) opensTo.getIndex()); }
        if (hasCustomName()) { tag.setString(CUSTOM_NAME, customName); }
    }

    private void readSize(NBTTagCompound tag) {
        rows = Math.max(1, tag.getInteger(ROWS));
        columns = Math.max(1, tag.getInteger(COLUMNS));
    }

    private void writeSize(NBTTagCompound tag) {
        tag.setInteger(ROWS, rows);
        tag.setInteger(COLUMNS, columns);
    }

    @Override public void openInventory(@Nonnull EntityPlayer player) {
        if (player.isSpectator()) { return; }
        watchers = Math.max(0, watchers) + 1;
        tell();
        if (watchers == 1 && shulker()) { sound(SoundEvents.BLOCK_SHULKER_BOX_OPEN); }
    }

    @Override public void closeInventory(@Nonnull EntityPlayer player) {
        if (player.isSpectator()) { return; }
        watchers = Math.max(0, watchers - 1);
        tell();
        if (watchers == 0 && shulker()) { sound(SoundEvents.BLOCK_SHULKER_BOX_CLOSE); }
    }

    private void tell() {
        if (world == null || world.isRemote) { return; }
        world.addBlockEvent(pos, getBlockType(), 1, watchers);
        world.notifyNeighborsOfStateChange(pos, getBlockType(), false);
    }

    private void sound(SoundEvent event) { if (world != null && !world.isRemote) { world.playSound(null, pos, event, SoundCategory.BLOCKS, 0.5F, world.rand.nextFloat() * 0.1F + 0.9F); } }

    private boolean chest() { ContainerDef def = def(); return def != null && def.chestModel; }

    private boolean shulker() { ContainerDef def = def(); return def != null && def.shulkerModel; }

    @Override public boolean receiveClientEvent(int id, int value) {
        if (id != 1) { return super.receiveClientEvent(id, value); }
        watchers = value;
        return true;
    }

    @Override public void update() {
        if (owner != null && !world.isRemote) { signal(); }
        lidBefore = lid;
        if (watchers > 0 && lid == 0.0F && chest()) { sound(SoundEvents.BLOCK_CHEST_OPEN); }
        if (watchers == 0 && lid > 0.0F || watchers > 0 && lid < 1.0F) {
            lid = net.minecraft.util.math.MathHelper.clamp(lid + (watchers > 0 ? 0.1F : -0.1F), 0.0F, 1.0F);
            if (lid < 0.5F && lidBefore >= 0.5F && watchers == 0 && chest()) { sound(SoundEvents.BLOCK_CHEST_CLOSE); }
        }
    }

    private void signal() {
        EnderInventory held = pipes();
        if (held == null || held.version() == seen && held.key().equals(told)) { return; }
        seen = held.version();
        told = held.key();
        world.updateComparatorOutputLevel(pos, getBlockType());
    }

    public boolean watched() { return watchers > 0; }

    public boolean pendingLoot() { return lootTable != null; }

    public NBTTagCompound vacate() {
        NBTTagCompound tag = writeToNBT(new NBTTagCompound());
        lootTable = null;
        items = NonNullList.withSize(items.size(), ItemStack.EMPTY);
        return tag;
    }

    public void adopt(NBTTagCompound tag) {
        if (rows * columns >= tag.getInteger(ROWS) * tag.getInteger(COLUMNS)) { writeSize(tag); }
        tag.setString(NAMED, named);
        lootTable = null;
        readFromNBT(tag);
        markDirty();
    }

    public void loot(@Nullable ResourceLocation table, long seed) {
        if (table == null) { return; }
        setLootTable(table, seed);
    }

    public void unloot() { lootTable = null; }

    public void brokenBy(@Nonnull EntityPlayer player) {
        creative = player.capabilities.isCreativeMode;
        fillWithLoot(player);
    }

    @Nonnull public ItemStack kept(@Nonnull ItemStack block, @Nonnull ContainerDef def) {
        fillWithLoot(null);
        for (int i = 0; i < items.size(); i++) {
            if (!items.get(i).isEmpty() && !ContainerPack.storable(items.get(i))) {
                InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), items.get(i));
                items.set(i, ItemStack.EMPTY);
            }
        }
        if (creative && isEmpty() && !hasCustomName()) { return ItemStack.EMPTY; }
        worn(block);
        if (!isEmpty()) { PouchInventory.store(block, items); }
        if (rows != def.rows || columns != def.columns) { writeSize(block.getOrCreateSubCompound(PouchInventory.HELD)); }
        if (hasCustomName() && customName != null) { block.setStackDisplayName(customName); }
        clear();
        return block;
    }

    @Nonnull public ItemStack worn(@Nonnull ItemStack stack) { return ContentContainerItem.worn(stack, used); }

    public boolean keeps() { return keeps; }

    public boolean opens(@Nonnull EntityPlayer player, @Nullable ContainerDef wears) {
        if (wears == null || wears.uses <= 0 || player.capabilities.isCreativeMode || player instanceof FakePlayer) { return true; }
        if (used >= wears.uses && !wears.breaks) {
            player.sendStatusMessage(new TextComponentTranslation("rdpl.container.worn_out"), true);
            return false;
        }
        used = Math.min(used + 1, wears.uses);
        markDirty();
        if (!wears.breaks || used < wears.uses) { return true; }
        keeps = false;
        world.playSound(null, pos, SoundEvents.ENTITY_ITEM_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
        fillWithLoot(player);
        world.setBlockToAir(pos);
        return false;
    }

    public void restore(@Nonnull ItemStack stack) {
        used = ContentContainerItem.used(stack);
        NBTTagCompound held = stack.getSubCompound(PouchInventory.HELD);
        if (held != null && held.hasKey(ROWS)) {
            readSize(held);
            fit();
        }
        PouchInventory.load(stack, items);
    }

    @Nonnull public EnumFacing facing() {
        if (!shulker()) { return facing; }
        return opensTo == null ? EnumFacing.UP : opensTo;
    }

    @Nonnull public EnumFacing turned() { return facing; }

    @Override public void rotate(@Nonnull Rotation rotation) { facing = rotation.rotate(facing); }

    @Override public void mirror(@Nonnull Mirror mirror) { facing = mirror.mirror(facing); }

    public void face(@Nonnull EnumFacing turned) {
        if (shulker()) { opensTo = turned; }
        else { facing = turned.getAxis().isHorizontal() ? turned : EnumFacing.SOUTH; }
    }

    @Override public boolean isUsableByPlayer(@Nonnull EntityPlayer player) {
        if (world == null || world.getTileEntity(pos) != this) { return false; }
        return player.getDistanceSqToCenter(pos) <= 64.0D;
    }

    @Override public boolean shouldRefresh(@Nonnull net.minecraft.world.World world, @Nonnull BlockPos pos, @Nonnull IBlockState was, @Nonnull IBlockState is) { return was.getBlock() != is.getBlock(); }
}
