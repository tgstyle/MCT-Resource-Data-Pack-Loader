package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.dialogs.ContentDialogs;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.DialogDef;
import mctmods.resourcedatapackloader.core.util.Args;
import mctmods.resourcedatapackloader.core.util.Suggest;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.IdentifierArgument;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

final class CommandTalk {
    private CommandTalk() {}

    static LiteralArgumentBuilder<CommandSourceStack> talk(String name) {
        return Commands.literal("talk").then(Commands.argument("number", Args.integer(1)).executes(context -> pick(context, name)))
                .then(Commands.literal("open").requires(CommandShared.needs(() -> CommandLevels.named("talk open")))
                        .then(Commands.argument("targets", EntityArgument.players())
                                .then(Commands.argument("dialog", IdentifierArgument.id()).suggests(Suggest.provider((_, suggestions) -> Suggest.of(ContentDialogs.keys(), suggestions)))
                                        .then(Commands.argument("npc", EntityArgument.entity()).executes(context -> open(context, name))))));
    }

    private static int open(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        Identifier asked = IdentifierArgument.getId(context, "dialog");
        CommandShared.ran(source, name, "talk open " + asked);
        DialogDef def = ContentDialogs.find(asked.toString());
        if (def == null) { def = ContentDialogs.find(asked.getPath()); }
        if (def == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.nodialog", asked.toString())); }
        Collection<ServerPlayer> players = EntityArgument.getPlayers(context, "targets");
        Entity npc = EntityArgument.getEntity(context, "npc");
        for (ServerPlayer player : players) {
            if (player.level() != npc.level() || npc.distanceTo(player) > DialogTalk.REACH) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.talkfar", player.getName())); }
        }
        EntityVariantDef variant = ContentEntities.def(npc);
        for (ServerPlayer player : players) { DialogTalk.open(player, npc, variant == null ? "" : variant.name(), def); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.talkopened", def.key(), players.size()));
        return players.size();
    }

    private static int pick(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        int number = IntegerArgumentType.getInteger(context, "number");
        CommandShared.ran(source, name, "talk " + number);
        ServerPlayer player = source.getPlayer();
        if (player == null || DialogTalk.idle(player)) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.notalking")); }
        DialogTalk.pick(player, number);
        return 1;
    }
}
