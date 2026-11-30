package mctmods.resourcedatapackloader.common.portals;

import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.util.entity.Standing;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.server.MinecraftServer;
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
        return !team.isEmpty() && team.equals(teamOf(world, owner));
    }

    private static String teamOf(World world, UUID owner) {
        MinecraftServer server = world.getMinecraftServer();
        if (server == null) { return ""; }
        GameProfile profile = server.getPlayerProfileCache().getProfileByUUID(owner);
        if (profile == null) { return ""; }
        ScorePlayerTeam held = ContentTeams.teamOf(world, profile.getName());
        return held == null ? "" : held.getName();
    }
}
