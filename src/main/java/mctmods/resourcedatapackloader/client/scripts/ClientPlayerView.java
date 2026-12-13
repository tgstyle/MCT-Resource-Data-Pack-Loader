package mctmods.resourcedatapackloader.client.scripts;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientPlayerView {
    private final EntityPlayer player;

    ClientPlayerView(EntityPlayer player) { this.player = player; }

    public String getName() { return player.getName(); }

    public double getHealth() { return player.getHealth(); }

    public double getX() { return player.posX; }

    public double getY() { return player.posY; }

    public double getZ() { return player.posZ; }

    public BlockPos getPos() { return new BlockPos(player); }

    public ItemStack getHeldItem() { return player.getHeldItemMainhand().copy(); }

    public int getDimension() { return player.world.provider.getDimension(); }
}
