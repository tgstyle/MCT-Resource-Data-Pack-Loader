package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.items.ContentBlockItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;
import mctmods.resourcedatapackloader.common.util.dimension.GrassSpread;
import mctmods.resourcedatapackloader.common.util.ticks.RandomBecomes;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.util.world.WorldEvents;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SuppressWarnings("deprecation") public class ContentBlock extends Block implements IContentBlock, IVariantBlock {
    private final BlockDef def;
    private final PropertyVariant variant;

    public static ContentBlock create(BlockDef def) { return BlockVariants.construct(def, ContentBlock::new); }

    protected ContentBlock(BlockDef def) {
        super(def.material, def.mapColor);
        this.def = def;
        this.variant = BlockVariants.property();
        ContentSetup.apply(this, def);
        setDefaultSlipperiness(def.slipperiness);
        IBlockState base = this.blockState.getBaseState().withProperty(this.variant, def.at(0).name);
        setDefaultState(def.detector == null ? base : base.withProperty(BlockVariants.POWERED, false));
        setTickRandomly(!def.spreadsOnto.isEmpty() || def.randomTick != null);
    }

    @Override public void updateTick(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull Random random) {
        GrassSpread.tick(world, pos, state, random, def.spreadsOnto, def.registryName);
        RandomBecomes.tick(world, pos, random, def.randomTick, def.registryName);
    }

    @Override @Nonnull protected BlockStateContainer createBlockState() { return BlockVariants.container(this); }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override public boolean canSustainPlant(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull EnumFacing direction, @Nonnull IPlantable plantable) { return BlockVariants.sustains(def, world, pos, direction, plantable) || super.canSustainPlant(state, world, pos, direction, plantable); }

    private BlockDef def() { return def == null ? BlockVariants.def() : def; }

    @Override @Nullable public ItemBlock createItem() { return new ContentBlockItem(this, def); }

    @Override public PropertyVariant getVariantProperty() { return variant; }

    @Override public void getSubBlocks(@Nonnull CreativeTabs tab, @Nonnull NonNullList<ItemStack> list) { BlockVariants.subBlocks(this, def, list); }

    @Override @Nonnull public IBlockState getStateFromMeta(int meta) {
        IBlockState state = getDefaultState().withProperty(variant, def.at(meta).name);
        return def.detector == null ? state : state.withProperty(BlockVariants.POWERED, (meta & BlockDef.POWERED_META) != 0);
    }

    @Override public int getMetaFromState(IBlockState state) {
        int meta = ContentSetup.metaOf(def, state.getValue(variant));
        return def.detector != null && state.getValue(BlockVariants.POWERED) ? meta | BlockDef.POWERED_META : meta;
    }

    @Override public int damageDropped(@Nonnull IBlockState state) { return ContentSetup.metaOf(def, state.getValue(variant)); }

    @Override public int getLightValue(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos) { return ContentSetup.variantOf(def, variant, state).light; }

    @Override public int getHarvestLevel(@Nonnull IBlockState state) { return ContentSetup.variantOf(def, variant, state).harvestLevel; }

    @Override public float getBlockHardness(@Nonnull IBlockState state, @Nonnull World worldIn, @Nonnull BlockPos pos) { return ContentSetup.variantOf(def, variant, state).hardness; }

    @Override public float getExplosionResistance(World world, @Nonnull BlockPos pos, Entity exploder, @Nonnull Explosion explosion) { return ContentSetup.resistanceOf(def, ContentSetup.variantOf(def, variant, world.getBlockState(pos))); }

    @Override public int getExpDrop(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, int fortune) { return VariantDrops.experience(def, RANDOM); }

    @Override public boolean canSilkHarvest(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull EntityPlayer player) { return def.silkHarvest; }

    @Override public void getDrops(@Nonnull NonNullList<ItemStack> drops, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull IBlockState state, int fortune) {
        if (def.opensWith != null) { super.getDrops(drops, world, pos, state, fortune); }
        else { VariantDrops.drops(this, drops, world, state, ContentSetup.variantOf(def, variant, state), fortune, () -> super.getDrops(drops, world, pos, state, fortune)); }
    }

    @Override public boolean onBlockActivated(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull EntityPlayer player, @Nonnull EnumHand hand, @Nonnull EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (def.opensWith == null) { return super.onBlockActivated(world, pos, state, player, hand, facing, hitX, hitY, hitZ); }
        ItemStack held = player.getHeldItem(hand);
        Item key = Registries.find(ForgeRegistries.ITEMS, def.opensWith);
        BlockVariant value = ContentSetup.variantOf(def, variant, state);
        if (key == null || held.getItem() != key) {
            if (!world.isRemote) { player.sendStatusMessage(new TextComponentTranslation(getTranslationKey() + "." + value.name + ".locked"), true); }
            return true;
        }
        if (world.isRemote) { return true; }
        SoundEvent opening = def.openSound.isEmpty() ? null : Registries.find(ForgeRegistries.SOUND_EVENTS, def.openSound);
        if (opening == null) { opening = getSoundType(state, world, pos, player).getBreakSound(); }
        world.playSound(null, pos, opening, SoundCategory.BLOCKS, 1.0F, 0.9F + world.rand.nextFloat() * 0.2F);
        NonNullList<ItemStack> loot = NonNullList.create();
        VariantDrops.roll(this, loot, world, state, value, 0);
        for (ItemStack stack : loot) { spawnAsEntity(world, pos, stack); }
        VariantDrops.spawnEntities(world, pos, value);
        if (!player.capabilities.isCreativeMode) { held.shrink(1); }
        WorldEvents.breakEffect(world, null, pos, state);
        world.setBlockToAir(pos);
        return true;
    }

    @Override public void breakBlock(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) {
        BlockVariants.gatedBreakDrops(world, pos, def, ContentSetup.variantOf(def, variant, state));
        super.breakBlock(world, pos, state);
    }

    @Override public void onBlockAdded(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) {
        super.onBlockAdded(world, pos, state);
        if (!detects(world)) { return; }
        repowered(world, pos, state);
        if (def.detectorOnPlace) { ScriptWorldEvents.detectorChanged(world, pos, world.getBlockState(pos), def.detector); }
    }

    @Override public void neighborChanged(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Block block, @Nonnull BlockPos from) {
        if (detects(world) && repowered(world, pos, state)) { ScriptWorldEvents.detectorChanged(world, pos, world.getBlockState(pos), def.detector); }
    }

    private boolean detects(World world) { return def.detector != null && !world.isRemote; }

    private boolean repowered(World world, BlockPos pos, IBlockState state) {
        boolean powered = world.isBlockPowered(pos);
        if (powered == state.getValue(BlockVariants.POWERED)) { return false; }
        world.setBlockState(pos, state.withProperty(BlockVariants.POWERED, powered), BlockFlags.UPDATE_CLIENTS);
        return true;
    }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def().renderLayer; }

    @Override public boolean isOpaqueCube(@Nonnull IBlockState state) { return def().opaque; }

    @Override public boolean isFullCube(@Nonnull IBlockState state) { return def().fullCube; }

    @Override public int getLightOpacity(@Nonnull IBlockState state) { return def().lightOpacity; }

    @Override @Nonnull public AxisAlignedBB getBoundingBox(@Nonnull IBlockState state, @Nonnull IBlockAccess source, @Nonnull BlockPos pos) { return BlockVariants.bounds(def(), super.getBoundingBox(state, source, pos)); }
}
