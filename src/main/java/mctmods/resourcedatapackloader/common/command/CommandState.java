package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.exposures.ContentExposures;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;

final class CommandState {
    private static final String PLAYER = "player";

    private CommandState() {}

    private interface Action {
        int run(CommandSourceStack source, ServerPlayer player, boolean reset);
    }

    public static LiteralArgumentBuilder<CommandSourceStack> diet(String name) { return node(name, "diet", CommandState::diet); }

    public static LiteralArgumentBuilder<CommandSourceStack> hearts(String name) { return node(name, "hearts", CommandState::hearts); }

    public static LiteralArgumentBuilder<CommandSourceStack> exposure(String name) { return node(name, "exposure", CommandState::exposure); }

    private static LiteralArgumentBuilder<CommandSourceStack> node(String name, String literal, Action action) {
        return CommandLevels.gate(literal, Commands.literal(literal))
                .then(Commands.argument(PLAYER, EntityArgument.player()).executes(context -> run(context, name, literal, "get", action, false))
                        .then(Commands.literal("get").executes(context -> run(context, name, literal, "get", action, false)))
                        .then(Commands.literal("reset").executes(context -> run(context, name, literal, "reset", action, true))));
    }

    private static int run(CommandContext<CommandSourceStack> context, String name, String literal, String verb, Action action, boolean reset) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, PLAYER);
        CommandShared.ran(source, name, literal + " " + player.getGameProfile().getName() + " " + verb);
        return action.run(source, player, reset);
    }

    private static int diet(CommandSourceStack source, ServerPlayer player, boolean reset) {
        if (!ContentDiet.loaded()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.state.diet.none")); }
        if (reset) { ContentDiet.reset(player); }
        String key = reset ? "rdpl.command.state.diet.reset" : "rdpl.command.state.diet.get";
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr(key, player.getGameProfile().getName(), ContentDiet.distinct(player), ContentDiet.eatenEver(player)));
        return 1;
    }

    private static int hearts(CommandSourceStack source, ServerPlayer player, boolean reset) {
        if (reset) { ContentHearts.reset(player); }
        String key = reset ? "rdpl.command.state.hearts.reset" : "rdpl.command.state.hearts.get";
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr(key, player.getGameProfile().getName(), ContentHearts.hearts(player), player.getMaxHealth() / 2.0F));
        return 1;
    }

    private static int exposure(CommandSourceStack source, ServerPlayer player, boolean reset) {
        if (!ContentExposures.enabled()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.state.exposure.none")); }
        if (reset) {
            ContentExposures.reset(player);
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.state.exposure.reset", player.getGameProfile().getName()));
            return 1;
        }
        for (ExposureDef def : ContentRegistry.exposures()) {
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.state.exposure.get", player.getGameProfile().getName(), def.name(), ContentExposures.levelOf(def, player), def.levels().size()));
        }
        return 1;
    }
}
