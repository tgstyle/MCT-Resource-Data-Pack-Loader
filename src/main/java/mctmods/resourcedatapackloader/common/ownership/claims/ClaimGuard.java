package mctmods.resourcedatapackloader.common.ownership.claims;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public final class ClaimGuard {
    private ClaimGuard() {}

    public static int covers(Level level, BlockPos pos) { return coversChunk(level, pos.getX() >> 4, pos.getZ() >> 4); }

    public static int coversChunk(Level level, int chunkX, int chunkZ) {
        if (!(level instanceof ServerLevel served) || !ClaimSettings.any()) { return 0; }
        int owner = ClaimIndex.obtain(served).ownerAt(chunkX, chunkZ);
        return owner != 0 && ClaimSettings.yieldsAt(served, chunkX, chunkZ) ? 0 : owner;
    }

    public static boolean passes(ServerPlayer player, Level level, BlockPos pos) {
        int claim = covers(level, pos);
        return claim == 0 || ClaimOwners.passes(player, claim);
    }

    public static boolean refusesGriefing(Entity mob) { return ClaimSettings.protectMobGriefing() && ClaimSettings.mobGriefingAt() != ClaimSettings.GriefingAt.BLOCK && claimedAgainst(mob, mob.blockPosition()); }

    public static boolean refusesGriefing(Entity mob, BlockPos pos) {
        if (!ClaimSettings.protectMobGriefing()) { return false; }
        ClaimSettings.GriefingAt at = ClaimSettings.mobGriefingAt();
        return at != ClaimSettings.GriefingAt.BLOCK && claimedAgainst(mob, mob.blockPosition()) || at != ClaimSettings.GriefingAt.MOB && claimedAgainst(mob, pos);
    }

    private static boolean claimedAgainst(Entity mob, BlockPos pos) {
        int claim = covers(mob.level(), pos);
        return claim != 0 && !(ClaimSettings.mobGriefingOwners() && ClaimOwners.mobTeamHolds(mob, claim));
    }

    public static boolean sameOwnerAcross(Level level, BlockPos from, BlockPos to) {
        int target = covers(level, to);
        return target == 0 || target == covers(level, from);
    }

    private static boolean claimless(Level level) { return !(level instanceof ServerLevel served) || ClaimIndex.obtain(served).isEmpty(); }

    public static boolean fluidMayFlow(Level level, BlockPos from, BlockPos to) { return ClaimSettings.fluidsOpen() || claimless(level) || sameOwnerAcross(level, from, to); }

    public static boolean fireMaySpread(Level level, BlockPos from, BlockPos to) { return !ClaimSettings.protectFire() || claimless(level) || sameOwnerAcross(level, from, to); }

    public static boolean pistonMayMove(Level level, BlockPos piston, BlockPos firstBlock, Direction direction, List<BlockPos> moved, List<BlockPos> destroyed) {
        if (!ClaimSettings.protectPistons() || claimless(level)) { return true; }
        BlockPos next = piston.relative(direction);
        if (!sameOwnerAcross(level, piston, next.equals(firstBlock) ? next : piston.relative(direction.getOpposite()))) { return false; }
        for (BlockPos pos : moved) {
            if (!sameOwnerAcross(level, piston, pos) || !sameOwnerAcross(level, piston, pos.relative(direction))) { return false; }
        }
        for (BlockPos pos : destroyed) {
            if (!sameOwnerAcross(level, piston, pos)) { return false; }
        }
        return true;
    }
}
