package mctmods.resourcedatapackloader.common.stages;

import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class Stages {
    private Stages() {}

    public static void carryTags(Player from, Player to) {
        for (String tag : from.entityTags()) { to.addTag(tag); }
    }

    public static boolean has(Player player, String stage) { return player.entityTags().contains(stage); }

    public static void add(Player player, String stage) { if (player.addTag(stage)) { changed(player, stage, true); } }

    public static void remove(Player player, String stage) { if (player.removeTag(stage)) { changed(player, stage, false); } }

    private static void changed(Player player, String stage, boolean added) { if (player instanceof ServerPlayer server) { ScriptPlayerEvents.stageChanged(server, stage, added); } }

    public static Set<String> all(Player player) { return new HashSet<>(player.entityTags()); }
}
