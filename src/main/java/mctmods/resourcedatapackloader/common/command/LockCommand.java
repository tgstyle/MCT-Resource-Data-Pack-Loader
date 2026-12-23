package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class LockCommand {
    private static final int SHOWN = 10;

    private LockCommand() {}

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        return Collections.emptyList();
    }

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length > 2) { throw new WrongUsageException(usage); }
        if (!RecipeLocks.any()) {
            CommandShared.send(sender, TextFormatting.YELLOW, Lang.tr(sender, "rdpl.command.locksnone"));
            return;
        }
        EntityPlayerMP player = args.length > 1 ? CommandBase.getPlayer(server, sender, args[1]) : CommandBase.getCommandSenderAsPlayer(sender);
        Set<String> open = new TreeSet<>(ContentItemLocks.open(player));
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.locksopen", player.getName(), open.size(), ContentItemLocks.count()));
        if (!open.isEmpty()) { CommandShared.send(sender, TextFormatting.WHITE, "  " + String.join(", ", open)); }
        Set<String> barred = new TreeSet<>(RecipeLocks.barred(player));
        barred.removeIf(RecipeLocks::marksOutput);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.locksbarred", barred.size()));
        List<String> shown = new ArrayList<>(barred);
        if (!shown.isEmpty()) { CommandShared.send(sender, TextFormatting.WHITE, "  " + String.join(", ", shown.subList(0, Math.min(SHOWN, shown.size()))) + (shown.size() > SHOWN ? Lang.tr(sender, "rdpl.command.locksmore", shown.size() - SHOWN) : "")); }
    }
}
