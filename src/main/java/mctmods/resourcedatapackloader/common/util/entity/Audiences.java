package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimOwners;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

public final class Audiences {
    public static final String PLAYER = "player";
    public static final String TEAM = "team";
    public static final String DIMENSION = "dimension";
    public static final String EVERYONE = "everyone";
    public static final String CLAIM = "claim";
    public static final List<String> ALL = List.of(PLAYER, TEAM, DIMENSION, EVERYONE, CLAIM);

    private Audiences() {}

    public static List<ServerPlayer> of(String audience, @Nullable ServerPlayer subject, Level level, BlockPos pos) {
        MinecraftServer server = level.getServer();
        if (PLAYER.equals(audience) || server == null) { return subject == null ? List.of() : List.of(subject); }
        int handle = CLAIM.equals(audience) ? ClaimGuard.covers(level, pos) : 0;
        if (CLAIM.equals(audience) && handle == 0) { return List.of(); }
        String team = subject == null ? "" : Standing.teamOf(subject);
        Level around = subject == null ? level : subject.level();
        List<ServerPlayer> shown = new ArrayList<>();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (DIMENSION.equals(audience) && !player.level().dimension().equals(around.dimension())) { continue; }
            if (TEAM.equals(audience) && (team.isEmpty() ? player != subject : !team.equals(Standing.teamOf(player)))) { continue; }
            if (CLAIM.equals(audience) && !ClaimOwners.isMember(player, handle)) { continue; }
            shown.add(player);
        }
        return shown;
    }

    public static String claimLabel(Level level, BlockPos pos) {
        MinecraftServer server = level.getServer();
        int handle = server == null ? 0 : ClaimGuard.covers(level, pos);
        return handle == 0 ? "" : ClaimOwners.labelOf(server, handle);
    }
}
