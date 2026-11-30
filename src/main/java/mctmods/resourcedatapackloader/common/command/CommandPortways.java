package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayDef;
import mctmods.resourcedatapackloader.common.portways.ContentPortwayGlobal;
import mctmods.resourcedatapackloader.common.portways.ContentPortwayTeam;
import mctmods.resourcedatapackloader.common.portways.PortwayCosts;
import mctmods.resourcedatapackloader.common.portways.PortwayFx;
import mctmods.resourcedatapackloader.common.portways.PortwayStop;
import mctmods.resourcedatapackloader.common.portways.PortwayTravel;
import mctmods.resourcedatapackloader.common.portways.Portways;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

final class CommandPortways {
    private static final String PLAYER = "player";
    private static final String POSITION = "pos";
    private static final String DIMENSION = "dimension";
    private static final String TEAM = "team";

    private CommandPortways() {}

    private interface Action {
        int run(CommandContext<CommandSourceStack> context, ServerLevel level, BlockPos pos) throws CommandSyntaxException;
    }

    private interface Forgetting {
        int run(CommandContext<CommandSourceStack> context, String what, Predicate<PortwayStop> which) throws CommandSyntaxException;
    }

    private static RequiredArgumentBuilder<CommandSourceStack, ?> player() { return Commands.argument(PLAYER, EntityArgument.player()); }

    private static ArgumentBuilder<CommandSourceStack, ?> placed(Action action) {
        return Commands.argument(POSITION, BlockPosArgument.blockPos())
                .executes(context -> action.run(context, context.getSource().getLevel(), BlockPosArgument.getBlockPos(context, POSITION)))
                .then(Commands.argument(DIMENSION, DimensionArgument.dimension())
                        .executes(context -> action.run(context, DimensionArgument.getDimension(context, DIMENSION), BlockPosArgument.getBlockPos(context, POSITION))));
    }

    private static ArgumentBuilder<CommandSourceStack, ?> selectors(ArgumentBuilder<CommandSourceStack, ?> parent, Forgetting forgetting) {
        return parent
                .then(Commands.literal("all").executes(context -> forgetting.run(context, "all", Objects::nonNull)))
                .then(Commands.literal("network").then(Commands.argument("network", StringArgumentType.greedyString()).executes(context -> {
                    String network = StringArgumentType.getString(context, "network");
                    return forgetting.run(context, "network " + network, stop -> network.equals(network(stop)));
                })))
                .then(placed((context, level, pos) -> forgetting.run(context, "at " + pos.toShortString(), stop -> stop.at(level.dimension(), pos))));
    }

    private static ArgumentBuilder<CommandSourceStack, ?> shared(ArgumentBuilder<CommandSourceStack, ?> parent, String name, Function<CommandContext<CommandSourceStack>, String> label,
                                                               Function<CommandContext<CommandSourceStack>, List<PortwayStop>> stops, BiFunction<CommandContext<CommandSourceStack>, Predicate<PortwayStop>, List<PortwayStop>> forgetter) {
        return parent
                .then(Commands.literal("list").executes(context -> list(context, name, label.apply(context), stops.apply(context))))
                .then(selectors(Commands.literal("forget"), (context, what, which) -> forget(context, name, label.apply(context), what, forgetter.apply(context, which))));
    }

    static LiteralArgumentBuilder<CommandSourceStack> tree(String name) {
        return Commands.literal("portway").requires(source -> source.hasPermission(CommandShared.MODERATOR))
                .then(Commands.literal("list").then(player().executes(context -> list(context, name))))
                .then(Commands.literal("grant").then(player().then(placed((context, level, pos) -> grant(context, name, EntityArgument.getPlayer(context, PLAYER), level, pos)))))
                .then(Commands.literal("forget").then(selectors(player(), (context, what, which) -> forget(context, name, EntityArgument.getPlayer(context, PLAYER), what, which))))
                .then(shared(Commands.literal("global"), name, context -> "global", context -> ContentPortwayGlobal.get(context.getSource().getServer()).stops(),
                        (context, which) -> ContentPortwayGlobal.get(context.getSource().getServer()).forget(which)))
                .then(Commands.literal("team").then(shared(Commands.argument(TEAM, StringArgumentType.word()), name, context -> StringArgumentType.getString(context, TEAM),
                        context -> ContentPortwayTeam.get(context.getSource().getServer()).list(StringArgumentType.getString(context, TEAM)),
                        (context, which) -> ContentPortwayTeam.forget(context.getSource().getServer(), StringArgumentType.getString(context, TEAM), which))))
                .then(Commands.literal("send").then(player().then(placed((context, level, pos) -> send(context, name, EntityArgument.getPlayer(context, PLAYER), level, pos)))))
                .then(Commands.literal("cooldown").then(player().then(Commands.argument("seconds", IntegerArgumentType.integer(0)).executes(context -> cooldown(context, name)))));
    }

    @Nullable private static String network(PortwayStop stop) {
        PortwayDef def = stop.def();
        return def == null ? null : def.network();
    }

    @Nullable private static PortwayStop stopAt(ServerLevel level, BlockPos pos) { return Portways.snapshot(level, Portways.base(level, pos)); }

    private static int list(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, PLAYER);
        return list(context, name, player.getGameProfile().getName(), Portways.stops(player));
    }

    private static int list(CommandContext<CommandSourceStack> context, String name, String label, List<PortwayStop> stops) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "portway list " + label);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwaylist", label, stops.size()));
        for (PortwayStop stop : stops) { CommandShared.send(source, ChatFormatting.WHITE, Component.literal("  " + Portways.label(stop) + "  ").append(Component.literal(stop.describe()).withStyle(ChatFormatting.GRAY))); }
        return stops.size();
    }

    private static int grant(CommandContext<CommandSourceStack> context, String name, ServerPlayer player, ServerLevel level, BlockPos pos) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "portway grant " + player.getGameProfile().getName() + " " + pos.toShortString());
        PortwayStop stop = stopAt(level, pos);
        if (stop == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.portwaymissing", pos.getX() + " " + pos.getY() + " " + pos.getZ() + " " + Portways.dimensionName(level.dimension()))); }
        Portways.grant(player, level, stop);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwaygrant", player.getGameProfile().getName(), stop.describe()));
        return 1;
    }

    private static int forget(CommandContext<CommandSourceStack> context, String name, ServerPlayer player, String what, Predicate<PortwayStop> which) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "portway forget " + player.getGameProfile().getName() + " " + what);
        List<PortwayStop> removed = Portways.forget(player, which);
        for (PortwayStop stop : removed) { PortwayFx.card(player, CardRule.PORTWAY_FORGET, stop.block(), "", "command"); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwayforget", player.getGameProfile().getName(), removed.size()));
        return removed.size();
    }

    private static int forget(CommandContext<CommandSourceStack> context, String name, String label, String what, List<PortwayStop> removed) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "portway forget " + label + " " + what);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwayforget", label, removed.size()));
        return removed.size();
    }

    private static int send(CommandContext<CommandSourceStack> context, String name, ServerPlayer player, ServerLevel level, BlockPos pos) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "portway send " + player.getGameProfile().getName() + " " + pos.toShortString());
        PortwayStop stop = stopAt(level, pos);
        if (stop == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.portwaymissing", pos.getX() + " " + pos.getY() + " " + pos.getZ() + " " + Portways.dimensionName(level.dimension()))); }
        if (!PortwayTravel.send(player, stop)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.portwaynone", player.getGameProfile().getName())); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwaysend", player.getGameProfile().getName(), stop.describe()));
        return 1;
    }

    private static int cooldown(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, PLAYER);
        int seconds = IntegerArgumentType.getInteger(context, "seconds");
        CommandShared.ran(source, name, "portway cooldown " + player.getGameProfile().getName() + " " + seconds);
        PortwayCosts.cooldown(player, seconds);
        if (seconds > 0) { CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwaycooldown", player.getGameProfile().getName(), seconds)); }
        else { CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portwaycleared", player.getGameProfile().getName())); }
        return 1;
    }
}
