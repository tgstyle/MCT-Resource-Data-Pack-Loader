package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.scoring.ContentRoundAdmin;
import mctmods.resourcedatapackloader.common.scoring.RoundSay;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

final class CommandRounds {
    private CommandRounds() {}

    static LiteralArgumentBuilder<CommandSourceStack> end(String name) { return Commands.literal("end").requires(source -> CommandShared.allowed(source, CommandShared.OPERATOR)).executes(context -> end(context, name)); }

    static LiteralArgumentBuilder<CommandSourceStack> scores(String name) { return Commands.literal("scores").executes(context -> scores(context, name)); }

    private static int end(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "round end");
        RoundSay said = ContentRoundAdmin.end();
        CommandShared.send(source, said.good ? ChatFormatting.GREEN : ChatFormatting.RED, Component.literal(Lang.tr(source.getPlayer(), said.key, said.args)));
        return said.good ? 1 : 0;
    }

    private static int scores(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "round scores");
        Map<TeamDef, String> rows = ContentRoundAdmin.scores(source.getServer());
        for (Map.Entry<TeamDef, String> row : rows.entrySet()) {
            CommandShared.send(source, row.getKey().color(), Component.literal(Lang.tr(source.getPlayer(), "rdpl.round.scores.team", row.getKey().displayName(), row.getValue())));
        }
        return rows.size();
    }
}
