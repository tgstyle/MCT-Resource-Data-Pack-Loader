package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.schedules.ScheduleDef;
import mctmods.resourcedatapackloader.common.schedules.PackSchedules;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class ScheduleCommand {
    private static final List<String> ACTIONS = Arrays.asList("list", "run");

    private ScheduleCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        boolean listing = args.length == 2 && "list".equals(args[1]);
        boolean running = args.length == 3 && "run".equals(args[1]);
        if (!listing && !running) { throw new WrongUsageException(usage); }
        if (running) {
            if (!PackSchedules.fire(server, args[2])) { throw new CommandException(Lang.tr(sender, "rdpl.command.schedule.unknown", args[2])); }
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.schedule.ran", args[2]));
            return;
        }
        List<ScheduleDef> all = PackSchedules.all();
        if (all.isEmpty()) { throw new CommandException(Lang.tr(sender, "rdpl.command.schedule.none")); }
        for (int index = 0; index < all.size(); index++) {
            ScheduleDef def = all.get(index);
            long ticks = PackSchedules.ticksUntil(server, index);
            String next = ticks < 0 ? Lang.tr(sender, "rdpl.command.schedule.finished") : Lang.tr(sender, def.at >= 0 ? "rdpl.command.schedule.daily" : "rdpl.command.schedule.in", ticks);
            CommandShared.send(sender, TextFormatting.WHITE, Lang.tr(sender, "rdpl.command.schedule.line", def.id, def.runs.runs == null ? Lang.tr(sender, "rdpl.command.schedule.script") : def.runs.runs, next));
        }
    }

    static List<String> complete(String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        if (args.length != 3 || !"run".equals(args[1])) { return Collections.emptyList(); }
        List<String> ids = new ArrayList<>();
        for (ScheduleDef def : PackSchedules.all()) { ids.add(def.id); }
        return CommandBase.getListOfStringsMatchingLastWord(args, ids);
    }
}
