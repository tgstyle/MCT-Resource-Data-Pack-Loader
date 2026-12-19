package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.RaidDef;
import mctmods.resourcedatapackloader.common.raids.ActiveRaid;
import mctmods.resourcedatapackloader.common.raids.ContentRaids;
import mctmods.resourcedatapackloader.common.raids.RaidStorage;
import mctmods.resourcedatapackloader.common.raids.RaidTarget;
import mctmods.resourcedatapackloader.common.raids.RaidTargets;
import mctmods.resourcedatapackloader.common.raids.base.RaidOwner;
import mctmods.resourcedatapackloader.core.util.Args;
import mctmods.resourcedatapackloader.core.util.Suggest;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.IdentifierArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

final class CommandRaids {
    private CommandRaids() {}

    static LiteralArgumentBuilder<CommandSourceStack> raid(String name) {
        return Commands.literal("raid").requires(CommandShared.needs(() -> CommandLevels.named("raid")))
                .then(Commands.literal("list").executes(context -> list(context, name)))
                .then(Commands.literal("stop")
                        .executes(context -> stop(context, name, null))
                        .then(Commands.argument("which", Args.greedyString()).suggests(Suggest.provider((context, suggestions) -> Suggest.of(stoppable(context.getSource()), suggestions)))
                                .executes(context -> stop(context, name, StringArgumentType.getString(context, "which")))))
                .then(Commands.argument("raid", IdentifierArgument.id()).suggests(Suggest.provider((_, suggestions) -> Suggest.of(ContentRaids.keys(), suggestions)))
                        .executes(context -> target(context, name, context.getSource().getPlayerOrException(), null))
                        .then(Commands.literal("base")
                                .executes(context -> target(context, name, context.getSource().getPlayerOrException(), RaidTarget.Kind.BASE))
                                .then(Commands.argument("player", EntityArgument.player()).executes(context -> target(context, name, EntityArgument.getPlayer(context, "player"), RaidTarget.Kind.BASE))))
                        .then(Commands.literal("player")
                                .then(Commands.argument("player", EntityArgument.player()).executes(context -> target(context, name, EntityArgument.getPlayer(context, "player"), RaidTarget.Kind.PLAYER))))
                        .then(Commands.argument("named", EntityArgument.player()).executes(context -> target(context, name, EntityArgument.getPlayer(context, "named"), null)))
                        .then(Commands.argument("pos", BlockPosArgument.blockPos()).executes(context -> start(context, name, context.getSource().getLevel(), BlockPosArgument.getBlockPos(context, "pos")))));
    }

    private static int target(CommandContext<CommandSourceStack> context, String name, ServerPlayer player, @Nullable RaidTarget.Kind kind) {
        CommandSourceStack source = context.getSource();
        Identifier asked = IdentifierArgument.getId(context, "raid");
        CommandShared.ran(source, name, "raid " + asked + (kind == null ? "" : " " + kind.key()) + " " + player.getGameProfile().name());
        RaidDef def = ContentRaids.def(asked);
        if (def == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.noraid", asked.toString())); }
        ServerLevel level = player.level();
        String who = player.getGameProfile().name();
        if (kind != null && RaidStorage.get(level).ownerRaid(RaidOwner.of(player)) != null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.raidownerbusy", asked.toString(), who)); }
        RaidTarget target = kind == null ? RaidTargets.commanded(level, player, def) : RaidTargets.resolve(level, player, def, kind);
        if (target == null) { return CommandShared.refuse(source, CommandShared.tr(kind == null ? "rdpl.command.raidnotarget" : "rdpl.command.raidnobase", asked.toString(), who)); }
        if (!RaidTargets.launch(level, player, def, target)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.raidownerbusy", asked.toString(), who)); }
        BlockPos at = target.center();
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.raidstarted", asked.toString(), at.getX(), at.getY(), at.getZ()));
        return 1;
    }

    private static List<String> stoppable(CommandSourceStack source) {
        List<String> options = new ArrayList<>(ContentRaids.keys());
        options.addAll(Arrays.asList(source.getServer().getPlayerNames()));
        return options;
    }

    private static int list(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "raid list");
        int shown = 0;
        for (ServerLevel level : source.getServer().getAllLevels()) {
            for (ActiveRaid raid : RaidStorage.get(level).active()) {
                BlockPos at = raid.center();
                CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.raidlisted", raid.def().key().toString(), raid.kind().key(), level.dimension().identifier().toString(), at.getX(), at.getY(), at.getZ(), raid.wave(), raid.waves()));
                shown++;
            }
        }
        if (shown == 0) { CommandShared.send(source, ChatFormatting.GRAY, CommandShared.tr("rdpl.command.raidnone")); }
        return shown;
    }

    private static int stop(CommandContext<CommandSourceStack> context, String name, @Nullable String which) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "raid stop" + (which == null ? "" : " " + which));
        Identifier id = null;
        ServerPlayer who = null;
        if (which != null) {
            Identifier parsed = which.indexOf(':') >= 0 ? Identifier.tryParse(which) : null;
            RaidDef def = parsed == null ? null : ContentRaids.def(parsed);
            if (def != null) { id = def.key(); }
            else {
                who = source.getServer().getPlayerList().getPlayerByName(which);
                if (who == null) { return CommandShared.refuse(source, CommandShared.tr("argument.entity.notfound.player")); }
            }
        }
        int stopped = 0;
        for (ServerLevel level : source.getServer().getAllLevels()) {
            for (ActiveRaid raid : RaidStorage.get(level).active()) {
                boolean match = which == null || id != null && id.equals(raid.def().key())
                        || who != null && (raid.owner() != 0 && raid.owner() == RaidOwner.of(who) || who.getUUID().equals(raid.target()));
                if (!match) { continue; }
                raid.stop(level, "stopped by " + source.getTextName());
                stopped++;
            }
        }
        if (stopped == 0) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.raidnostop")); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.raidstopped", stopped));
        return stopped;
    }

    private static int start(CommandContext<CommandSourceStack> context, String name, ServerLevel level, BlockPos at) {
        CommandSourceStack source = context.getSource();
        Identifier asked = IdentifierArgument.getId(context, "raid");
        CommandShared.ran(source, name, "raid " + asked);
        RaidDef def = ContentRaids.def(asked);
        if (def == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.noraid", asked.toString())); }
        if (!ContentRaids.begin(level, def, at)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.raidbusy", asked.toString())); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.raidstarted", asked.toString(), at.getX(), at.getY(), at.getZ()));
        return 1;
    }
}
