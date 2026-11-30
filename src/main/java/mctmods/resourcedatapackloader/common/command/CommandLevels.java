package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.locate.ContentStructureSearch;
import mctmods.resourcedatapackloader.core.config.Config;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.commands.CommandSourceStack;

final class CommandLevels {
    static final String WEIGHT = "weight";
    static final String WEIGHT_OWN = "weight own";
    private static final String KEY = "commandLevels";
    private static final Map<String, Integer> DEFAULTS = new HashMap<>();

    static {
        for (String name : new String[] {"card", "data", "portway", "environment", "season", "portal", "talk open"}) { DEFAULTS.put(name, CommandShared.MODERATOR); }
        for (String name : new String[] {"intro", "team", "round", "game", "sneak", "talk", WEIGHT_OWN}) { DEFAULTS.put(name, 0); }
    }

    private CommandLevels() {}

    static int named(String entry) { return ContentStructureSearch.listedLevel(KEY, Config.commands.commandLevels(), entry, DEFAULTS.getOrDefault(entry, CommandShared.OPERATOR)); }

    static LiteralArgumentBuilder<CommandSourceStack> gate(String entry, LiteralArgumentBuilder<CommandSourceStack> root) { return root.requires(source -> CommandShared.allowed(source, named(entry))); }
}
