package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class IntroCommand {
    private static final String NOW = "now";

    private IntroCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        boolean now = args.length > 1 && NOW.equals(args[args.length - 1]);
        int words = now ? args.length - 1 : args.length;
        if (words > 2) { throw new WrongUsageException(usage); }
        if (!ContentIntroPlay.enabled()) { throw new CommandException(Lang.tr(sender, "rdpl.command.intronone")); }
        boolean named = words == 2;
        if (!named && !(sender instanceof EntityPlayerMP)) { throw new CommandException(Lang.tr(sender, "rdpl.command.introplayer")); }
        EntityPlayerMP player = named ? CommandBase.getPlayer(server, sender, args[1]) : (EntityPlayerMP) sender;
        if (player != sender && !sender.canUseCommand(ServerCommands.OPERATOR, CommandShared.NAME)) { throw new CommandException(Lang.tr(sender, "rdpl.command.notallowed")); }
        if (now) {
            if (!ContentIntroPlay.play(player)) { throw new CommandException(Lang.tr(sender, "rdpl.command.introcannot", player.getName())); }
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.introplaying", player.getName()));
            return;
        }
        ContentIntroPlay.replay(player);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, player == sender ? "rdpl.command.introagain" : "rdpl.command.introagainfor", player.getName()));
    }

    static List<String> complete(MinecraftServer server, ICommandSender sender, String[] args) {
        if (args.length == 2) {
            List<String> options = new ArrayList<>();
            options.add(NOW);
            if (sender.canUseCommand(ServerCommands.OPERATOR, CommandShared.NAME)) { Collections.addAll(options, server.getOnlinePlayerNames()); }
            return CommandBase.getListOfStringsMatchingLastWord(args, options);
        }
        if (args.length == 3 && !NOW.equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, Collections.singletonList(NOW)); }
        return Collections.emptyList();
    }
}
