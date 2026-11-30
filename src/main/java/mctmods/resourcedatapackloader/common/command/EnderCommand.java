package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.gui.EnderStore;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.mojang.authlib.GameProfile;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

final class EnderCommand {
    private static final List<String> ACTIONS = Arrays.asList("list", "give", "clear", "take");

    private EnderCommand() {}

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        if (args.length == 3) { return CommandBase.getListOfStringsMatchingLastWord(args, ACTIONS); }
        return Collections.emptyList();
    }

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length < 3 || args.length > 4) { throw new WrongUsageException(usage); }
        String name = args[1];
        UUID owner = ownerOf(server, sender, name);
        World world = server.getWorld(0);
        List<ItemStack> items = EnderStore.stacks(world, owner);
        if (items.isEmpty()) { throw new CommandException(Lang.tr(sender, "rdpl.command.enderunavailable")); }
        String action = args[2];
        if ("list".equals(action) && args.length == 3) { list(sender, name, items); }
        else if ("give".equals(action) && args.length == 3) { give(sender, world, owner, name, items); }
        else if ("clear".equals(action)) { clear(sender, world, owner, name, items, args.length == 4 ? slot(args[3], items) : -1); }
        else if ("take".equals(action) && args.length == 4) { take(sender, world, owner, name, items, slot(args[3], items)); }
        else { throw new WrongUsageException(usage); }
    }

    private static UUID ownerOf(MinecraftServer server, ICommandSender sender, String name) throws CommandException {
        EntityPlayerMP online = server.getPlayerList().getPlayerByUsername(name);
        if (online != null) { return online.getUniqueID(); }
        GameProfile known = server.getPlayerProfileCache().getGameProfileForUsername(name);
        if (known == null) { throw new CommandException(Lang.tr(sender, "rdpl.command.enderunknown", name)); }
        return known.getId();
    }

    private static int slot(String text, List<ItemStack> items) throws CommandException { return CommandBase.parseInt(text, 1, Math.max(1, items.size())) - 1; }

    private static void list(ICommandSender sender, String name, List<ItemStack> items) {
        int held = 0;
        for (ItemStack stack : items) { if (!stack.isEmpty()) { held++; } }
        if (held == 0) {
            CommandShared.send(sender, TextFormatting.YELLOW, Lang.tr(sender, "rdpl.command.enderempty", name));
            return;
        }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.enderlist", name, held));
        for (int i = 0; i < items.size(); i++) {
            ItemStack stack = items.get(i);
            if (!stack.isEmpty()) { CommandShared.send(sender, TextFormatting.WHITE, Lang.tr(sender, "rdpl.command.enderslot", i + 1, stack.getCount(), stack.getDisplayName())); }
        }
    }

    private static void give(ICommandSender sender, World world, UUID owner, String name, List<ItemStack> items) throws CommandException {
        EntityPlayerMP player = CommandBase.getCommandSenderAsPlayer(sender);
        ItemStack hand = player.getHeldItemMainhand();
        if (hand.isEmpty()) { throw new CommandException(Lang.tr(sender, "rdpl.command.enderhands")); }
        int before = hand.getCount();
        String label = hand.getDisplayName();
        for (int i = 0; i < items.size() && !hand.isEmpty(); i++) {
            ItemStack held = items.get(i);
            if (held.isEmpty() || !ItemStack.areItemsEqual(held, hand) || !ItemStack.areItemStackTagsEqual(held, hand)) { continue; }
            int moved = Math.min(hand.getCount(), held.getMaxStackSize() - held.getCount());
            held.grow(moved);
            hand.shrink(moved);
        }
        for (int i = 0; i < items.size() && !hand.isEmpty(); i++) {
            if (!items.get(i).isEmpty()) { continue; }
            items.set(i, hand.copy());
            hand.setCount(0);
        }
        int moved = before - hand.getCount();
        if (moved == 0) { throw new CommandException(Lang.tr(sender, "rdpl.command.enderfull", name, label)); }
        EnderStore.touch(world, owner);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.endergave", moved, label, name));
    }

    private static void clear(ICommandSender sender, World world, UUID owner, String name, List<ItemStack> items, int slot) {
        int cleared = 0;
        for (int i = 0; i < items.size(); i++) {
            if ((slot >= 0 && i != slot) || items.get(i).isEmpty()) { continue; }
            items.set(i, ItemStack.EMPTY);
            cleared++;
        }
        if (cleared > 0) { EnderStore.touch(world, owner); }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.endercleared", cleared, name));
    }

    private static void take(ICommandSender sender, World world, UUID owner, String name, List<ItemStack> items, int slot) throws CommandException {
        EntityPlayerMP player = CommandBase.getCommandSenderAsPlayer(sender);
        ItemStack stack = items.get(slot);
        if (stack.isEmpty()) { throw new CommandException(Lang.tr(sender, "rdpl.command.endernoslot", slot + 1, name)); }
        int before = stack.getCount();
        String label = stack.getDisplayName();
        ItemStack offered = stack.copy();
        player.inventory.addItemStackToInventory(offered);
        int moved = before - offered.getCount();
        if (moved == 0) { throw new CommandException(Lang.tr(sender, "rdpl.command.enderbagfull")); }
        items.set(slot, offered.isEmpty() ? ItemStack.EMPTY : offered);
        EnderStore.touch(world, owner);
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.endertook", moved, label, slot + 1, name));
    }
}
