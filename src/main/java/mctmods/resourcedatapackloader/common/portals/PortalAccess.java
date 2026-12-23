package mctmods.resourcedatapackloader.common.portals;

import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class PortalAccess {
    private PortalAccess() {}

    public static boolean admits(World world, BlockPos pos, PortalDef portal, EntityPlayer player) {
        if (portal.everyone()) { return true; }
        UUID owner = PortalStorage.owner(world, pos);
        if (owner == null || owner.equals(player.getUniqueID())) { return true; }
        if (!portal.teamWide()) { return false; }
        String team = Standing.teamOf(player);
        return !team.isEmpty() && team.equals(Standing.teamOf(world, owner));
    }
}
