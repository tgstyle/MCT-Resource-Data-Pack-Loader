package mctmods.resourcedatapackloader.common.blocks.wood;

import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.blocks.IVariantBlock;
import mctmods.resourcedatapackloader.common.blocks.VariantDrops;
import mctmods.resourcedatapackloader.common.items.ContentBlockItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockLog;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SuppressWarnings("deprecation") public class ContentLogBlock extends BlockLog implements IContentBlock, IVariantBlock {
    public static final int MAX_VARIANTS = 4;
    private static final int VARIANT_MASK = 3;
    private static final int AXIS_MASK = 12;
    private static final int AXIS_X_BITS = 4;
    private static final int AXIS_Z_BITS = 8;
    private static final int AXIS_NONE_BITS = 12;
    private final BlockDef def;
    private final PropertyVariant variant;

    public static ContentLogBlock create(BlockDef def) { return BlockVariants.construct(def, built -> new ContentLogBlock(built, BlockVariants.property())); }

    protected ContentLogBlock(BlockDef def, PropertyVariant property) {
        this.def = def;
        this.variant = property;
        ContentSetup.apply(this, def);
        if (def.soundType != null) { setSoundType(def.soundType); }
        setDefaultState(this.blockState.getBaseState().withProperty(LOG_AXIS, EnumAxis.Y).withProperty(property, def.at(0).name));
    }

    @Override @Nonnull protected BlockStateContainer createBlockState() { return new BlockStateContainer(this, LOG_AXIS, BlockVariants.property()); }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override public PropertyVariant getVariantProperty() { return variant; }

    @Override @Nullable public ItemBlock createItem() { return new ContentBlockItem(this, def); }

    @Override public void getSubBlocks(@Nonnull CreativeTabs tab, @Nonnull NonNullList<ItemStack> list) { BlockVariants.subBlocks(this, def, list); }

    @Override @Nonnull public IBlockState getStateFromMeta(int meta) {
        IBlockState state = getDefaultState().withProperty(variant, def.at(meta & VARIANT_MASK).name);
        switch (meta & AXIS_MASK) {
            case AXIS_X_BITS: return state.withProperty(LOG_AXIS, EnumAxis.X);
            case AXIS_Z_BITS: return state.withProperty(LOG_AXIS, EnumAxis.Z);
            case AXIS_NONE_BITS: return state.withProperty(LOG_AXIS, EnumAxis.NONE);
            default: return state.withProperty(LOG_AXIS, EnumAxis.Y);
        }
    }

    @Override public int getMetaFromState(IBlockState state) {
        int meta = ContentSetup.metaOf(def, state.getValue(variant));
        switch (state.getValue(LOG_AXIS)) {
            case X: return meta | AXIS_X_BITS;
            case Z: return meta | AXIS_Z_BITS;
            case NONE: return meta | AXIS_NONE_BITS;
            default: return meta;
        }
    }

    @Override public int damageDropped(@Nonnull IBlockState state) { return ContentSetup.metaOf(def, state.getValue(variant)); }

    @Override public int getLightValue(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos) { return def.at(damageDropped(state)).light; }

    @Override public int getHarvestLevel(@Nonnull IBlockState state) { return def.at(damageDropped(state)).harvestLevel; }

    @Override public float getBlockHardness(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos) { return def.at(damageDropped(state)).hardness; }

    @Override public int getExpDrop(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, int fortune) { return VariantDrops.experience(def, RANDOM); }

    @Override public void getDrops(@Nonnull NonNullList<ItemStack> drops, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull IBlockState state, int fortune) {
        VariantDrops.drops(this, drops, world, state, def.at(damageDropped(state)), fortune, () -> super.getDrops(drops, world, pos, state, fortune));
    }

    @Override public void breakBlock(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) {
        BlockVariants.breakDrops(world, pos, def.at(damageDropped(state)));
        super.breakBlock(world, pos, state);
    }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def.renderLayer; }
}
