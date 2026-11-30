package mctmods.resourcedatapackloader.common.blocks.wood;

import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.blocks.IVariantBlock;
import mctmods.resourcedatapackloader.common.items.ContentBlockItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SuppressWarnings("deprecation") public class ContentLeavesBlock extends BlockLeaves implements IContentBlock, IVariantBlock {
    public static final int MAX_VARIANTS = 4;
    public static final Set<String> HIDDEN = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(CHECK_DECAY.getName(), DECAYABLE.getName())));
    private static final int VARIANT_MASK = 3;
    private static final int DECAYABLE_BIT = 4;
    private static final int CHECK_DECAY_BIT = 8;
    private static final int FORTUNE_BONUS = 2;
    private final BlockDef def;
    private final PropertyVariant variant;
    private ItemStack saplingDrop;

    public static ContentLeavesBlock create(BlockDef def) { return BlockVariants.construct(def, built -> new ContentLeavesBlock(built, BlockVariants.property())); }

    protected ContentLeavesBlock(BlockDef def, PropertyVariant property) {
        this.def = def;
        this.variant = property;
        ContentSetup.apply(this, def);
        if (def.soundType != null) { setSoundType(def.soundType); }
        leavesFancy = !def.opaque;
        setDefaultState(this.blockState.getBaseState()
                .withProperty(property, def.at(0).name)
                .withProperty(DECAYABLE, Boolean.TRUE)
                .withProperty(CHECK_DECAY, Boolean.TRUE));
    }

    @Override @Nonnull protected BlockStateContainer createBlockState() { return new BlockStateContainer(this, BlockVariants.property(), CHECK_DECAY, DECAYABLE); }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override public PropertyVariant getVariantProperty() { return variant; }

    @Override @Nullable public ItemBlock createItem() { return new ContentBlockItem(this, def); }

    @Override @Nonnull public BlockPlanks.EnumType getWoodType(int meta) { return BlockPlanks.EnumType.OAK; }

    @Override public void getSubBlocks(@Nonnull CreativeTabs tab, @Nonnull NonNullList<ItemStack> list) { BlockVariants.subBlocks(this, def, list); }

    @Override @Nonnull public IBlockState getStateFromMeta(int meta) {
        return getDefaultState()
                .withProperty(variant, def.at(meta & VARIANT_MASK).name)
                .withProperty(DECAYABLE, (meta & DECAYABLE_BIT) == 0)
                .withProperty(CHECK_DECAY, (meta & CHECK_DECAY_BIT) > 0);
    }

    @Override public int getMetaFromState(IBlockState state) {
        int meta = ContentSetup.metaOf(def, state.getValue(variant));
        if (!state.getValue(DECAYABLE)) { meta |= DECAYABLE_BIT; }
        if (state.getValue(CHECK_DECAY)) { meta |= CHECK_DECAY_BIT; }
        return meta;
    }

    @Override public int damageDropped(@Nonnull IBlockState state) { return ContentSetup.metaOf(def, state.getValue(variant)); }

    @Override @Nonnull public List<ItemStack> onSheared(@Nonnull ItemStack item, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, int fortune) { return Collections.singletonList(new ItemStack(this, 1, damageDropped(world.getBlockState(pos)))); }

    @Override public void getDrops(@Nonnull NonNullList<ItemStack> drops, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull IBlockState state, int fortune) {
        if (saplingDrop == null) { saplingDrop = ContentStacks.parse(def.registryName, def.leafSapling, 1); }
        if (saplingDrop.isEmpty()) { return; }
        Random rand = world instanceof World ? ((World) world).rand : RANDOM;
        int percent = Math.min(100, def.leafSaplingChance + fortune * FORTUNE_BONUS);
        if (1 + rand.nextInt(100) <= percent) { drops.add(saplingDrop.copy()); }
    }

    @Override public int getLightValue(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos) { return def.at(damageDropped(state)).light; }

    @Override public float getBlockHardness(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos) { return def.at(damageDropped(state)).hardness; }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def.renderLayer; }

    @Override public boolean isOpaqueCube(@Nonnull IBlockState state) { return def().opaque; }

    @Override public boolean isFullCube(@Nonnull IBlockState state) { return def().fullCube; }

    private BlockDef def() { return def == null ? BlockVariants.def() : def; }

    @Override @SideOnly(Side.CLIENT) public boolean shouldSideBeRendered(@Nonnull IBlockState state, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull EnumFacing side) {
        if (def().opaque && world.getBlockState(pos.offset(side)).getBlock() == this) { return false; }
        return super.shouldSideBeRendered(state, world, pos, side);
    }
}
