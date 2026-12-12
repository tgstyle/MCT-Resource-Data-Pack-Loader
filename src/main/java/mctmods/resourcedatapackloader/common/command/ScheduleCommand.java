package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.schedules.ScheduleDef;
import mctmods.resourcedatapackloader.common.schedules.PackSchedules;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

final class ScheduleCommand {
    private ScheduleCommand() {}

    static CompletableFuture<Suggestions> suggestIds(SuggestionsBuilder suggestions) {
        List<String> ids = new ArrayList<>();
        for (ScheduleDef def : PackSchedules.all()) { ids.add(def.id()); }
        return SharedSuggestionProvider.suggest(ids, suggestions);
    }

    static int run(CommandContext<CommandSourceStack> context, String name, String id) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "schedule run " + id);
        if (!PackSchedules.fire(source.getServer(), id)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.schedule.unknown", id)); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.schedule.ran", id));
        return 1;
    }

    static int list(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "schedule list");
        List<ScheduleDef> all = PackSchedules.all();
        if (all.isEmpty()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.schedule.none")); }
        for (int index = 0; index < all.size(); index++) {
            ScheduleDef def = all.get(index);
            long ticks = PackSchedules.ticksUntil(source.getServer(), index);
            Component next = ticks < 0 ? CommandShared.tr("rdpl.command.schedule.finished") : CommandShared.tr(def.at() >= 0 ? "rdpl.command.schedule.daily" : "rdpl.command.schedule.in", ticks);
            CommandShared.send(source, ChatFormatting.WHITE, CommandShared.tr("rdpl.command.schedule.line", def.id(), def.runs().runs == null ? CommandShared.tr("rdpl.command.schedule.script") : def.runs().runs, next));
        }
        return all.size();
    }
}
