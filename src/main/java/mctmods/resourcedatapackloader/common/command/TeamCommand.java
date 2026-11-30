package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class TeamCommand {
    private static final List<String> ACTIONS = Arrays.asList("list", "members", "join", "leave", "vote", "claim", "set", "remove");

    private TeamCommand() {}

    static boolean run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length >= 2 && "members".equals(args[1])) {
            if (args.length > 3) { throw new WrongUsageException(usage); }
            members(sender, args.length == 3 ? args[2] : null);
            return true;
        }
        if (args.length == 4 && "join".equals(args[1])) {
            put(server, sender, args[2], args[3]);
            return true;
        }
        if (args.length >= 2 && ("set".equals(args[1]) || "remove".equals(args[1]))) {
            assign(server, sender, args, usage);
            return true;
        }
        return false;
    }

    private static void assign(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        boolean set = "set".equals(args[1]);
        if (args.length < 3 || args.length > (set ? 4 : 3)) { throw new WrongUsageException(usage); }
        if (!sender.canUseCommand(ServerCommands.OPERATOR, CommandShared.NAME)) { throw new CommandException(Lang.tr(sender, "rdpl.command.notallowed")); }
        EntityPlayerMP player = CommandBase.getPlayer(server, sender, args[2]);
        if (!set) {
            boolean left = ContentTeams.stand(player);
            CommandShared.send(sender, left ? TextFormatting.GREEN : TextFormatting.RED, Lang.tr(sender, left ? "rdpl.team.remove.ok" : "rdpl.team.remove.none", player.getName()));
            return;
        }
        if (args.length == 4) { put(server, sender, args[3], args[2]); }
        else { balance(sender, player); }
    }

    private static void balance(ICommandSender sender, EntityPlayerMP player) throws CommandException {
        TeamDef wanted = ContentTeams.smallest(player.world);
        if (wanted == null) { throw new CommandException(Lang.tr(sender, "rdpl.team.join.balance")); }
        ContentTeams.take(player, wanted);
        CommandShared.send(sender, wanted.color, Lang.tr(sender, "rdpl.team.join.other", player.getName(), wanted.displayName));
    }

    private static void members(ICommandSender sender, String side) throws CommandException {
        Collection<TeamDef> shown = ContentTeams.all().values();
        if (side != null) {
            TeamDef named = ContentTeams.named(side);
            if (named == null) { throw new CommandException(Lang.tr(sender, "rdpl.team.join.unknown", side)); }
            shown = Collections.singletonList(named);
        }
        for (TeamDef def : shown) {
            List<String> names = new ArrayList<>();
            for (ScorePlayerTeam held : sender.getEntityWorld().getScoreboard().getTeams()) {
                if (!def.name.equals(held.getName())) { continue; }
                for (String member : held.getMembershipCollection()) {
                    if (!ContentTeams.entityMember(member)) { names.add(member); }
                }
            }
            Collections.sort(names);
            CommandShared.send(sender, def.color, names.isEmpty() ? Lang.tr(sender, "rdpl.team.members.none", def.displayName) : Lang.tr(sender, "rdpl.team.members", def.displayName, names.size(), String.join(", ", names)));
        }
    }

    private static void put(MinecraftServer server, ICommandSender sender, String side, String who) throws CommandException {
        if (!sender.canUseCommand(ServerCommands.OPERATOR, CommandShared.NAME)) { throw new CommandException(Lang.tr(sender, "rdpl.command.notallowed")); }
        EntityPlayerMP player = CommandBase.getPlayer(server, sender, who);
        TeamDef wanted = ContentTeams.named(side);
        if (wanted == null) { throw new CommandException(Lang.tr(sender, "rdpl.team.join.unknown", side)); }
        if (!wanted.joinable) { throw new CommandException(Lang.tr(sender, "rdpl.team.join.closed", wanted.name)); }
        ContentTeams.take(player, wanted);
        CommandShared.send(sender, wanted.color, Lang.tr(sender, "rdpl.team.join.other", player.getName(), wanted.displayName));
    }

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        if (args.length == 3 && "join".equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, ContentTeams.joinableNames()); }
        if (args.length == 3 && "members".equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, new ArrayList<>(ContentTeams.all().keySet())); }
        if (args.length == 3 && ("set".equals(args[1]) || "remove".equals(args[1]))) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        if (args.length == 4 && "set".equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, ContentTeams.joinableNames()); }
        if (args.length == 3 && "vote".equals(args[1]) || args.length == 4 && "join".equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        return Collections.emptyList();
    }
}
