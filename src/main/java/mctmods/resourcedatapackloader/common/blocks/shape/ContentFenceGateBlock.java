package mctmods.resourcedatapackloader.common.blocks.shape;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ContentFenceGateBlock extends BlockFenceGate implements IContentBlock {
    public static final int MAX_VARIANTS = 1;
    private final BlockDef def;

    public ContentFenceGateBlock(BlockDef def) {
        super(BlockPlanks.EnumType.OAK);
        this.def = def;
        ContentSetup.material(this, def);
        ContentSetup.applyNamed(this, def);
    }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override @Nullable public ItemBlock createItem() { return new ItemBlock(this); }

    @Override public float getExplosionResistance(@Nonnull World world, @Nonnull BlockPos pos, Entity exploder, @Nonnull Explosion explosion) { return ContentSetup.resistanceOf(def, def.at(0)); }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def.renderLayer; }
}
