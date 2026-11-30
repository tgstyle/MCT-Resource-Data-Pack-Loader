package mctmods.resourcedatapackloader.common.board;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimOwners;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BoardAccess {
    private BoardAccess() {}

    public static boolean allows(EntityPlayerMP player, BoardGame game, BoardRules rules, int square) {
        if (!rules.fakePlayers && ClaimOwners.isFake(player)) { return false; }
        if (rules.reach > 0 && !(game.in(player.dimension) && player.getDistanceSq(game.x, game.y, game.z) <= (double) rules.reach * rules.reach)) { return false; }
        World world = rules.respectsClaims ? ContentBoards.world(player.server, game) : null;
        return !rules.respectsClaims || world != null && ClaimGuard.passes(player, world, new BlockPos(game.x + rules.file(square), game.y, game.z + rules.rank(square)));
    }
}
