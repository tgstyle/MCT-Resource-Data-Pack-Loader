package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.exposures.ContentExposures;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.util.text.Lang;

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

final class StateCommand {
    private static final String GET = "get";
    private static final String RESET = "reset";
    private static final String DIET = "diet";
    private static final String HEARTS = "hearts";
    private static final List<String> ACTIONS = Arrays.asList(GET, RESET);

    private StateCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length < 2 || args.length > 3) { throw new WrongUsageException(usage); }
        String verb = args.length == 3 ? args[2] : GET;
        if (!ACTIONS.contains(verb)) { throw new WrongUsageException(usage); }
        EntityPlayerMP player = CommandBase.getPlayer(server, sender, args[1]);
        boolean reset = RESET.equals(verb);
        if (DIET.equals(args[0])) { diet(sender, player, reset); }
        else if (HEARTS.equals(args[0])) { hearts(sender, player, reset); }
        else { exposure(sender, player, reset); }
    }

    private static void diet(ICommandSender sender, EntityPlayerMP player, boolean reset) throws CommandException {
        if (!ContentDiet.loaded()) { throw new CommandException(Lang.tr(sender, "rdpl.command.state.diet.none")); }
        if (reset) { ContentDiet.reset(player); }
        String key = reset ? "rdpl.command.state.diet.reset" : "rdpl.command.state.diet.get";
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, key, player.getName(), ContentDiet.distinct(player), ContentDiet.eatenEver(player)));
    }

    private static void hearts(ICommandSender sender, EntityPlayerMP player, boolean reset) {
        if (reset) { ContentHearts.reset(player); }
        String key = reset ? "rdpl.command.state.hearts.reset" : "rdpl.command.state.hearts.get";
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, key, player.getName(), ContentHearts.hearts(player), player.getMaxHealth() / 2.0F));
    }

    private static void exposure(ICommandSender sender, EntityPlayerMP player, boolean reset) throws CommandException {
        if (!ContentExposures.enabled()) { throw new CommandException(Lang.tr(sender, "rdpl.command.state.exposure.none")); }
        if (reset) {
            ContentExposures.reset(player);
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.state.exposure.reset", player.getName()));
            return;
        }
        for (ExposureDef def : ContentRegistry.exposures()) {
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.state.exposure.get", player.getName(), def.name, ContentExposures.levelOf(def, player), def.levels.size()));
        }
    }

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        if (args.length == 3) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        return Collections.emptyList();
    }
}
