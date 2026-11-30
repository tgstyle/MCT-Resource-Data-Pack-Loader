package mctmods.resourcedatapackloader.common.blocks.shape;

import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.blocks.IVariantBlock;
import mctmods.resourcedatapackloader.common.blocks.VariantDrops;
import mctmods.resourcedatapackloader.common.items.ContentBlockItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWall;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SuppressWarnings("deprecation") public class ContentWallBlock extends BlockWall implements IContentBlock, IVariantBlock {
    public static final Set<String> HIDDEN = Collections.singleton(VARIANT.getName());
    private final BlockDef def;
    private final PropertyVariant variant;

    public static ContentWallBlock create(BlockDef def) { return BlockVariants.construct(def, built -> new ContentWallBlock(built, BlockVariants.property())); }

    protected ContentWallBlock(BlockDef def, PropertyVariant property) {
        super(model(def));
        this.def = def;
        this.variant = property;
        ContentSetup.apply(this, def);
        if (def.soundType != null) { setSoundType(def.soundType); }
        setDefaultState(this.blockState.getBaseState()
                .withProperty(this.variant, def.at(0).name)
                .withProperty(UP, Boolean.FALSE)
                .withProperty(NORTH, Boolean.FALSE).withProperty(EAST, Boolean.FALSE)
                .withProperty(SOUTH, Boolean.FALSE).withProperty(WEST, Boolean.FALSE)
                .withProperty(VARIANT, EnumType.NORMAL));
    }

    private static Block model(BlockDef def) {
        Block block = ContentStates.block(def.modelBlock, def.registryName);
        return block == null ? Objects.requireNonNull(Blocks.COBBLESTONE) : block;
    }

    @Override @Nonnull protected BlockStateContainer createBlockState() { return new BlockStateContainer(this, BlockVariants.property(), UP, NORTH, EAST, WEST, SOUTH, VARIANT); }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override public PropertyVariant getVariantProperty() { return variant; }

    @Override @Nullable public ItemBlock createItem() { return new ContentBlockItem(this, def); }

    @Override public void getSubBlocks(@Nonnull CreativeTabs tab, @Nonnull NonNullList<ItemStack> list) { BlockVariants.subBlocks(this, def, list); }

    @Override @Nonnull public IBlockState getStateFromMeta(int meta) { return getDefaultState().withProperty(variant, def.at(meta).name); }

    @Override public int getMetaFromState(IBlockState state) { return ContentSetup.metaOf(def, state.getValue(variant)); }

    @Override public int damageDropped(@Nonnull IBlockState state) { return getMetaFromState(state); }

    @Override public int getLightValue(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos) { return ContentSetup.variantOf(def, variant, state).light; }

    @Override public int getHarvestLevel(@Nonnull IBlockState state) { return ContentSetup.variantOf(def, variant, state).harvestLevel; }

    @Override public float getBlockHardness(@Nonnull IBlockState state, @Nonnull World worldIn, @Nonnull BlockPos pos) { return ContentSetup.variantOf(def, variant, state).hardness; }

    @Override public float getExplosionResistance(World world, @Nonnull BlockPos pos, Entity exploder, @Nonnull Explosion explosion) { return ContentSetup.resistanceOf(def, ContentSetup.variantOf(def, variant, world.getBlockState(pos))); }

    @Override public int getExpDrop(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, int fortune) { return VariantDrops.experience(def, RANDOM); }

    @Override public void getDrops(@Nonnull NonNullList<ItemStack> drops, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull IBlockState state, int fortune) {
        VariantDrops.drops(this, drops, world, state, ContentSetup.variantOf(def, variant, state), fortune, () -> super.getDrops(drops, world, pos, state, fortune));
    }

    @Override public void breakBlock(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) {
        BlockVariants.breakDrops(world, pos, ContentSetup.variantOf(def, variant, state));
        super.breakBlock(world, pos, state);
    }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def.renderLayer; }
}
