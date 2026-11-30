package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.scoring.ContentRoundAdmin;
import mctmods.resourcedatapackloader.common.scoring.RoundSay;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class RoundCommand {
    private static final List<String> ACTIONS = Arrays.asList("start", "reset", "vote", "end", "scores");

    private RoundCommand() {}

    static boolean handles(String[] args) { return args.length == 2 && "round".equals(args[0]) && ("end".equals(args[1]) || "scores".equals(args[1])); }

    static void run(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if ("scores".equals(args[1])) {
            scores(server, sender);
            return;
        }
        if (!sender.canUseCommand(ServerCommands.OPERATOR, CommandShared.NAME)) { throw new CommandException(Lang.tr(sender, "rdpl.command.notallowed")); }
        RoundSay said = ContentRoundAdmin.end();
        CommandShared.send(sender, said.good ? TextFormatting.GREEN : TextFormatting.RED, Lang.tr(sender, said.key, said.args));
    }

    private static void scores(MinecraftServer server, ICommandSender sender) {
        for (Map.Entry<TeamDef, String> row : ContentRoundAdmin.scores(server).entrySet()) {
            CommandShared.send(sender, row.getKey().color, Lang.tr(sender, "rdpl.round.scores.team", row.getKey().displayName, row.getValue()));
        }
    }

    static List<String> complete(String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        if (args.length == 3 && "vote".equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, Arrays.asList("yes", "no")); }
        return Collections.emptyList();
    }
}
