package mctmods.resourcedatapackloader.common.blocks.shape;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Objects;
import javax.annotation.Nonnull;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ContentStairsBlock extends BlockStairs implements IContentBlock {
    public static final int MAX_VARIANTS = 1;
    private final BlockDef def;

    public static ContentStairsBlock create(BlockDef def) { return new ContentStairsBlock(def, model(def)); }

    protected ContentStairsBlock(BlockDef def, IBlockState model) {
        super(model);
        this.def = def;
        ContentSetup.applyNamed(this, def);
    }

    private static IBlockState model(BlockDef def) {
        Block block = ContentStates.block(def.modelBlock, def.registryName);
        return block == null ? Objects.requireNonNull(Blocks.STONE).getDefaultState() : ContentStates.of(block, def.modelMeta);
    }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override @Nullable public ItemBlock createItem() { return new ItemBlock(this); }
}
