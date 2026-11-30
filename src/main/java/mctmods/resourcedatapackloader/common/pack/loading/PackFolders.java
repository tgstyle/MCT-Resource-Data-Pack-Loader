package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.core.config.Config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class PackFolders {
    public static final List<String> SWITCHABLE = Collections.unmodifiableList(Arrays.asList(PackManager.CARRIES, PackManager.CAVEREGIONS, PackManager.COMMAND_GUARDS, PackManager.COMMANDS, PackManager.DICE, PackManager.DIETS, PackManager.DUNGEONS, PackManager.DUNGEONTHEMES, PackManager.EXPOSURES, PackManager.FLOWER_SPREADS, PackManager.GAMERULES, PackManager.GAMES, PackManager.HARVESTS, PackManager.HEARTS, PackManager.HURT_RULES, PackManager.LEAF_DECAY, PackManager.ORDERS, PackManager.PAIRED_DOORS, PackManager.PORTALFRAMES, PackManager.RAIDS, PackManager.RANKS, PackManager.RECIPE_LOCKS, PackManager.SCHEDULES, PackManager.SCRIPTS, PackManager.SLEEPING, PackManager.SPAWN_LOCKS, PackManager.SPAWN_SWAPS, PackManager.TABS, PackManager.TEAMS, "tree_growth", PackManager.ZONES));

    private PackFolders() {}

    public static boolean off(String folder) {
        int slash = folder.indexOf('/');
        String name = slash < 0 ? folder : folder.substring(0, slash);
        return SWITCHABLE.contains(name) && listed().contains(name);
    }

    public static List<String> listed() {
        List<String> names = new ArrayList<>();
        for (String entry : Config.content.foldersOff) { names.add(entry.trim().toLowerCase(Locale.ROOT)); }
        return names;
    }
}
