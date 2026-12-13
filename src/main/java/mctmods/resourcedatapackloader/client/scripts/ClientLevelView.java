package mctmods.resourcedatapackloader.client.scripts;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientLevelView {
    private final World world;

    ClientLevelView(World world) { this.world = world; }

    public int getDimension() { return world.provider.getDimension(); }

    public long getTime() { return world.getTotalWorldTime(); }

    public IBlockState getBlockState(int x, int y, int z) { return world.getBlockState(new BlockPos(x, y, z)); }

    public IBlockState getBlockState(BlockPos pos) { return world.getBlockState(pos); }

    public String getBiome(int x, int y, int z) { return String.valueOf(world.getBiome(new BlockPos(x, y, z)).getRegistryName()); }
}
