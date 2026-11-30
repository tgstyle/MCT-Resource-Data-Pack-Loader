package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class ScriptDataCommand {
    private static final String WORLD = "world";
    private static final String PLAYER = "player";
    private static final String TEAM = "team";
    private static final String GET = "get";
    private static final String REMOVE = "remove";
    private static final String CLEAR = "clear";
    private static final List<String> VERBS = Arrays.asList("list", GET, REMOVE, CLEAR);
    private static final List<String> SCOPES = Arrays.asList(WORLD, PLAYER, TEAM);

    private ScriptDataCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length < 3 || !VERBS.contains(args[1]) || !SCOPES.contains(args[2])) { throw new WrongUsageException(usage); }
        String verb = args[1];
        String scope = args[2];
        boolean named = !WORLD.equals(scope);
        boolean keyed = GET.equals(verb) || REMOVE.equals(verb);
        if (named && args.length < 4 || args.length != (named ? 4 : 3) + (keyed ? 1 : 0)) { throw new WrongUsageException(usage); }
        ScriptData data = ScriptData.get(sender.getEntityWorld());
        if (data == null) { throw new CommandException(Lang.tr(sender, "rdpl.command.scriptdata.nodata")); }
        String label = named ? scope + " " + args[3] : scope;
        EntityPlayerMP player = PLAYER.equals(scope) ? CommandBase.getPlayer(server, sender, args[3]) : null;
        if (TEAM.equals(scope) && ContentTeams.named(args[3]) == null) { throw new CommandException(Lang.tr(sender, "rdpl.team.join.unknown", args[3])); }
        if (CLEAR.equals(verb)) {
            data.clear(TEAM.equals(scope) ? "team:" + args[3] : scope, player);
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.scriptdata.cleared", label));
            return;
        }
        ScriptData.View view = WORLD.equals(scope) ? data.world() : player != null ? data.player(player) : data.team(args[3]);
        if (!keyed) {
            List<String> keys = view.keys();
            CommandShared.send(sender, keys.isEmpty() ? TextFormatting.GRAY : TextFormatting.GREEN, keys.isEmpty() ? Lang.tr(sender, "rdpl.command.scriptdata.none", label) : Lang.tr(sender, "rdpl.command.scriptdata.keys", label, keys.size(), String.join(", ", keys)));
            return;
        }
        String key = args[args.length - 1];
        if (!view.has(key)) { throw new CommandException(Lang.tr(sender, "rdpl.command.scriptdata.missing", key, label)); }
        if (GET.equals(verb)) {
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.scriptdata.value", key, label, String.valueOf(view.get(key))));
            return;
        }
        view.remove(key);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.scriptdata.removed", key, label));
    }

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, VERBS); }
        if (args.length == 3) { return CommandBase.getListOfStringsMatchingLastWord(args, SCOPES); }
        String verb = args[1];
        boolean keyed = GET.equals(verb) || REMOVE.equals(verb);
        if (args.length == 4 && PLAYER.equals(args[2])) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        if (args.length == 4 && TEAM.equals(args[2])) { return CommandBase.getListOfStringsMatchingLastWord(args, new ArrayList<>(ContentTeams.all().keySet())); }
        if (!keyed || args.length != (WORLD.equals(args[2]) ? 4 : 5)) { return Collections.emptyList(); }
        ScriptData data = ScriptData.get(server.getWorld(0));
        if (data == null) { return Collections.emptyList(); }
        if (WORLD.equals(args[2])) { return CommandBase.getListOfStringsMatchingLastWord(args, data.world().keys()); }
        if (TEAM.equals(args[2])) { return CommandBase.getListOfStringsMatchingLastWord(args, data.team(args[3]).keys()); }
        EntityPlayerMP player = server.getPlayerList().getPlayerByUsername(args[3]);
        return player == null ? Collections.emptyList() : CommandBase.getListOfStringsMatchingLastWord(args, data.player(player).keys());
    }
}
