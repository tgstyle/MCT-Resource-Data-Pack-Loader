package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

final class CommandLocks {
    private static final int SHOWN = 10;
    private static final String PLAYER = "player";

    private CommandLocks() {}

    public static LiteralArgumentBuilder<CommandSourceStack> locks(String name) {
        return CommandLevels.gate("locks", Commands.literal("locks"))
                .executes(context -> run(context, name, context.getSource().getPlayerOrException()))
                .then(Commands.argument(PLAYER, EntityArgument.player()).executes(context -> run(context, name, EntityArgument.getPlayer(context, PLAYER))));
    }

    private static int run(CommandContext<CommandSourceStack> context, String command, ServerPlayer player) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, command, "locks " + player.getGameProfile().getName());
        if (!RecipeLocks.any()) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.locksnone"));
            return 0;
        }
        Set<String> open = new TreeSet<>(ContentItemLocks.open(player));
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.locksopen", player.getGameProfile().getName(), open.size(), ContentItemLocks.count()));
        if (!open.isEmpty()) { CommandShared.send(source, ChatFormatting.WHITE, Component.literal("  " + String.join(", ", open))); }
        List<String> barred = new ArrayList<>(new TreeSet<>(RecipeLocks.barred(player)));
        barred.removeIf(RecipeLocks::marksOutput);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.locksbarred", barred.size()));
        if (!barred.isEmpty()) {
            String more = barred.size() > SHOWN ? CommandShared.tr("rdpl.command.locksmore", barred.size() - SHOWN).getString() : "";
            CommandShared.send(source, ChatFormatting.WHITE, Component.literal("  " + String.join(", ", barred.subList(0, Math.min(SHOWN, barred.size()))) + more));
        }
        return 1;
    }
}
