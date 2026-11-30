package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.weights.CarriedWeight;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.weights.PlayerWeights;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

final class CommandWeight {
    private CommandWeight() {}

    static LiteralArgumentBuilder<CommandSourceStack> weight(String name) {
        return Commands.literal("weight").requires(source -> source.hasPermission(Math.min(CommandLevels.named(CommandLevels.WEIGHT_OWN), CommandLevels.named(CommandLevels.WEIGHT))))
                .executes(context -> own(context, name))
                .then(Commands.literal("held").requires(source -> source.hasPermission(CommandLevels.named(CommandLevels.WEIGHT))).executes(context -> held(context, name)))
                .then(Commands.argument("player", EntityArgument.player()).requires(source -> source.hasPermission(CommandLevels.named(CommandLevels.WEIGHT))).executes(context -> run(context, name, EntityArgument.getPlayer(context, "player"))));
    }

    private static int own(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        if (!source.hasPermission(CommandLevels.named(CommandLevels.WEIGHT_OWN))) { return CommandShared.refuse(source, CommandShared.tr("commands.help.failed")); }
        return run(context, name, source.getPlayerOrException());
    }

    private static int held(CommandContext<CommandSourceStack> context, String name) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayerOrException();
        CommandShared.ran(source, name, "weight held");
        if (!ContentWeights.any()) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.weightoff"));
            return 0;
        }
        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.weightnoheld")); }
        long each = CarriedWeight.single(player, stack, ContentWeights.settings());
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.weightheld", stack.getHoverName(), PlayerWeights.thousandths((int) each), stack.getCount(), PlayerWeights.thousandths((int) (each * stack.getCount())), PlayerWeights.thousandths(ContentWeights.of(stack))));
        return 1;
    }

    private static int run(CommandContext<CommandSourceStack> context, String name, ServerPlayer player) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "weight " + player.getGameProfile().getName());
        if (!ContentWeights.any()) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.weightoff"));
            return 0;
        }
        PlayerWeights.Entry entry = PlayerWeights.current(player);
        String speed = String.format(Locale.ROOT, "%.4f", player.getAttributeValue(Attributes.MOVEMENT_SPEED));
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.weight", player.getGameProfile().getName(), PlayerWeights.thousandths(entry.total), PlayerWeights.thousandths(entry.limit), entry.tier + 1, speed));
        return 1;
    }
}
