package mctmods.resourcedatapackloader.common.portals;

import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.PlayerTeam;

public final class PortalAccess {
    private PortalAccess() {}

    public static boolean admits(ServerLevel level, BlockPos pos, PortalDef portal, ServerPlayer player) {
        if (portal.everyone()) { return true; }
        UUID owner = PortalStorage.owner(level, pos);
        if (owner == null || owner.equals(player.getUUID())) { return true; }
        if (!portal.teamWide()) { return false; }
        String team = Standing.teamOf(player);
        return !team.isEmpty() && team.equals(teamOf(level, owner));
    }

    private static String teamOf(ServerLevel level, UUID owner) {
        if (level.getServer().getProfileCache() == null) { return ""; }
        return level.getServer().getProfileCache().get(owner).map(profile -> {
            PlayerTeam held = ContentTeams.teamOf(level.getServer(), profile.getName());
            return held == null ? "" : held.getName();
        }).orElse("");
    }
}
