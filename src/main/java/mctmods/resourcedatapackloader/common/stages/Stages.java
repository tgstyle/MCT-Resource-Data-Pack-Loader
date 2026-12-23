package mctmods.resourcedatapackloader.common.stages;

import mctmods.resourcedatapackloader.common.pack.definitions.PackOptions;
import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;
import mctmods.resourcedatapackloader.core.integration.gamestages.GameStagesLink;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.Loader;

public final class Stages {
    private static final String GAME_STAGES = "gamestages";

    private Stages() {}

    public static boolean viaGameStages() { return Loader.isModLoaded(GAME_STAGES) && !"tags".equals(PackOptions.stagesProvider()); }

    public static void carryTags(EntityPlayer from, EntityPlayer to) {
        if (viaGameStages()) { return; }
        for (String tag : from.getTags()) { to.addTag(tag); }
    }

    public static boolean has(EntityPlayer player, String stage) { return viaGameStages() ? GameStagesLink.has(player, stage) : player.getTags().contains(stage); }

    public static void add(EntityPlayer player, String stage) {
        if (viaGameStages()) { GameStagesLink.add(player, stage); }
        else if (!player.getTags().contains(stage) && player.addTag(stage)) { changed(player, stage, true); }
    }

    public static void remove(EntityPlayer player, String stage) {
        if (viaGameStages()) { GameStagesLink.remove(player, stage); }
        else if (player.removeTag(stage)) { changed(player, stage, false); }
    }

    private static void changed(EntityPlayer player, String stage, boolean added) { if (player instanceof EntityPlayerMP) { ScriptPlayerEvents.stageChanged((EntityPlayerMP) player, stage, added); } }

    public static Set<String> all(EntityPlayer player) { return viaGameStages() ? GameStagesLink.all(player) : new HashSet<>(player.getTags()); }
}
