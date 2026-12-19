package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.syncdata.SyncData;
import mctmods.resourcedatapackloader.common.syncdata.SyncDataRules;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;
import mctmods.resourcedatapackloader.core.util.Args;
import mctmods.resourcedatapackloader.core.util.Suggest;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.selector.EntitySelectorParser;
import net.minecraft.server.level.ServerPlayer;

final class CommandData {
    private static final String WORLD = "world";
    private static final String TEAM = "team";
    private static final List<String> TYPES = Arrays.asList("text", "number", "bool");
    private static final List<String> FLAGS = List.of("true", "false");
    private static final List<String> ACTIONS = Arrays.asList("set", "add", "remove", "get");

    private CommandData() {}

    static LiteralArgumentBuilder<CommandSourceStack> data(String name) {
        return Commands.literal("data").requires(CommandShared.needs(() -> CommandLevels.named("data")))
                .then(action("set", name))
                .then(action("add", name))
                .then(action("remove", name))
                .then(action("get", name))
                .then(Commands.literal(TEAM).then(rest(TEAM).executes(context -> team(context, name))))
                .then(Commands.literal("list").executes(context -> list(context, name, new String[] {WORLD}))
                        .then(rest("list").executes(context -> list(context, name, words(context)))));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> action(String action, String command) {
        return Commands.literal(action).then(rest(action).executes(context -> run(context, command, action, words(context))));
    }

    private static RequiredArgumentBuilder<CommandSourceStack, String> rest(String action) {
        return Commands.argument("rest", Args.greedyString()).suggests(Suggest.provider((context, suggestions) -> suggest(context, suggestions, action)));
    }

    private static String[] words(CommandContext<CommandSourceStack> context) {
        return StringArgumentType.getString(context, "rest").split(" ", -1);
    }

    private static CompletableFuture<Suggestions> suggest(CommandContext<CommandSourceStack> context, SuggestionsBuilder suggestions, String action) {
        String remaining = suggestions.getRemaining();
        int cut = remaining.lastIndexOf(' ');
        String[] done = cut < 0 ? new String[0] : remaining.substring(0, cut).split(" ", -1);
        List<String> options = new ArrayList<>();
        if (TEAM.equals(action)) {
            if (done.length == 0) { options.addAll(context.getSource().getServer().getScoreboard().getTeamNames()); }
            else if (done.length == 1) { options.addAll(Arrays.asList("set", "add", "remove", "get", "list")); }
            else if (done.length == 2 && !"list".equals(done[1])) { options.addAll(declaredNames()); }
            else if (done.length == 3 && "set".equals(done[1])) { options.addAll(valueWords(done[2])); }
        } else if (done.length == 0) {
            options.addAll(context.getSource().getServer().getPlayerList().getPlayers().stream().map(player -> player.getGameProfile().name()).toList());
            options.add(WORLD);
        } else if (done.length == 1 && !"list".equals(action)) {
            options.addAll(declaredNames());
        } else if ("set".equals(action) && done.length == 2) {
            options.addAll(valueWords(done[1]));
        } else if ("set".equals(action) && done.length == 3 && "bool".equals(done[2])) {
            options.addAll(FLAGS);
        }
        return Suggest.of(options, suggestions.createOffset(suggestions.getStart() + cut + 1));
    }

    private static List<String> declaredNames() {
        List<String> names = new ArrayList<>();
        for (SyncDataRules.Declaration declared : SyncDataRules.all()) { names.add(declared.name); }
        return names;
    }

    private static List<String> valueWords(String name) { return SyncDataRules.declared(name) == null ? TYPES : FLAGS; }

    private static CommandSyntaxException usage() { return CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().create(); }

    private record Target(@Nullable ServerPlayer player, @Nullable String team) {
        String label() { return team != null ? TEAM + " " + team : player == null ? WORLD : player.getGameProfile().name(); }
    }

    private static int team(CommandContext<CommandSourceStack> context, String command) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        String raw = StringArgumentType.getString(context, "rest");
        String[] given = raw.split(" ", -1);
        if (given.length < 2 || !ACTIONS.contains(given[1]) && !"list".equals(given[1])) { throw usage(); }
        String action = given[1];
        Target target = new Target(null, given[0]);
        if ("list".equals(action)) {
            if (given.length > 2) { throw usage(); }
            return list(source, command, target);
        }
        String[] words = new String[given.length - 1];
        words[0] = given[0];
        System.arraycopy(given, 2, words, 1, given.length - 2);
        return act(context, command, action, target, words);
    }

    private static int run(CommandContext<CommandSourceStack> context, String command, String action, String[] words) throws CommandSyntaxException {
        return act(context, command, action, target(context.getSource(), words[0]), words);
    }

    private static int act(CommandContext<CommandSourceStack> context, String command, String action, Target target, String[] words) throws CommandSyntaxException {
        boolean fits = switch (action) {
            case "get", "remove" -> words.length == 2;
            case "add" -> words.length == 3;
            default -> words.length >= 3;
        };
        if (!fits) { throw usage(); }
        CommandSourceStack source = context.getSource();
        String name = words[1];
        CommandShared.ran(source, command, "data " + action + " " + target.label() + " " + String.join(" ", Arrays.copyOfRange(words, 1, words.length)));
        return switch (action) {
            case "get" -> get(source, target, name);
            case "remove" -> remove(source, target, name);
            case "add" -> add(source, command, target, name, words[2]);
            default -> set(source, command, target, name, Arrays.copyOfRange(words, 2, words.length));
        };
    }

    private static Target target(CommandSourceStack source, String word) throws CommandSyntaxException {
        if (WORLD.equals(word)) { return new Target(null, null); }
        return new Target(new EntitySelectorParser(new StringReader(word), true).parse().findSinglePlayer(source), null);
    }

    @Nullable private static SyncValue own(CommandSourceStack source, Target target, String name) {
        SyncData data = SyncData.peek(source.getLevel());
        if (data == null) { return null; }
        return values(data, target).get(name);
    }

    private static Map<String, SyncValue> values(SyncData data, Target target) {
        if (target.team() != null) { return data.teamValues(target.team()); }
        return target.player() == null ? data.worldValues() : data.playerValues(target.player().getUUID());
    }

    private static int get(CommandSourceStack source, Target target, String name) {
        SyncValue value = target.player() != null ? SyncData.read(target.player(), name) : own(source, target, name);
        if (value == null && target.player() == null) { value = SyncDataRules.defaultOf(name); }
        if (value == null) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.dataunset", name, target.label()));
            return 0;
        }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.datashown", name, target.label(), value.display));
        return 1;
    }

    private static int remove(CommandSourceStack source, Target target, String name) {
        boolean removed = target.team() != null ? SyncData.removeTeam(source.getLevel(), target.team(), name) : SyncData.remove(source.getLevel(), target.player(), name);
        CommandShared.send(source, removed ? ChatFormatting.GREEN : ChatFormatting.YELLOW, CommandShared.tr(removed ? "rdpl.command.dataremoved" : "rdpl.command.dataunset", name, target.label()));
        return removed ? 1 : 0;
    }

    private static int add(CommandSourceStack source, String command, Target target, String name, String text) throws CommandSyntaxException {
        double amount = number(text);
        SyncValue old = own(source, target, name);
        if (old == null) { old = SyncDataRules.defaultOf(name); }
        if (old != null && old.kind != SyncValue.NUMBER) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.datarefused", name, target.label())); }
        return store(source, command, target, name, SyncValue.number((old == null ? 0.0D : old.number) + amount));
    }

    private static int set(CommandSourceStack source, String command, Target target, String name, String[] values) throws CommandSyntaxException {
        SyncDataRules.Declaration declared = SyncDataRules.declared(name);
        boolean typed = TYPES.contains(values[0]) && values.length >= 2 && (declared == null || SyncValue.kindName(declared.kind).equals(values[0]));
        if (declared == null && !typed) { throw usage(); }
        String type = typed ? values[0] : SyncValue.kindName(declared.kind);
        String text = String.join(" ", Arrays.copyOfRange(values, typed ? 1 : 0, values.length));
        SyncValue value;
        if ("number".equals(type)) { value = SyncValue.number(number(text)); }
        else if ("bool".equals(type)) { value = SyncValue.bool(bool(text)); }
        else { value = SyncValue.text(text); }
        return store(source, command, target, name, value);
    }

    private static double number(String text) throws CommandSyntaxException {
        double number;
        try { number = Double.parseDouble(text); }
        catch (NumberFormatException ignored) { throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidDouble().create(text); }
        if (!Double.isNaN(number) && !Double.isInfinite(number)) { return number; }
        throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidDouble().create(text);
    }

    private static boolean bool(String text) throws CommandSyntaxException {
        if ("true".equals(text) || "1".equals(text)) { return true; }
        if ("false".equals(text) || "0".equals(text)) { return false; }
        throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidBool().create(text);
    }

    private static int store(CommandSourceStack source, String command, Target target, String name, SyncValue value) {
        String asking = "The command /" + command;
        boolean applied = target.team() != null ? SyncData.setTeam(source.getLevel(), target.team(), name, value.raw(), asking) : SyncData.set(source.getLevel(), target.player(), name, value.raw(), asking);
        if (!applied) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.datarefused", name, target.label())); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.dataset", name, value.display, target.label()));
        return 1;
    }

    private static int list(CommandContext<CommandSourceStack> context, String command, String[] words) throws CommandSyntaxException {
        if (words.length != 1) { throw usage(); }
        return list(context.getSource(), command, target(context.getSource(), words[0]));
    }

    private static int list(CommandSourceStack source, String command, Target target) {
        CommandShared.ran(source, command, "data list " + target.label());
        SyncData data = SyncData.peek(source.getLevel());
        Map<String, SyncValue> values = data == null ? Collections.emptyMap() : values(data, target);
        if (values.isEmpty()) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.datanone", target.label()));
            return 0;
        }
        for (Map.Entry<String, SyncValue> entry : values.entrySet()) {
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.datashown", entry.getKey(), target.label(), entry.getValue().display));
        }
        return values.size();
    }
}
