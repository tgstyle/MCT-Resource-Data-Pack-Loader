package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.core.util.Args;
import mctmods.resourcedatapackloader.core.util.Suggest;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;

final class CommandNodes {
    private static final String KEY = "key";
    private static final String REMOVE = "remove";

    private CommandNodes() {}

    static LiteralArgumentBuilder<CommandSourceStack> portal(String name) {
        return CommandLevels.gate("portal", Commands.literal("portal"))
                .then(Commands.literal("list").then(Commands.argument("player", EntityArgument.player()).executes(context -> PortalCommand.list(context, name))))
                .then(Commands.literal("forget").then(Commands.argument("player", EntityArgument.player()).executes(context -> PortalCommand.forgetAll(context, name))
                        .then(Commands.argument("dimension", Args.greedyString()).suggests(Suggest.provider(PortalCommand::suggestDimensions)).executes(context -> PortalCommand.forgetOne(context, name)))));
    }

    static LiteralArgumentBuilder<CommandSourceStack> schedule(String name) {
        return CommandLevels.gate("schedule", Commands.literal("schedule"))
                .then(Commands.literal("list").executes(context -> ScheduleCommand.list(context, name)))
                .then(Commands.literal("run").then(Commands.argument("id", Args.greedyString()).suggests(Suggest.provider((_, suggestions) -> ScheduleCommand.suggestIds(suggestions)))
                        .executes(context -> ScheduleCommand.run(context, name, StringArgumentType.getString(context, "id")))));
    }

    static LiteralArgumentBuilder<CommandSourceStack> scriptdata(String name) {
        LiteralArgumentBuilder<CommandSourceStack> root = CommandLevels.gate("scriptdata", Commands.literal("scriptdata"));
        for (String verb : new String[] {"list", ScriptDataCommand.GET, REMOVE, ScriptDataCommand.CLEAR}) {
            boolean keyed = ScriptDataCommand.GET.equals(verb) || REMOVE.equals(verb);
            root.then(Commands.literal(verb)
                    .then(scope(name, verb, ScriptDataCommand.WORLD, keyed))
                    .then(scope(name, verb, ScriptDataCommand.PLAYER, keyed))
                    .then(scope(name, verb, ScriptDataCommand.TEAM, keyed)));
        }
        return root;
    }

    private static ArgumentBuilder<CommandSourceStack, ?> scope(String name, String verb, String scope, boolean keyed) {
        LiteralArgumentBuilder<CommandSourceStack> node = Commands.literal(scope);
        if (ScriptDataCommand.WORLD.equals(scope)) {
            node.executes(context -> ScriptDataCommand.run(context, name, verb, scope, "", null));
            if (keyed) {
                node.then(Commands.argument(KEY, Args.greedyString()).suggests(Suggest.provider((context, suggestions) -> ScriptDataCommand.suggestKeys(context, scope, suggestions)))
                        .executes(context -> ScriptDataCommand.run(context, name, verb, scope, "", StringArgumentType.getString(context, KEY))));
            }
            return node;
        }
        var subject = Commands.argument(ScriptDataCommand.SUBJECT, Args.word()).suggests(Suggest.provider((context, suggestions) -> ScriptDataCommand.suggestSubjects(context.getSource(), scope, suggestions)));
        if (!keyed) { return node.then(subject.executes(context -> ScriptDataCommand.run(context, name, verb, scope, StringArgumentType.getString(context, ScriptDataCommand.SUBJECT), null))); }
        return node.then(subject.then(Commands.argument(KEY, Args.greedyString()).suggests(Suggest.provider((context, suggestions) -> ScriptDataCommand.suggestKeys(context, scope, suggestions)))
                .executes(context -> ScriptDataCommand.run(context, name, verb, scope, StringArgumentType.getString(context, ScriptDataCommand.SUBJECT), StringArgumentType.getString(context, KEY)))));
    }
}
