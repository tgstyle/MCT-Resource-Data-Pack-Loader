package mctmods.resourcedatapackloader.common.ownership.claims;

import mctmods.resourcedatapackloader.common.util.world.Coords;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ClaimGuard {
    private ClaimGuard() {}

    public static int covers(World world, BlockPos pos) { return coversChunk(world, Coords.blockToCube(pos.getX()), Coords.blockToCube(pos.getZ())); }

    public static int coversChunk(World world, int chunkX, int chunkZ) {
        if (world.isRemote || !ClaimSettings.any()) { return 0; }
        ClaimIndex index = ClaimIndex.obtain(world);
        int owner = index.ownerAt(chunkX, chunkZ);
        return owner != 0 && ClaimSettings.yieldsAt(world, chunkX, chunkZ) ? 0 : owner;
    }

    public static boolean passes(EntityPlayer player, World world, BlockPos pos) {
        int claim = covers(world, pos);
        return claim == 0 || ClaimOwners.passes(player, claim);
    }

    public static boolean refusesGriefing(Entity mob) { return ClaimSettings.protectMobGriefing() && ClaimSettings.mobGriefingAt() != ClaimSettings.GriefingAt.BLOCK && claimedAgainst(mob, mob.getPosition()); }

    public static boolean refusesGriefing(Entity mob, BlockPos pos) {
        if (!ClaimSettings.protectMobGriefing()) { return false; }
        ClaimSettings.GriefingAt at = ClaimSettings.mobGriefingAt();
        return at != ClaimSettings.GriefingAt.BLOCK && claimedAgainst(mob, mob.getPosition()) || at != ClaimSettings.GriefingAt.MOB && claimedAgainst(mob, pos);
    }

    private static boolean claimedAgainst(Entity mob, BlockPos pos) {
        int claim = covers(mob.world, pos);
        return claim != 0 && !(ClaimSettings.mobGriefingOwners() && ClaimOwners.mobTeamHolds(mob, claim));
    }

    public static boolean sameOwnerAcross(World world, BlockPos from, BlockPos to) {
        int target = covers(world, to);
        return target == 0 || target == covers(world, from);
    }

    private static boolean claimless(World world) {
        if (world.isRemote) { return true; }
        return ClaimIndex.obtain(world).isEmpty();
    }

    public static boolean fluidMayFlow(World world, BlockPos from, BlockPos to) { return ClaimSettings.fluidsOpen() || claimless(world) || sameOwnerAcross(world, from, to); }

    public static boolean fireMaySpread(World world, BlockPos from, BlockPos to) { return !ClaimSettings.protectFire() || claimless(world) || sameOwnerAcross(world, from, to); }

    public static boolean pistonMayMove(World world, BlockPos piston, BlockPos firstBlock, EnumFacing direction, List<BlockPos> moved, List<BlockPos> destroyed) {
        if (!ClaimSettings.protectPistons() || claimless(world)) { return true; }
        BlockPos next = piston.offset(direction);
        if (!sameOwnerAcross(world, piston, next.equals(firstBlock) ? next : piston.offset(direction.getOpposite()))) { return false; }
        for (BlockPos pos : moved) {
            if (!sameOwnerAcross(world, piston, pos) || !sameOwnerAcross(world, piston, pos.offset(direction))) { return false; }
        }
        for (BlockPos pos : destroyed) {
            if (!sameOwnerAcross(world, piston, pos)) { return false; }
        }
        return true;
    }
}
