package mctmods.resourcedatapackloader.common.stages;

import mctmods.resourcedatapackloader.common.pack.definitions.PackOptions;
import mctmods.resourcedatapackloader.core.integration.gamestages.GameStagesLink;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.ModList;

public final class Stages {
    private static final String GAME_STAGES = "gamestages";

    private Stages() {}

    private static boolean viaGameStages() { return ModList.get().isLoaded(GAME_STAGES) && !"tags".equals(PackOptions.stagesProvider()); }

    public static boolean has(Player player, String stage) { return viaGameStages() ? GameStagesLink.has(player, stage) : player.getTags().contains(stage); }

    public static void add(Player player, String stage) {
        if (viaGameStages()) { GameStagesLink.add(player, stage); }
        else { player.addTag(stage); }
    }

    public static void remove(Player player, String stage) {
        if (viaGameStages()) { GameStagesLink.remove(player, stage); }
        else { player.removeTag(stage); }
    }

    public static Set<String> all(Player player) { return viaGameStages() ? GameStagesLink.all(player) : new HashSet<>(player.getTags()); }
}
