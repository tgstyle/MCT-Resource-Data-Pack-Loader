package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.gates.GateStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

final class CommandGates {
    private CommandGates() {}

    static CompletableFuture<Suggestions> suggestGates(SuggestionsBuilder suggestions) {
        List<String> names = new ArrayList<>();
        for (GateDef def : ContentGates.all()) { names.add(def.key().getPath()); }
        return SharedSuggestionProvider.suggest(names, suggestions);
    }

    private static boolean noGates(CommandSourceStack source) {
        if (!ContentGates.idle()) { return false; }
        CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.nogates"));
        return true;
    }

    static int gateList(CommandContext<CommandSourceStack> context, String name) {
        CommandShared.ran(context.getSource(), name, "gate list");
        gates(context.getSource());
        return 1;
    }

    static void gates(CommandSourceStack source) {
        if (noGates(source)) { return; }
        Collection<GateDef> defs = ContentGates.all();
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.gates", defs.size()));
        for (GateDef def : defs) {
            MutableComponent line = Component.literal("  " + def.key() + "  dimension=" + (def.dimension() == null ? "-" : def.dimension()) + " scope=" + def.scope());
            if (def.open()) { line.append(Lang.tr(source.getPlayer(), "rdpl.command.open")); }
            CommandShared.send(source, ChatFormatting.WHITE, line);
        }
    }

    static void blockedReport(CommandSourceStack source, Map<String, Integer> blocked, String none, String some) {
        if (blocked.isEmpty()) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr(none));
            return;
        }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr(some));
        for (Map.Entry<String, Integer> entry : blocked.entrySet()) { CommandShared.send(source, ChatFormatting.GRAY, Component.literal("  " + entry.getKey() + ": " + entry.getValue())); }
    }

    static void gatesFor(CommandSourceStack source, ServerPlayer player) {
        if (noGates(source)) { return; }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.gatesfor", player.getGameProfile().getName()));
        for (GateDef def : ContentGates.all()) {
            boolean admitted = !ContentGates.bars(player, def);
            CommandShared.send(source, admitted ? ChatFormatting.WHITE : ChatFormatting.GRAY, Component.literal("  " + def.key())
                    .append(Lang.tr(source.getPlayer(), admitted ? "rdpl.command.open" : "rdpl.command.closed"))
                    .append(Component.literal("  granted=" + GateStorage.unlocked(player, def)).withStyle(ChatFormatting.GRAY)));
        }
    }

    static int gateFor(CommandContext<CommandSourceStack> context, String name, boolean grant) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, "player");
        String asked = StringArgumentType.getString(context, "gate").trim();
        CommandShared.ran(source, name, "gate " + (grant ? "grant " : "revoke ") + player.getGameProfile().getName() + " " + asked);
        if (noGates(source)) { return 0; }
        GateDef def = ContentGates.find(asked);
        if (def == null) {
            CommandShared.send(source, ChatFormatting.RED, CommandShared.tr("rdpl.command.nogate", asked));
            return 0;
        }
        if (grant && !ContentGates.unlock(player, def, false)) {
            CommandShared.send(source, ChatFormatting.RED, CommandShared.tr("rdpl.command.gatenoteam", def.key().toString(), player.getGameProfile().getName()));
            return 0;
        }
        if (!grant) { ContentGates.lock(player, def); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr(grant ? "rdpl.command.gateopened" : "rdpl.command.gateclosed", def.key().toString(),player.getGameProfile().getName(), def.scope()));
        return 1;
    }
}
