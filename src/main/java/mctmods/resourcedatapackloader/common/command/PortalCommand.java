package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.gates.PortalStorage;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

final class PortalCommand {
    private static final String ALL = "all";

    private PortalCommand() {}

    static CompletableFuture<Suggestions> suggestDimensions(CommandContext<CommandSourceStack> context, SuggestionsBuilder suggestions) {
        List<String> choices = new ArrayList<>();
        choices.add(ALL);
        for (ServerLevel level : context.getSource().getServer().getAllLevels()) { choices.add(level.dimension().location().toString()); }
        return SharedSuggestionProvider.suggest(choices, suggestions);
    }

    static int list(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, "player");
        String who = player.getGameProfile().getName();
        CommandShared.ran(source, name, "portal list " + who);
        Map<ResourceLocation, BlockPos> remembered = PortalStorage.remembered(player);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portalremembered", who, remembered.size()));
        for (Map.Entry<ResourceLocation, BlockPos> entry : remembered.entrySet()) { CommandShared.send(source, ChatFormatting.WHITE, CommandShared.tr("rdpl.command.portalat", entry.getKey().toString(), spot(entry.getValue()))); }
        for (ServerLevel level : source.getServer().getAllLevels()) {
            List<BlockPos> owned = PortalStorage.ownedBy(level, player.getUUID());
            if (owned.isEmpty()) { continue; }
            List<String> spots = new ArrayList<>();
            for (BlockPos pos : owned) { spots.add(spot(pos)); }
            CommandShared.send(source, ChatFormatting.WHITE, CommandShared.tr("rdpl.command.portalowned", level.dimension().location().toString(), owned.size(), String.join("; ", spots)));
        }
        return 1;
    }

    static int forgetAll(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException { return forget(context, name, ALL); }

    static int forgetOne(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException { return forget(context, name, StringArgumentType.getString(context, "dimension").trim()); }

    private static int forget(CommandContext<CommandSourceStack> context, String name, String which) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = EntityArgument.getPlayer(context, "player");
        String who = player.getGameProfile().getName();
        CommandShared.ran(source, name, "portal forget " + who + " " + which);
        ResourceLocation dimension = ALL.equals(which) ? null : ResourceLocation.tryParse(which);
        if (dimension == null && !ALL.equals(which)) {
            CommandShared.send(source, ChatFormatting.RED, CommandShared.tr("rdpl.command.nodimension", which));
            return 0;
        }
        int removed = PortalStorage.forgetRemembered(player, dimension);
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.portalforgot", who, removed));
        return 1;
    }

    private static String spot(BlockPos pos) { return pos.getX() + " " + pos.getY() + " " + pos.getZ(); }
}
