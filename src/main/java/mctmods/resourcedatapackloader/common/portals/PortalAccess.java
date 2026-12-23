package mctmods.resourcedatapackloader.common.portals;

import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class PortalAccess {
    private PortalAccess() {}

    public static boolean admits(ServerLevel level, BlockPos pos, PortalDef portal, ServerPlayer player) {
        if (portal.everyone()) { return true; }
        UUID owner = PortalStorage.owner(level, pos);
        if (owner == null || owner.equals(player.getUUID())) { return true; }
        if (!portal.teamWide()) { return false; }
        String team = Standing.teamOf(player);
        return !team.isEmpty() && team.equals(Standing.teamOf(level, owner));
    }
}
