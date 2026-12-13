package mctmods.resourcedatapackloader.client.scripts;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;

public final class ClientPlayerView {
    private final LocalPlayer player;

    ClientPlayerView(LocalPlayer player) { this.player = player; }

    public String getName() { return player.getGameProfile().getName(); }

    public double getHealth() { return player.getHealth(); }

    public double getX() { return player.getX(); }

    public double getY() { return player.getY(); }

    public double getZ() { return player.getZ(); }

    public BlockPos getPos() { return player.blockPosition(); }

    public ItemStack getHeldItem() { return player.getMainHandItem().copy(); }

    public String getDimension() { return player.level().dimension().location().toString(); }
}
