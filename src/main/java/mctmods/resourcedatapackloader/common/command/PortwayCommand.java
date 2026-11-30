package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayDef;
import mctmods.resourcedatapackloader.common.portways.PortwayCosts;
import mctmods.resourcedatapackloader.common.portways.PortwayFx;
import mctmods.resourcedatapackloader.common.portways.PortwayGlobal;
import mctmods.resourcedatapackloader.common.portways.PortwayStop;
import mctmods.resourcedatapackloader.common.portways.PortwayTeam;
import mctmods.resourcedatapackloader.common.portways.PortwayTravel;
import mctmods.resourcedatapackloader.common.portways.Portways;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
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

final class PortwayCommand {
    private static final List<String> ACTIONS = Arrays.asList("list", "grant", "forget", "send", "cooldown", "global", "team");
    private static final List<String> SHARED_ACTIONS = Arrays.asList("list", "forget");
    private static final int COORDS = 3;
    private static final String ALL = "all";
    private static final String NETWORK = "network";
    private static final String GLOBAL = "global";
    private static final String TEAM = "team";
    private static final String LIST = "list";
    private static final String FORGET = "forget";

    private PortwayCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length < 3) { throw new WrongUsageException(usage); }
        if (GLOBAL.equals(args[1])) {
            shared(sender, args, 2, GLOBAL, () -> PortwayGlobal.list(server), which -> PortwayGlobal.forget(server, which), usage);
            return;
        }
        if (TEAM.equals(args[1])) {
            if (args.length < 4) { throw new WrongUsageException(usage); }
            shared(sender, args, 3, args[2], () -> PortwayTeam.list(server, args[2]), which -> PortwayTeam.forget(server, args[2], which), usage);
            return;
        }
        String action = args[1];
        EntityPlayerMP player = CommandBase.getPlayer(server, sender, args[2]);
        if ("list".equals(action) && args.length == 3) { list(sender, player); }
        else if ("grant".equals(action)) { grant(server, sender, player, args, usage); }
        else if ("forget".equals(action)) { forget(sender, player, args, usage); }
        else if ("send".equals(action)) { send(server, sender, player, args, usage); }
        else if ("cooldown".equals(action) && args.length == 4) { cooldown(sender, player, CommandBase.parseInt(args[3], 0)); }
        else { throw new WrongUsageException(usage); }
    }

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        if (args.length == 3 && GLOBAL.equals(args[1]) || args.length == 4 && TEAM.equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, SHARED_ACTIONS); }
        if (args.length == 3 && !TEAM.equals(args[1])) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        if (forgetSelector(args)) { return CommandBase.getListOfStringsMatchingLastWord(args, Arrays.asList(ALL, NETWORK)); }
        return Collections.emptyList();
    }

    private static boolean forgetSelector(String[] args) {
        if (GLOBAL.equals(args[1])) { return args.length == 4 && FORGET.equals(args[2]); }
        if (TEAM.equals(args[1])) { return args.length == 5 && FORGET.equals(args[3]); }
        return args.length == 4 && FORGET.equals(args[1]);
    }

    private static BlockPos parsePos(String[] args, int base) throws CommandException { return new BlockPos(CommandBase.parseInt(args[base]), CommandBase.parseInt(args[base + 1]), CommandBase.parseInt(args[base + 2])); }

    private static int parseDimension(ICommandSender sender, String[] args, int base) throws CommandException { return args.length == base + 4 ? CommandBase.parseInt(args[base + 3]) : CommandShared.dimensionOf(sender); }

    private static PortwayStop stopAt(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length != COORDS + 3 && args.length != COORDS + 4) { throw new WrongUsageException(usage); }
        BlockPos pos = parsePos(args, COORDS);
        int dimension = parseDimension(sender, args, COORDS);
        if (!DimensionManager.isDimensionRegistered(dimension)) { throw new CommandException(Lang.tr(sender, "rdpl.command.nodimension", dimension)); }
        World world = server.getWorld(dimension);
        PortwayStop live = Portways.snapshot(world, Portways.base(world, pos));
        if (live == null) { throw new CommandException(Lang.tr(sender, "rdpl.command.portwaymissing", pos.getX() + " " + pos.getY() + " " + pos.getZ() + " " + Portways.dimensionName(dimension))); }
        return live;
    }

    private static void list(ICommandSender sender, EntityPlayerMP player) { list(sender, player.getName(), Portways.stops(player)); }

    private static void list(ICommandSender sender, String name, List<PortwayStop> stops) {
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwaylist", name, stops.size()));
        for (PortwayStop stop : stops) { CommandShared.send(sender, TextFormatting.WHITE, "  " + Portways.label(stop) + TextFormatting.GRAY + "  " + Portways.describe(stop)); }
    }

    private static void grant(MinecraftServer server, ICommandSender sender, EntityPlayerMP player, String[] args, String usage) throws CommandException {
        PortwayStop stop = stopAt(server, sender, args, usage);
        Portways.grant(player, server.getWorld(stop.dimension), stop);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwaygrant", player.getName(), Portways.describe(stop)));
    }

    private static Predicate<PortwayStop> selector(ICommandSender sender, String[] args, int base, String usage) throws CommandException {
        int count = args.length - base;
        if (count == 1 && ALL.equals(args[base])) { return stop -> true; }
        if (count == 2 && NETWORK.equals(args[base])) {
            return stop -> {
                PortwayDef def = stop.def();
                return def != null && def.network.equals(args[base + 1]);
            };
        }
        if (count == 3 || count == 4) {
            BlockPos pos = parsePos(args, base);
            int dimension = parseDimension(sender, args, base);
            return stop -> stop.dimension == dimension && stop.pos.equals(pos);
        }
        throw new WrongUsageException(usage);
    }

    private static void forget(ICommandSender sender, EntityPlayerMP player, String[] args, String usage) throws CommandException {
        List<PortwayStop> removed = Portways.forget(player, selector(sender, args, COORDS, usage));
        for (PortwayStop stop : removed) { PortwayFx.card(player, CardRule.PORTWAY_FORGET, stop.block, "", "command"); }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwayforget", player.getName(), removed.size()));
    }

    private static void shared(ICommandSender sender, String[] args, int action, String name, Supplier<List<PortwayStop>> stops, Function<Predicate<PortwayStop>, List<PortwayStop>> forgetter, String usage) throws CommandException {
        if (LIST.equals(args[action]) && args.length == action + 1) { list(sender, name, stops.get()); }
        else if (FORGET.equals(args[action])) {
            List<PortwayStop> removed = forgetter.apply(selector(sender, args, action + 1, usage));
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwayforget", name, removed.size()));
        }
        else { throw new WrongUsageException(usage); }
    }

    private static void send(MinecraftServer server, ICommandSender sender, EntityPlayerMP player, String[] args, String usage) throws CommandException {
        PortwayStop stop = stopAt(server, sender, args, usage);
        if (!PortwayTravel.send(player, stop)) { throw new CommandException(Lang.tr(sender, "rdpl.command.portwaynone", player.getName())); }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwaysend", player.getName(), Portways.describe(stop)));
    }

    private static void cooldown(ICommandSender sender, EntityPlayerMP player, int seconds) {
        PortwayCosts.cooldown(player, seconds);
        if (seconds > 0) { CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwaycooldown", player.getName(), seconds)); }
        else { CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.portwaycleared", player.getName())); }
    }
}
