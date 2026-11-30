package mctmods.resourcedatapackloader.common.command;

import java.util.HashMap;
import java.util.Map;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimCommand;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimSettings;
import mctmods.resourcedatapackloader.core.config.Config;

final class CommandLevels {
    private static final String KEY = "commandLevels";
    private static final String WEIGHT = "weight";
    private static final String WEIGHT_OWN = "weight own";
    private static final String TALK = "talk";
    private static final String TALK_OPEN = "talk open";
    private static final Map<String, Integer> DEFAULTS = new HashMap<>();

    static {
        for (String name : new String[] {"card", "data", "portway", "environment", "season", "portal", TALK_OPEN}) { DEFAULTS.put(name, 2); }
        for (String name : new String[] {"intro", "team", "round", "game", "sneak", TALK, WEIGHT_OWN}) { DEFAULTS.put(name, 0); }
    }

    private CommandLevels() {}

    static String entryFor(String[] args) {
        if (WEIGHT.equals(args[0]) && args.length == 1) { return WEIGHT_OWN; }
        if (TALK.equals(args[0]) && TalkCommand.opens(args)) { return TALK_OPEN; }
        return args[0];
    }

    static int of(String[] args) { return named(entryFor(args)); }

    static int named(String entry) {
        int fallback = ServerCommands.OPERATOR;
        if (DEFAULTS.containsKey(entry)) { fallback = DEFAULTS.get(entry); }
        else if (ClaimCommand.handles(entry)) { fallback = ClaimSettings.commandLevel(); }
        return ServerCommands.listedLevel(KEY, Config.commands.commandLevels, entry, fallback);
    }
}
