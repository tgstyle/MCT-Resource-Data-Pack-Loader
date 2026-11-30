package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.items.ContentEnderInventory;
import mctmods.resourcedatapackloader.common.items.ContentEnderStore;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.GameProfileCache;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

final class CommandEnder {
    private static final String NAME = "name";
    private static final String SLOT = "slot";

    private CommandEnder() {}

    private interface Action {
        int run(CommandSourceStack source, Target target) throws CommandSyntaxException;
    }

    private record Target(String name, UUID owner, Level world, List<ItemStack> items) {}

    public static LiteralArgumentBuilder<CommandSourceStack> ender(String name) {
        return CommandLevels.gate("ender", Commands.literal("ender"))
                .then(Commands.argument(NAME, StringArgumentType.word()).suggests((context, builder) -> SharedSuggestionProvider.suggest(context.getSource().getServer().getPlayerNames(), builder))
                        .then(Commands.literal("list").executes(context -> with(context, name, "list", CommandEnder::list)))
                        .then(Commands.literal("give").executes(context -> with(context, name, "give", CommandEnder::give)))
                        .then(Commands.literal("clear").executes(context -> with(context, name, "clear", (source, target) -> clear(source, target, -1)))
                                .then(Commands.argument(SLOT, IntegerArgumentType.integer(1, ContentEnderInventory.STORE))
                                        .executes(context -> with(context, name, "clear", (source, target) -> clear(source, target, slot(context, target))))))
                        .then(Commands.literal("take")
                                .then(Commands.argument(SLOT, IntegerArgumentType.integer(1, ContentEnderInventory.STORE))
                                        .executes(context -> with(context, name, "take", (source, target) -> take(source, target, slot(context, target)))))));
    }

    private static int slot(CommandContext<CommandSourceStack> context, Target target) { return Math.clamp(IntegerArgumentType.getInteger(context, SLOT), 1, Math.max(1, target.items().size())) - 1; }

    private static int with(CommandContext<CommandSourceStack> context, String command, String rest, Action action) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        String name = StringArgumentType.getString(context, NAME);
        CommandShared.ran(source, command, "ender " + name + " " + rest);
        UUID owner = ownerOf(source, name);
        if (owner == null) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.enderunknown", name)); }
        Level world = source.getServer().overworld();
        List<ItemStack> items = ContentEnderStore.stacks(world, owner);
        if (items.isEmpty()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.enderunavailable")); }
        return action.run(source, new Target(name, owner, world, items));
    }

    private static UUID ownerOf(CommandSourceStack source, String name) {
        ServerPlayer online = source.getServer().getPlayerList().getPlayerByName(name);
        if (online != null) { return online.getUUID(); }
        GameProfileCache cache = source.getServer().getProfileCache();
        Optional<GameProfile> known = cache == null ? Optional.empty() : cache.get(name);
        return known.map(GameProfile::getId).orElse(null);
    }

    private static int list(CommandSourceStack source, Target target) {
        int held = 0;
        for (ItemStack stack : target.items()) { if (!stack.isEmpty()) { held++; } }
        if (held == 0) {
            CommandShared.send(source, ChatFormatting.YELLOW, CommandShared.tr("rdpl.command.enderempty", target.name()));
            return 0;
        }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.enderlist", target.name(), held));
        for (int i = 0; i < target.items().size(); i++) {
            ItemStack stack = target.items().get(i);
            if (!stack.isEmpty()) { CommandShared.send(source, ChatFormatting.WHITE, CommandShared.tr("rdpl.command.enderslot", i + 1, stack.getCount(), stack.getHoverName())); }
        }
        return held;
    }

    private static int give(CommandSourceStack source, Target target) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        ItemStack hand = player.getMainHandItem();
        if (hand.isEmpty()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.enderhands")); }
        List<ItemStack> items = target.items();
        int before = hand.getCount();
        String label = hand.getHoverName().getString();
        for (int i = 0; i < items.size() && !hand.isEmpty(); i++) {
            ItemStack held = items.get(i);
            if (held.isEmpty() || !ItemStack.isSameItemSameComponents(held, hand)) { continue; }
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
        if (moved == 0) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.enderfull", target.name(), label)); }
        ContentEnderStore.touch(target.world(), target.owner());
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.endergave", moved, label, target.name()));
        return moved;
    }

    private static int clear(CommandSourceStack source, Target target, int slot) {
        List<ItemStack> items = target.items();
        int cleared = 0;
        for (int i = 0; i < items.size(); i++) {
            if ((slot >= 0 && i != slot) || items.get(i).isEmpty()) { continue; }
            items.set(i, ItemStack.EMPTY);
            cleared++;
        }
        if (cleared > 0) { ContentEnderStore.touch(target.world(), target.owner()); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.endercleared", cleared, target.name()));
        return cleared;
    }

    private static int take(CommandSourceStack source, Target target, int slot) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        ItemStack stack = target.items().get(slot);
        if (stack.isEmpty()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.endernoslot", slot + 1, target.name())); }
        int before = stack.getCount();
        String label = stack.getHoverName().getString();
        ItemStack offered = stack.copy();
        Inventory inventory = player.getInventory();
        inventory.add(offered);
        int moved = before - offered.getCount();
        if (moved == 0) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.enderbagfull")); }
        target.items().set(slot, offered.isEmpty() ? ItemStack.EMPTY : offered);
        ContentEnderStore.touch(target.world(), target.owner());
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.endertook", moved, label, slot + 1, target.name()));
        return moved;
    }
}
