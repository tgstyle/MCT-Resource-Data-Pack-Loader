package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimOwners;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class Audiences {
    public static final String PLAYER = "player";
    public static final String TEAM = "team";
    public static final String DIMENSION = "dimension";
    public static final String EVERYONE = "everyone";
    public static final String CLAIM = "claim";
    public static final List<String> ALL = Collections.unmodifiableList(Arrays.asList(PLAYER, TEAM, DIMENSION, EVERYONE, CLAIM));

    private Audiences() {}

    public static List<EntityPlayerMP> of(String audience, @Nullable EntityPlayerMP subject, World world, BlockPos pos) {
        MinecraftServer server = world.getMinecraftServer();
        if (PLAYER.equals(audience) || server == null) { return subject == null ? Collections.emptyList() : Collections.singletonList(subject); }
        int handle = CLAIM.equals(audience) ? ClaimGuard.covers(world, pos) : 0;
        if (CLAIM.equals(audience) && handle == 0) { return Collections.emptyList(); }
        String team = subject == null ? "" : Standing.teamOf(subject);
        int dimension = subject == null ? world.provider.getDimension() : subject.dimension;
        List<EntityPlayerMP> shown = new ArrayList<>();
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (DIMENSION.equals(audience) && player.dimension != dimension) { continue; }
            if (TEAM.equals(audience) && (team.isEmpty() ? player != subject : !team.equals(Standing.teamOf(player)))) { continue; }
            if (CLAIM.equals(audience) && !ClaimOwners.isMember(player, handle)) { continue; }
            shown.add(player);
        }
        return shown;
    }

    public static String claimLabel(World world, BlockPos pos) {
        int handle = ClaimGuard.covers(world, pos);
        return handle == 0 ? "" : ClaimOwners.labelOf(world.getMinecraftServer(), handle);
    }
}
