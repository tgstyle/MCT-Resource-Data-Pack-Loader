package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;

final class PortalCommand {
    private static final String ALL = "all";
    private static final List<String> ACTIONS = Arrays.asList("list", "forget");

    private PortalCommand() {}

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        if (args.length == 3) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        if (args.length == 4 && "forget".equals(args[1])) {
            List<String> choices = new ArrayList<>();
            choices.add(ALL);
            for (Integer dimension : DimensionManager.getIDs()) { choices.add(String.valueOf(dimension)); }
            return CommandBase.getListOfStringsMatchingLastWord(args, choices);
        }
        return Collections.emptyList();
    }

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length < 3 || args.length > 4) { throw new WrongUsageException(usage); }
        EntityPlayerMP player = CommandBase.getPlayer(server, sender, args[2]);
        if ("list".equals(args[1]) && args.length == 3) { list(server, sender, player); }
        else if ("forget".equals(args[1])) { forget(sender, player, args.length == 4 ? args[3] : ALL); }
        else { throw new WrongUsageException(usage); }
    }

    private static void list(MinecraftServer server, ICommandSender sender, EntityPlayerMP player) {
        Map<Integer, BlockPos> remembered = PortalStorage.remembered(player);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portalremembered", player.getName(), remembered.size()));
        for (Map.Entry<Integer, BlockPos> entry : remembered.entrySet()) { CommandShared.send(sender, TextFormatting.WHITE, Lang.tr(sender, "rdpl.command.portalat", entry.getKey(), spot(entry.getValue()))); }
        for (World world : server.worlds) {
            List<BlockPos> owned = PortalStorage.ownedBy(world, player.getUniqueID());
            if (owned.isEmpty()) { continue; }
            List<String> spots = new ArrayList<>();
            for (BlockPos pos : owned) { spots.add(spot(pos)); }
            CommandShared.send(sender, TextFormatting.WHITE, Lang.tr(sender, "rdpl.command.portalowned", world.provider.getDimension(), owned.size(), String.join("; ", spots)));
        }
    }

    private static void forget(ICommandSender sender, EntityPlayerMP player, String which) throws CommandException {
        Integer dimension = ALL.equals(which) ? null : CommandBase.parseInt(which);
        int removed = PortalStorage.forgetRemembered(player, dimension);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portalforgot", player.getName(), removed));
    }

    private static String spot(BlockPos pos) { return pos.getX() + " " + pos.getY() + " " + pos.getZ(); }
}
