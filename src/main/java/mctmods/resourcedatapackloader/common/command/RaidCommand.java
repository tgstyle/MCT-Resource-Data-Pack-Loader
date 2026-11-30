package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.RaidDef;
import mctmods.resourcedatapackloader.common.raids.ActiveRaid;
import mctmods.resourcedatapackloader.common.raids.ContentRaids;
import mctmods.resourcedatapackloader.common.raids.RaidStorage;
import mctmods.resourcedatapackloader.common.raids.RaidTarget;
import mctmods.resourcedatapackloader.common.raids.RaidTargets;
import mctmods.resourcedatapackloader.common.raids.base.RaidOwner;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.WorldServer;

final class RaidCommand {
    private RaidCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length < 2 || args.length > 5) { throw new WrongUsageException(usage); }
        if ("list".equals(args[1]) && args.length == 2) {
            list(server, sender);
            return;
        }
        if ("stop".equals(args[1]) && args.length <= 3) {
            stop(server, sender, args.length == 3 ? args[2] : null);
            return;
        }
        RaidDef def = ContentRaids.def(new ResourceLocation(args[1]));
        if (def == null) { throw new CommandException(Lang.tr(sender, "rdpl.command.noraid", args[1])); }
        if (args.length == 5) {
            WorldServer world = (WorldServer) sender.getEntityWorld();
            BlockPos at = CommandBase.parseBlockPos(sender, args, 2, false);
            if (!ContentRaids.begin(world, def, at)) { throw new CommandException(Lang.tr(sender, "rdpl.command.raidbusy", def.registryName.toString())); }
            CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.raidstarted", def.registryName.toString(), at.getX(), at.getY(), at.getZ()));
            return;
        }
        RaidTarget.Kind kind = args.length >= 3 ? forced(args[2]) : null;
        if (args.length == 4 && kind == null || args.length == 3 && kind == RaidTarget.Kind.PLAYER) { throw new WrongUsageException(usage); }
        String named = args.length == 4 ? args[3] : args.length == 3 && kind == null ? args[2] : null;
        EntityPlayerMP player = CommandShared.target(server, sender, named);
        WorldServer world = player.getServerWorld();
        if (kind != null && RaidStorage.get(world).ownerRaid(RaidOwner.of(player)) != null) { throw new CommandException(Lang.tr(sender, "rdpl.command.raidownerbusy", def.registryName.toString(), player.getName())); }
        RaidTarget target = kind == null ? RaidTargets.commanded(world, player, def) : RaidTargets.resolve(world, player, def, kind);
        if (target == null) { throw new CommandException(Lang.tr(sender, kind == null ? "rdpl.command.raidnotarget" : "rdpl.command.raidnobase", def.registryName.toString(), player.getName())); }
        if (!RaidTargets.launch(world, player, def, target)) { throw new CommandException(Lang.tr(sender, "rdpl.command.raidownerbusy", def.registryName.toString(), player.getName())); }
        BlockPos at = target.center();
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.raidstarted", def.registryName.toString(), at.getX(), at.getY(), at.getZ()));
    }

    private static void list(MinecraftServer server, ICommandSender sender) {
        int shown = 0;
        for (WorldServer world : server.worlds) {
            for (ActiveRaid raid : RaidStorage.get(world).active()) {
                BlockPos at = raid.center();
                CommandShared.send(sender, TextFormatting.YELLOW, Lang.tr(sender, "rdpl.command.raidlisted", raid.def().registryName.toString(), raid.kind().key(), world.provider.getDimension(), at.getX(), at.getY(), at.getZ(), raid.wave(), raid.waves()));
                shown++;
            }
        }
        if (shown == 0) { CommandShared.send(sender, TextFormatting.GRAY, Lang.tr(sender, "rdpl.command.raidnone")); }
    }

    private static void stop(MinecraftServer server, ICommandSender sender, @Nullable String which) throws CommandException {
        ResourceLocation id = null;
        EntityPlayerMP who = null;
        if (which != null) {
            RaidDef def = which.indexOf(':') >= 0 ? ContentRaids.def(new ResourceLocation(which)) : null;
            if (def != null) { id = def.registryName; }
            else { who = CommandBase.getPlayer(server, sender, which); }
        }
        int stopped = 0;
        for (WorldServer world : server.worlds) {
            for (ActiveRaid raid : RaidStorage.get(world).active()) {
                boolean match = which == null || id != null && id.equals(raid.def().registryName)
                        || who != null && (raid.owner() != 0 && raid.owner() == RaidOwner.of(who) || who.getUniqueID().equals(raid.target()));
                if (!match) { continue; }
                raid.stop(world, "stopped by " + sender.getName());
                stopped++;
            }
        }
        if (stopped == 0) { throw new CommandException(Lang.tr(sender, "rdpl.command.raidnostop")); }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.raidstopped", stopped));
    }

    static List<String> complete(MinecraftServer server, String[] args) {
        if (args.length == 2) {
            List<String> options = new ArrayList<>(Arrays.asList("list", "stop"));
            options.addAll(ContentRaids.keys());
            return CommandBase.getListOfStringsMatchingLastWord(args, options);
        }
        if (args.length == 3 && "stop".equals(args[1])) {
            List<String> options = new ArrayList<>(ContentRaids.keys());
            options.addAll(Arrays.asList(server.getOnlinePlayerNames()));
            return CommandBase.getListOfStringsMatchingLastWord(args, options);
        }
        if (args.length == 3) {
            List<String> options = new ArrayList<>(Arrays.asList("base", "player"));
            options.addAll(Arrays.asList(server.getOnlinePlayerNames()));
            return CommandBase.getListOfStringsMatchingLastWord(args, options);
        }
        if (args.length == 4 && forced(args[2]) != null) { return CommandBase.getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames()); }
        return Collections.emptyList();
    }

    @Nullable private static RaidTarget.Kind forced(String word) {
        if ("base".equals(word)) { return RaidTarget.Kind.BASE; }
        return "player".equals(word) ? RaidTarget.Kind.PLAYER : null;
    }
}
