package mctmods.resourcedatapackloader.core.integration.gamestages;

import java.util.HashSet;
import java.util.Set;
import net.darkhax.gamestages.GameStageHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public final class GameStagesLink {
    private GameStagesLink() {}

    public static boolean has(EntityPlayer player, String stage) { return GameStageHelper.hasStage(player, stage); }

    public static void add(EntityPlayer player, String stage) {
        GameStageHelper.addStage(player, stage);
        sync(player);
    }

    public static void remove(EntityPlayer player, String stage) {
        GameStageHelper.removeStage(player, stage);
        sync(player);
    }

    public static Set<String> all(EntityPlayer player) { return new HashSet<>(GameStageHelper.getPlayerData(player).getStages()); }

    private static void sync(EntityPlayer player) {
        if (player instanceof EntityPlayerMP) { GameStageHelper.syncPlayer((EntityPlayerMP) player); }
    }
}
