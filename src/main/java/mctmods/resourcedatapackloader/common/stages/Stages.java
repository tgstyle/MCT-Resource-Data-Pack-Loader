package mctmods.resourcedatapackloader.common.stages;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.entity.player.Player;

public final class Stages {
    private Stages() {}

    public static boolean has(Player player, String stage) { return player.entityTags().contains(stage); }

    public static void add(Player player, String stage) { player.addTag(stage); }

    public static void remove(Player player, String stage) { player.removeTag(stage); }

    public static Set<String> all(Player player) { return new HashSet<>(player.entityTags()); }
}
