package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.weights.CarriedWeight;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.weights.PlayerWeights;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class WeightCommand {
    private static final String HELD = "held";

    private WeightCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (!ContentWeights.any()) {
            CommandShared.send(sender, TextFormatting.YELLOW, Lang.tr(sender, "rdpl.command.weightoff"));
            return;
        }
        if (args.length > 1 && HELD.equals(args[1])) {
            held(sender);
            return;
        }
        EntityPlayerMP player = args.length > 1 ? CommandBase.getPlayer(server, sender, args[1]) : CommandBase.getCommandSenderAsPlayer(sender);
        PlayerWeights.Entry entry = PlayerWeights.current(player);
        String speed = String.format(Locale.ROOT, "%.4f", player.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).getAttributeValue());
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.weight", player.getName(), PlayerWeights.thousandths(entry.total), PlayerWeights.thousandths(entry.limit), entry.tier + 1, speed));
    }

    private static void held(ICommandSender sender) throws CommandException {
        EntityPlayerMP player = CommandBase.getCommandSenderAsPlayer(sender);
        ItemStack stack = player.getHeldItemMainhand();
        if (stack.isEmpty()) { throw new CommandException(Lang.tr(sender, "rdpl.command.weightnoheld")); }
        long each = CarriedWeight.single(stack, ContentWeights.settings());
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.weightheld", stack.getDisplayName(), PlayerWeights.thousandths((int) each), stack.getCount(), PlayerWeights.thousandths((int) (each * stack.getCount())), PlayerWeights.thousandths(ContentWeights.of(stack))));
    }

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) {
            List<String> names = new ArrayList<>(Arrays.asList(server.getOnlinePlayerNames()));
            names.add(HELD);
            return CommandBase.getListOfStringsMatchingLastWord(args, names);
        }
        return Collections.emptyList();
    }
}
