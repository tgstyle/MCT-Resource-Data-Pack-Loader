package mctmods.resourcedatapackloader.common.util.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public final class Footing {
    private Footing() {}

    public static IBlockState under(Entity entity) {
        BlockPos pos = new BlockPos(MathHelper.floor(entity.posX), MathHelper.floor(entity.posY - 0.2F), MathHelper.floor(entity.posZ));
        IBlockState state = entity.world.getBlockState(pos);
        if (state.getMaterial() != Material.AIR) { return state; }
        IBlockState below = entity.world.getBlockState(pos.down());
        Block block = below.getBlock();
        return block instanceof BlockFence || block instanceof BlockWall || block instanceof BlockFenceGate ? below : state;
    }
}
