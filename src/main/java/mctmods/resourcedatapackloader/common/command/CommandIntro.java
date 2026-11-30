package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;

final class CommandIntro {
    private static final String NOW = "now";
    private static final String PLAYER = "player";

    private CommandIntro() {}

    public static LiteralArgumentBuilder<CommandSourceStack> intro(String name) {
        return CommandLevels.gate("intro", Commands.literal("intro"))
                .executes(context -> run(context, name, context.getSource().getPlayer(), false))
                .then(Commands.literal(NOW).executes(context -> run(context, name, context.getSource().getPlayer(), true)))
                .then(Commands.argument(PLAYER, EntityArgument.player()).executes(context -> run(context, name, EntityArgument.getPlayer(context, PLAYER), false))
                        .then(Commands.literal(NOW).executes(context -> run(context, name, EntityArgument.getPlayer(context, PLAYER), true))));
    }

    private static int run(CommandContext<CommandSourceStack> context, String command, ServerPlayer player, boolean now) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, command, now ? "intro now" : "intro");
        if (ContentIntroPlay.disabled()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.intronone")); }
        if (player == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.introplayer")); }
        boolean other = !player.equals(source.getEntity());
        if (other && !source.hasPermission(CommandShared.OPERATOR)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.notallowed")); }
        String who = player.getGameProfile().getName();
        if (now) {
            if (!ContentIntroPlay.play(player)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.introcannot", who)); }
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.introplaying", who));
            return 1;
        }
        ContentIntroPlay.replay(player);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr(other ? "rdpl.command.introagainfor" : "rdpl.command.introagain", who));
        return 1;
    }
}
