package mctmods.resourcedatapackloader.common.blocks.shape;

import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.blocks.IVariantBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SuppressWarnings("deprecation") public class ContentSlabBlock extends BlockSlab implements IContentBlock, IVariantBlock {
    public static final int MAX_VARIANTS = 8;
    public static final String DOUBLE_SUFFIX = "_double";
    private static final int VARIANT_MASK = 7;
    private static final int TOP_BIT = 8;
    private static final ThreadLocal<Boolean> DOUBLE = new ThreadLocal<>();
    private final BlockDef def;
    private final PropertyVariant variant;
    private final boolean isDouble;
    @Nullable private ContentSlabBlock other;

    public static ContentSlabBlock create(BlockDef def, boolean isDouble) {
        DOUBLE.set(isDouble);
        try { return BlockVariants.construct(def, built -> new ContentSlabBlock(built, isDouble, BlockVariants.property())); }
        finally { DOUBLE.remove(); }
    }

    protected ContentSlabBlock(BlockDef def, boolean isDouble, PropertyVariant property) {
        super(def.material, def.mapColor);
        this.def = def;
        this.isDouble = isDouble;
        this.variant = property;
        ResourceLocation name = isDouble ? new ResourceLocation(def.registryName.getNamespace(), def.registryName.getPath() + DOUBLE_SUFFIX) : def.registryName;
        setRegistryName(name);
        setTranslationKey(def.registryName.toString());
        ContentSetup.harvest(this, def);
        if (def.soundType != null) { setSoundType(def.soundType); }
        setDefaultSlipperiness(def.slipperiness);
        if (!isDouble) { ContentSetup.apply(this, def.creativeTab); }
        IBlockState state = this.blockState.getBaseState().withProperty(this.variant, def.at(0).name);
        setDefaultState(isDouble ? state : state.withProperty(HALF, EnumBlockHalf.BOTTOM));
        useNeighborBrightness = !isDouble;
    }

    public void pair(ContentSlabBlock other) { this.other = other; }

    @Override @Nonnull protected BlockStateContainer createBlockState() {
        PropertyVariant property = BlockVariants.property();
        return Boolean.TRUE.equals(DOUBLE.get())
                ? new BlockStateContainer(this, property)
                : new BlockStateContainer(this, property, HALF);
    }

    private BlockDef def() { return def == null ? BlockVariants.def() : def; }

    @Override public BlockDef getDef() { return def(); }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override public boolean isDouble() { return def == null ? Boolean.TRUE.equals(DOUBLE.get()) : isDouble; }

    @Override @Nonnull public PropertyVariant getVariantProperty() { return variant; }

    @Override @Nonnull public Comparable<?> getTypeForItem(@Nonnull ItemStack stack) { return def().at(stack.getMetadata()).name; }

    @Override @Nonnull public String getTranslationKey(int meta) { return super.getTranslationKey() + "." + def().at(meta).name; }

    @Override @Nullable public ItemBlock createItem() { return isDouble || other == null ? null : new ItemSlab(this, this, other); }

    @Override public void getSubBlocks(@Nonnull CreativeTabs tab, @Nonnull NonNullList<ItemStack> list) {
        if (isDouble) { return; }
        BlockVariants.subBlocks(this, def, list);
    }

    @Override @Nonnull public IBlockState getStateFromMeta(int meta) {
        IBlockState state = getDefaultState().withProperty(variant, def.at(meta & VARIANT_MASK).name);
        return isDouble ? state : state.withProperty(HALF, (meta & TOP_BIT) == 0 ? EnumBlockHalf.BOTTOM : EnumBlockHalf.TOP);
    }

    @Override public int getMetaFromState(IBlockState state) {
        int meta = ContentSetup.metaOf(def, state.getValue(variant));
        if (!isDouble && state.getValue(HALF) == EnumBlockHalf.TOP) { meta |= TOP_BIT; }
        return meta;
    }

    @Override public int damageDropped(@Nonnull IBlockState state) { return ContentSetup.metaOf(def, state.getValue(variant)); }

    @Override @Nonnull public ItemStack getItem(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) { return new ItemStack(single(), 1, damageDropped(state)); }

    @Override @Nonnull public Item getItemDropped(@Nonnull IBlockState state, @Nonnull Random rand, int fortune) { return Item.getItemFromBlock(single()); }

    private ContentSlabBlock single() { return isDouble && other != null ? other : this; }

    @Override public int getLightValue(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos) { return ContentSetup.variantOf(def, variant, state).light; }

    @Override public int getHarvestLevel(@Nonnull IBlockState state) { return ContentSetup.variantOf(def, variant, state).harvestLevel; }

    @Override public float getBlockHardness(@Nonnull IBlockState state, @Nonnull World worldIn, @Nonnull BlockPos pos) { return ContentSetup.variantOf(def, variant, state).hardness; }

    @Override public float getExplosionResistance(World world, @Nonnull BlockPos pos, Entity exploder, @Nonnull Explosion explosion) {
        IBlockState state = world.getBlockState(pos);
        return ContentSetup.resistanceOf(def, ContentSetup.variantOf(def, variant, state));
    }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def().renderLayer; }
}
