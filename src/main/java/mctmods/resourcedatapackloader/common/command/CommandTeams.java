package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.scoring.ContentRoundReset;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scoring.RoundSay;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.PlayerTeam;

final class CommandTeams {
    private static final String TEAM = "team";
    private static final String PLAYER = "player";

    private CommandTeams() {}

    private static MutableComponent text(CommandSourceStack source, String key, Object... args) { return Component.literal(Lang.tr(source.getPlayer(), key, args)); }

    static int teamList(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "team");
        if (!ContentTeams.any()) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.none"));
            return 0;
        }
        ServerPlayer asking = source.getPlayer();
        for (TeamDef def : ContentTeams.all().values()) {
            String standing = def.joinable() ? "" : Lang.tr(asking, "rdpl.team.closed");
            String lead = ContentTeams.leadOf(source.getLevel(), def);
            if (lead != null) { standing = standing + Lang.tr(asking, "rdpl.team.leadnote", lead); }
            CommandShared.send(source, def.color(), Component.literal(def.name() + " - " + def.displayName() + standing));
        }
        String on = asking == null ? null : ContentTeams.standingOf(asking);
        CommandShared.send(source, ChatFormatting.GRAY, on == null ? text(source, "rdpl.team.onnone") : text(source, "rdpl.team.on", on));
        return 1;
    }

    @Nullable private static TeamDef mine(ServerPlayer player) {
        String standing = ContentTeams.standingOf(player);
        return standing == null ? null : ContentTeams.named(standing);
    }

    @Nullable private static ServerPlayer teamPlayer(CommandSourceStack source, String name, String action) {
        CommandShared.ran(source, name, "team " + action);
        if (!ContentTeams.any()) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.none"));
            return null;
        }
        ServerPlayer player = source.getPlayer();
        if (player == null) { CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.playeronly")); }
        return player;
    }

    static int teamVote(CommandContext<CommandSourceStack> context, String name, String choice) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = teamPlayer(source, name, "vote " + choice);
        if (player == null) { return 0; }
        TeamDef mine = mine(player);
        if (mine == null) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.vote.noteam"));
            return 0;
        }
        if (!TeamDef.VOTE.equals(mine.lead())) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.vote.novote", mine.displayName()));
            return 0;
        }
        boolean stood = ContentTeams.standsFor(player.serverLevel(), player.getGameProfile().getName(), choice, mine);
        CommandShared.send(source, stood ? mine.color() : ChatFormatting.RED, stood ? text(source, "rdpl.team.vote.cast", choice) : text(source, "rdpl.team.vote.notmember", choice));
        if (stood) {
            String lead = ContentTeams.leadOf(player.serverLevel(), mine);
            CommandShared.send(source, ChatFormatting.GRAY, lead == null ? text(source, "rdpl.team.vote.tied") : text(source, "rdpl.team.vote.leads", lead, mine.displayName()));
        }
        return stood ? 1 : 0;
    }

    static int teamClaim(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = teamPlayer(source, name, "claim");
        if (player == null) { return 0; }
        TeamDef mine = mine(player);
        if (mine == null) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.claim.noteam"));
            return 0;
        }
        if (!TeamDef.CLAIM.equals(mine.lead())) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.claim.noclaim", mine.displayName()));
            return 0;
        }
        boolean took = ContentTeams.claim(player.serverLevel(), player.getGameProfile().getName(), mine);
        CommandShared.send(source, took ? mine.color() : ChatFormatting.RED, took ? Component.literal(mine.leadSays().replace("{side}", mine.displayName())) : text(source, "rdpl.team.claim.held", ContentTeams.holding(mine), mine.displayName()));
        return took ? 1 : 0;
    }

    static int roundStart(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "round start");
        ServerPlayer player = source.getPlayer();
        if (player == null) {
            CommandShared.send(source, ChatFormatting.RED, Component.literal(Lang.tr("rdpl.round.start.playeronly")));
            return 0;
        }
        say(source, player, ContentScoring.start(source.getServer(), player, player.getGameProfile().getName(), source.hasPermission(CommandShared.OPERATOR)));
        return 1;
    }

    private static void say(CommandSourceStack source, @Nullable ServerPlayer player, RoundSay said) { CommandShared.send(source, said.good ? ChatFormatting.GREEN : ChatFormatting.RED, Component.literal(Lang.tr(player, said.key, said.args))); }

    static int roundReset(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "round reset");
        ServerPlayer player = source.getPlayer();
        say(source, player, ContentRoundReset.call(source.getServer(), source.getTextName(), player, source.hasPermission(CommandShared.OPERATOR)));
        return 1;
    }

    static int roundVote(CommandContext<CommandSourceStack> context, String name, boolean yes) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "round vote " + (yes ? "yes" : "no"));
        ServerPlayer player = source.getPlayer();
        if (player == null) {
            CommandShared.send(source, ChatFormatting.RED, Component.literal(Lang.tr("rdpl.round.vote.playeronly")));
            return 0;
        }
        say(source, player, ContentRoundReset.vote(source.getServer(), player, yes));
        return 1;
    }

    static int teamLeave(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = teamPlayer(source, name, "leave");
        if (player == null) { return 0; }
        if (ContentScoring.roundRunning()) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.leave.running"));
            return 0;
        }
        CommandShared.send(source, ChatFormatting.GREEN, text(source, ContentTeams.stand(player) ? "rdpl.team.leave.ok" : "rdpl.team.leave.none"));
        return 1;
    }

    static LiteralArgumentBuilder<CommandSourceStack> members(String name) {
        return Commands.literal("members").executes(context -> teamMembers(context, name, null))
                .then(Commands.argument(TEAM, StringArgumentType.word()).suggests((context, suggestions) -> SharedSuggestionProvider.suggest(ContentTeams.all().keySet(), suggestions))
                        .executes(context -> teamMembers(context, name, StringArgumentType.getString(context, TEAM))));
    }

    static RequiredArgumentBuilder<CommandSourceStack, ?> joinOther(String name) {
        return Commands.argument(PLAYER, EntityArgument.player()).requires(source -> source.hasPermission(CommandShared.OPERATOR))
                .executes(context -> teamJoinOther(context, name, StringArgumentType.getString(context, TEAM)));
    }

    static LiteralArgumentBuilder<CommandSourceStack> set(String name) {
        return Commands.literal("set").requires(source -> source.hasPermission(CommandShared.OPERATOR))
                .then(Commands.argument(PLAYER, EntityArgument.player()).executes(context -> teamSet(context, name, null))
                        .then(Commands.argument(TEAM, StringArgumentType.word()).suggests((context, suggestions) -> SharedSuggestionProvider.suggest(ContentTeams.joinableNames(), suggestions))
                                .executes(context -> teamSet(context, name, StringArgumentType.getString(context, TEAM)))));
    }

    static LiteralArgumentBuilder<CommandSourceStack> remove(String name) {
        return Commands.literal("remove").requires(source -> source.hasPermission(CommandShared.OPERATOR))
                .then(Commands.argument(PLAYER, EntityArgument.player()).executes(context -> teamRemove(context, name)));
    }

    private static int teamMembers(CommandContext<CommandSourceStack> context, String name, @Nullable String side) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "team members " + (side == null ? "" : side));
        Collection<TeamDef> shown = ContentTeams.all().values();
        if (side != null) {
            TeamDef named = ContentTeams.named(side);
            if (named == null) { return CommandShared.refuse(source, text(source, "rdpl.team.join.unknown", side)); }
            shown = List.of(named);
        }
        for (TeamDef def : shown) {
            List<String> names = new ArrayList<>();
            PlayerTeam held = source.getServer().getScoreboard().getPlayerTeam(def.name());
            if (held != null) {
                for (String member : held.getPlayers()) {
                    if (!ContentTeams.entityMember(member)) { names.add(member); }
                }
            }
            Collections.sort(names);
            CommandShared.send(source, def.color(), names.isEmpty() ? text(source, "rdpl.team.members.none", def.displayName()) : text(source, "rdpl.team.members", def.displayName(), names.size(), String.join(", ", names)));
        }
        return 1;
    }

    private static int put(CommandSourceStack source, String side, ServerPlayer player) {
        TeamDef wanted = ContentTeams.named(side);
        if (wanted == null) { return CommandShared.refuse(source, text(source, "rdpl.team.join.unknown", side)); }
        if (!wanted.joinable()) { return CommandShared.refuse(source, text(source, "rdpl.team.join.closed", wanted.name())); }
        ContentTeams.take(player, wanted);
        CommandShared.send(source, wanted.color(), text(source, "rdpl.team.join.other", player.getGameProfile().getName(), wanted.displayName()));
        return 1;
    }

    private static int teamJoinOther(CommandContext<CommandSourceStack> context, String name, String side) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, PLAYER);
        CommandShared.ran(source, name, "team join " + side + " " + player.getGameProfile().getName());
        return put(source, side, player);
    }

    private static int teamSet(CommandContext<CommandSourceStack> context, String name, @Nullable String side) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, PLAYER);
        CommandShared.ran(source, name, "team set " + player.getGameProfile().getName() + " " + (side == null ? "" : side));
        if (side != null) { return put(source, side, player); }
        TeamDef wanted = ContentTeams.smallest(player.serverLevel());
        if (wanted == null) { return CommandShared.refuse(source, text(source, "rdpl.team.join.balance")); }
        ContentTeams.take(player, wanted);
        CommandShared.send(source, wanted.color(), text(source, "rdpl.team.join.other", player.getGameProfile().getName(), wanted.displayName()));
        return 1;
    }

    private static int teamRemove(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, PLAYER);
        CommandShared.ran(source, name, "team remove " + player.getGameProfile().getName());
        boolean left = ContentTeams.stand(player);
        CommandShared.send(source, left ? ChatFormatting.GREEN : ChatFormatting.RED, text(source, left ? "rdpl.team.remove.ok" : "rdpl.team.remove.none", player.getGameProfile().getName()));
        return left ? 1 : 0;
    }

    static int teamJoin(CommandContext<CommandSourceStack> context, String name, @Nullable String asked) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = teamPlayer(source, name, "join " + (asked == null ? "" : asked));
        if (player == null) { return 0; }
        TeamDef wanted = asked != null ? ContentTeams.named(asked) : ContentTeams.smallest(player.serverLevel());
        if (asked == null && wanted == null) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.join.balance"));
            return 0;
        }
        if (wanted == null) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.join.unknown", asked));
            return 0;
        }
        if (!wanted.joinable()) {
            CommandShared.send(source, ChatFormatting.RED, text(source, "rdpl.team.join.closed", wanted.name()));
            return 0;
        }
        if (ContentScoring.roundRunning()) {
            ContentTeams.waitFor(player, wanted);
            CommandShared.send(source, ChatFormatting.GRAY, text(source, "rdpl.team.join.waiting", wanted.displayName()));
            return 1;
        }
        ContentTeams.take(player, wanted);
        CommandShared.send(source, wanted.color(), text(source, "rdpl.team.join.ok", wanted.displayName()));
        return 1;
    }
}
