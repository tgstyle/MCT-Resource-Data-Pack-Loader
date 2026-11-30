package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class EnvironmentCommand {
    private static final String OFF = "off";

    private EnvironmentCommand() {}

    private static List<DimensionDef> withEnvironments() {
        List<DimensionDef> found = new ArrayList<>();
        for (DimensionDef def : ContentDimensions.available().values()) {
            if (!ContentEnvironments.names(def).isEmpty()) { found.add(def); }
        }
        return found;
    }

    private static List<String> dimensions() {
        List<String> found = new ArrayList<>();
        for (DimensionDef def : withEnvironments()) { found.add(String.valueOf(def.id)); }
        return found;
    }

    static List<String> complete(String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, dimensions()); }
        if (args.length == 4) { return CommandBase.getListOfStringsMatchingLastWord(args, OFF); }
        if (args.length != 3) { return Collections.emptyList(); }
        List<String> names = new ArrayList<>();
        names.add(ContentEnvironments.DEFAULT);
        try { names.addAll(ContentEnvironments.names(ContentDimensions.byId(Integer.parseInt(args[1])))); }
        catch (NumberFormatException ignored) { return Collections.emptyList(); }
        return CommandBase.getListOfStringsMatchingLastWord(args, names);
    }

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length == 1) {
            list(sender);
            return;
        }
        if (args.length != 3 && (args.length != 4 || !OFF.equals(Settings.lower(args[3])))) { throw new WrongUsageException(usage); }
        int dimension = CommandBase.parseInt(args[1]);
        String name = Settings.lower(args[2]);
        if (!ContentEnvironments.DEFAULT.equals(name) && !ContentEnvironments.names(ContentDimensions.byId(dimension)).contains(name)) { throw new CommandException(Lang.tr(sender, "rdpl.command.noenvironment", dimension, args[2])); }
        boolean on = args.length == 3;
        ContentEnvironments.set(server, dimension, name, on);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, on ? "rdpl.command.environmentset" : "rdpl.command.environmentoff", dimension, name));
    }

    private static void list(ICommandSender sender) {
        List<DimensionDef> found = withEnvironments();
        for (DimensionDef def : found) {
            Set<String> names = ContentEnvironments.names(def);
            CommandShared.send(sender, TextFormatting.WHITE, Lang.tr(sender, "rdpl.command.environments", def.id, String.join(" + ", ContentEnvironments.active(def.id)), String.join(", ", names)) + seasonNote(sender, def.id));
        }
        if (found.isEmpty()) { CommandShared.send(sender, TextFormatting.YELLOW, Lang.tr(sender, "rdpl.command.noenvironments")); }
    }

    static String seasonNote(ICommandSender sender, int dimension) {
        SeasonState state = ContentSeasons.state(dimension);
        return state == null ? "" : Lang.tr(sender, "rdpl.command.seasonnote", state.name(), state.dayInSeason() + 1, state.daysPerSeason());
    }

    static List<String> completeSeason(String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, dimensions()); }
        if (args.length != 3) { return Collections.emptyList(); }
        List<String> names = new ArrayList<>();
        try {
            SeasonDef def = ContentSeasons.def(Integer.parseInt(args[1]));
            if (def != null) { for (List<String> group : def.order) { names.add(group.get(0)); } }
        }
        catch (NumberFormatException ignored) { return Collections.emptyList(); }
        return CommandBase.getListOfStringsMatchingLastWord(args, names);
    }

    static void season(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length != 2 && args.length != 3) { throw new WrongUsageException(usage); }
        int dimension = CommandBase.parseInt(args[1]);
        SeasonDef def = ContentSeasons.def(dimension);
        if (def == null) { throw new CommandException(Lang.tr(sender, "rdpl.command.noseasons", dimension)); }
        if (args.length == 3) {
            int index = def.indexOf(args[2]);
            if (index < 0) { throw new CommandException(Lang.tr(sender, "rdpl.command.noseason", dimension, args[2])); }
            if (!ContentSeasons.set(server, dimension, index)) { throw new CommandException(Lang.tr(sender, "rdpl.command.seasonfixed", dimension)); }
        }
        SeasonState state = ContentSeasons.state(dimension);
        if (state == null) { throw new CommandException(Lang.tr(sender, "rdpl.command.noseasons", dimension)); }
        CommandShared.send(sender, args.length == 3 ? TextFormatting.GREEN : TextFormatting.WHITE, Lang.tr(sender, args.length == 3 ? "rdpl.command.seasonset" : "rdpl.command.season", dimension, state.name(), state.dayInSeason() + 1, state.daysPerSeason(), state.index() + 1, state.count()));
    }
}
