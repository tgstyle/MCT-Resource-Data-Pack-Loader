package mctmods.resourcedatapackloader.common.board;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimOwners;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class BoardAccess {
    private BoardAccess() {}

    private static boolean near(ServerPlayer player, BoardGame game, int reach) { return game.dimension.equals(player.level().dimension().identifier().toString()) && player.distanceToSqr(game.x, game.y, game.z) <= (double) reach * reach; }

    public static boolean allows(ServerPlayer player, BoardGame game, BoardRules rules, int square) {
        if (!rules.fakePlayers && ClaimOwners.isFake(player)) { return false; }
        if (rules.reach > 0 && !near(player, game, rules.reach)) { return false; }
        if (!rules.respectsClaims) { return true; }
        ServerLevel level = ContentBoards.world(player.level().getServer(), game);
        if (level == null) { return false; }
        int claim = ClaimGuard.covers(level, new BlockPos(game.x + square % rules.files, game.y, game.z + square / rules.files));
        return claim == 0 || ClaimOwners.passes(player, claim);
    }
}
