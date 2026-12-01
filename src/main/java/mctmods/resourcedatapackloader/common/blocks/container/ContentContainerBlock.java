package mctmods.resourcedatapackloader.common.blocks.container;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.container.logic.TileEntityPackContainer;
import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.gui.PackGuiHandler;
import mctmods.resourcedatapackloader.common.gui.PouchInventory;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.core.util.text.Lang;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.util.FakePlayer;

@SuppressWarnings("deprecation") public class ContentContainerBlock extends ContentBlock {
    public static final int MAX_VARIANTS = BlockDef.MAX_META;
    private static final ContainerDef PLAIN = ContainerDef.plain(3);
    private final ContainerDef container;
    private final ContainerDef[] sized = new ContainerDef[BlockDef.MAX_META];

    public static ContentContainerBlock create(BlockDef def) { return BlockVariants.construct(def, ContentContainerBlock::new); }

    protected ContentContainerBlock(BlockDef def) {
        super(def);
        this.container = def.container == null ? PLAIN : def.container;
        if (this.container.facing) { setDefaultState(getDefaultState().withProperty(BlockHorizontal.FACING, EnumFacing.NORTH)); }
    }

    @Override @Nonnull protected BlockStateContainer createBlockState() { return held().facing ? new BlockStateContainer(this, BlockVariants.property(), BlockHorizontal.FACING) : super.createBlockState(); }

    @Override @Nonnull public IBlockState getActualState(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos) {
        IBlockState actual = super.getActualState(state, world, pos);
        if (!held().facing) { return actual; }
        TileEntity tile = world instanceof ChunkCache ? ((ChunkCache) world).getTileEntity(pos, Chunk.EnumCreateEntityType.CHECK) : world.getTileEntity(pos);
        return tile instanceof TileEntityPackContainer ? actual.withProperty(BlockHorizontal.FACING, ((TileEntityPackContainer) tile).turned()) : actual;
    }

    public ContainerDef container() { return held(); }

    public ContainerDef container(IBlockState state) { return container(getMetaFromState(state)); }

    public ContainerDef container(int meta) {
        BlockVariant variant = getDef().at(meta);
        if (variant.rows == 0 && variant.columns == 0) { return held(); }
        int slot = variant.meta;
        if (sized[slot] == null) { sized[slot] = held().sized(variant.rows == 0 ? held().rows : variant.rows, variant.columns == 0 ? held().columns : variant.columns); }
        return sized[slot];
    }

    public static boolean holdsKept(ItemStack stack) { Block block = Block.getBlockFromItem(stack.getItem()); return block instanceof ContentContainerBlock && ((ContentContainerBlock) block).held().keepContents && stack.getSubCompound(PouchInventory.HELD) != null; }

    private ContainerDef held() {
        if (container != null) { return container; }
        BlockDef during = BlockVariants.def();
        return during == null || during.container == null ? PLAIN : during.container;
    }

    @Override public boolean hasTileEntity(@Nonnull IBlockState state) { return true; }

    @Override @Nullable public TileEntity createTileEntity(@Nonnull World world, @Nonnull IBlockState state) {
        TileEntityPackContainer tile = new TileEntityPackContainer();
        reshape(tile, state);
        if (!world.isRemote && !held().lootTable.isEmpty()) { tile.loot(new ResourceLocation(held().lootTable), world.rand.nextLong()); }
        return tile;
    }

    public void reshape(TileEntityPackContainer tile, IBlockState state) { tile.shape(container(state), Lang.nameKey(getTranslationKey() + "." + getDef().at(getMetaFromState(state)).name)); }

    public static void reshape(TileEntity into, IBlockState as, boolean unloot) {
        if (!(into instanceof TileEntityPackContainer) || !(as.getBlock() instanceof ContentContainerBlock)) { return; }
        ((ContentContainerBlock) as.getBlock()).reshape((TileEntityPackContainer) into, as);
        if (unloot) { ((TileEntityPackContainer) into).unloot(); }
    }

    @Override public boolean onBlockActivated(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull EntityPlayer player, @Nonnull EnumHand hand, @Nonnull EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (world.isRemote) { return true; }
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TileEntityPackContainer)) { return false; }
        if (!((TileEntityPackContainer) tile).opens(player, ContainerLinks.wears(this, damageDropped(state)))) { return true; }
        ScriptEventHandlers.containerOpen(player, pos, String.valueOf(getRegistryName()));
        player.openGui(ResourceDataPackLoader.INSTANCE, PackGuiHandler.CONTAINER, world, pos.getX(), pos.getY(), pos.getZ());
        return true;
    }

    @Override public void onBlockPlacedBy(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull net.minecraft.entity.EntityLivingBase placer, @Nonnull ItemStack stack) {
        super.onBlockPlacedBy(world, pos, state, placer, stack);
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TileEntityPackContainer)) { return; }
        ((TileEntityPackContainer) tile).unloot();
        ((TileEntityPackContainer) tile).restore(stack);
        if (held().ender && placer instanceof EntityPlayer && !(placer instanceof FakePlayer)) { ((TileEntityPackContainer) tile).own(placer.getUniqueID()); }
        if (!held().shulkerModel) { ((TileEntityPackContainer) tile).face(placer.getHorizontalFacing().getOpposite()); }
        if (stack.hasDisplayName()) { ((TileEntityPackContainer) tile).setCustomName(stack.getDisplayName()); }
        tile.markDirty();
        world.notifyBlockUpdate(pos, state, state, BlockFlags.UPDATE_ALL);
    }

    public void placedOn(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull EnumFacing side) {
        TileEntity tile = world.getTileEntity(pos);
        if (!held().shulkerModel || !(tile instanceof TileEntityPackContainer)) { return; }
        ((TileEntityPackContainer) tile).face(side);
        tile.markDirty();
        IBlockState state = world.getBlockState(pos);
        world.notifyBlockUpdate(pos, state, state, BlockFlags.UPDATE_ALL);
    }

    @Override public void onBlockHarvested(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull EntityPlayer player) {
        TileEntity tile = world.getTileEntity(pos);
        if (!world.isRemote && held().keepContents && tile instanceof TileEntityPackContainer) { ((TileEntityPackContainer) tile).brokenBy(player); }
        super.onBlockHarvested(world, pos, state, player);
    }

    @Override public void breakBlock(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) {
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof TileEntityPackContainer && ContentContainerUpgrades.dropsAllowed()) {
            if (held().keepContents && ((TileEntityPackContainer) tile).keeps()) { spawnAsEntity(world, pos, ((TileEntityPackContainer) tile).kept(ContainerLinks.dropFor(this, damageDropped(state)), container(state))); }
            else { InventoryHelper.dropInventoryItems(world, pos, (TileEntityPackContainer) tile); }
        }
        super.breakBlock(world, pos, state);
    }

    @Override public void getDrops(@Nonnull NonNullList<ItemStack> drops, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull IBlockState state, int fortune) {
        if (held().keepContents) { return; }
        ItemStack back = ContainerLinks.dropFor(this, damageDropped(state));
        if (back.getItem() != Item.getItemFromBlock(this)) {
            TileEntity tile = world.getTileEntity(pos);
            drops.add(tile instanceof TileEntityPackContainer ? ((TileEntityPackContainer) tile).worn(back) : back);
            return;
        }
        super.getDrops(drops, world, pos, state, fortune);
    }

    @Override public boolean removedByPlayer(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull EntityPlayer player, boolean willHarvest) {
        if (!held().ender || !willHarvest) { return super.removedByPlayer(state, world, pos, player, willHarvest); }
        onBlockHarvested(world, pos, state, player);
        return true;
    }

    @Override public void harvestBlock(@Nonnull World world, @Nonnull EntityPlayer player, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nullable TileEntity tile, @Nonnull ItemStack stack) {
        super.harvestBlock(world, player, pos, state, tile, stack);
        if (held().ender) { world.setBlockToAir(pos); }
    }

    @Override public boolean canSilkHarvest(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull EntityPlayer player) { return !held().keepContents && ContainerLinks.wears(this, damageDropped(state)) == null && super.canSilkHarvest(world, pos, state, player); }

    @Override @Nonnull public net.minecraft.util.EnumBlockRenderType getRenderType(@Nonnull IBlockState state) { return held().drawn() ? net.minecraft.util.EnumBlockRenderType.ENTITYBLOCK_ANIMATED : super.getRenderType(state); }

    @Override public boolean isOpaqueCube(@Nonnull IBlockState state) { return !held().drawn() && super.isOpaqueCube(state); }

    @Override public boolean isFullCube(@Nonnull IBlockState state) { return !held().drawn() && super.isFullCube(state); }

    @Override public int getLightOpacity(@Nonnull IBlockState state) { return held().drawn() ? 0 : super.getLightOpacity(state); }

    @Override public boolean getUseNeighborBrightness(@Nonnull IBlockState state) { return held().drawn() || super.getUseNeighborBrightness(state); }

    @Override public boolean hasComparatorInputOverride(@Nonnull IBlockState state) { return true; }

    @Override public int getComparatorInputOverride(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        return tile instanceof TileEntityPackContainer ? Container.calcRedstoneFromInventory(((TileEntityPackContainer) tile).automation()) : 0;
    }

    @Override public boolean eventReceived(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, int id, int value) { return ContentSetup.forwardEvent(world, pos, id, value); }
}
