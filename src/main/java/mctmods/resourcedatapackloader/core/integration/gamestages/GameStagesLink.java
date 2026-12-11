package mctmods.resourcedatapackloader.core.integration.gamestages;

import java.util.HashSet;
import java.util.Set;
import net.darkhax.gamestages.GameStageHelper;
import net.darkhax.gamestages.data.IStageData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class GameStagesLink {
    private GameStagesLink() {}

    public static boolean has(Player player, String stage) { return GameStageHelper.hasStage(player, stage); }

    public static void add(Player player, String stage) {
        if (player instanceof ServerPlayer server) {
            GameStageHelper.addStage(server, stage);
        }
    }

    public static void remove(Player player, String stage) {
        if (player instanceof ServerPlayer server) {
            GameStageHelper.removeStage(server, stage);
        }
    }

    public static Set<String> all(Player player) {
        IStageData data = GameStageHelper.getPlayerData(player);
        return data == null ? new HashSet<>() : new HashSet<>(data.getStages());
    }
}
