package mctmods.resourcedatapackloader.core.integration;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimOwners;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimSettings;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ClaimProbe {
    public static final String CLAIMED = "rdpl.probe.claimed";
    public static final String UNCLAIMED = "rdpl.probe.unclaimed";
    public static final String HARDNESS = "rdpl.probe.hardness";
    public static final String UNBREAKABLE = "rdpl.probe.unbreakable";

    private ClaimProbe() {}

    public static boolean claimsActive() { return ClaimSettings.any(); }

    public static boolean hardnessActive() { return !ContentHardness.idle(); }

    public static boolean isClaimed(World world, BlockPos pos) { return ClaimGuard.covers(world, pos) != 0; }

    public static String ownerLabel(World world, BlockPos pos) {
        int claim = ClaimGuard.covers(world, pos);
        return claim == 0 ? "" : ClaimOwners.labelOf(world.getMinecraftServer(), claim);
    }

    public static float hardness(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        float base = state.getBlockHardness(world, pos);
        return base < 0.0F ? base : base * ContentHardness.miningAt(state, player, pos.getX(), pos.getY(), pos.getZ());
    }

    public static String number(float value) { return Float.toString(Math.round(value * 100.0F) / 100.0F); }
}
