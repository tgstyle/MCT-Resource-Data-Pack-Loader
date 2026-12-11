package mctmods.resourcedatapackloader.common.command.custom;

import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.util.entity.Functions;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;

final class PackCommand extends CommandBase {
    private static final int GONE = 5;
    private final String name;

    PackCommand(String name) { this.name = name; }

    @Nullable private CommandDef def() { return PackCommands.def(name); }

    @Override @Nonnull public String getName() { return name; }

    @Override @Nonnull public String getUsage(@Nonnull ICommandSender sender) {
        CommandDef def = def();
        return def == null ? "/" + name : def.usage;
    }

    @Override public int getRequiredPermissionLevel() {
        CommandDef def = def();
        return def == null ? GONE : def.permission;
    }

    @Override public boolean checkPermission(@Nonnull MinecraftServer server, @Nonnull ICommandSender sender) {
        CommandDef def = def();
        return def != null && (def.permission == 0 || sender.canUseCommand(def.permission, name));
    }

    @Override public void execute(@Nonnull MinecraftServer server, @Nonnull ICommandSender sender, @Nonnull String[] given) throws CommandException {
        CommandDef def = def();
        if (def == null) { throw new CommandException("The command /" + name + " is no longer defined by any pack"); }
        if (def.keybind != null) {
            if (!(sender instanceof EntityPlayerMP)) { throw new CommandException("The command /" + name + " needs a player"); }
            Keybinds.press((EntityPlayerMP) sender, def.keybind);
            return;
        }
        int required = 0;
        for (CommandArg arg : def.args) {
            if (!arg.optional) { required++; }
        }
        boolean open = !def.args.isEmpty() && def.args.get(def.args.size() - 1).text();
        if (given.length < required || !open && given.length > def.args.size()) { throw new WrongUsageException(def.usage); }
        Map<String, String> values = new LinkedHashMap<>();
        for (int i = 0; i < def.args.size(); i++) {
            CommandArg arg = def.args.get(i);
            values.put(arg.name, arg.value(server, sender, given, i, def.usage, def.runs == null));
        }
        if (def.runs != null) { Functions.runWith(sender, def.runs, "The command /" + name, values); }
        else { CommandScript.run(server, sender, name, def.script, def.args, values); }
    }

    @Override @Nonnull public List<String> getTabCompletions(@Nonnull MinecraftServer server, @Nonnull ICommandSender sender, @Nonnull String[] given, @Nullable BlockPos target) {
        CommandArg arg = at(given.length - 1);
        return arg != null && arg.player() ? getListOfStringsMatchingLastWord(given, server.getOnlinePlayerNames()) : Collections.emptyList();
    }

    @Override public boolean isUsernameIndex(@Nonnull String[] given, int index) {
        CommandArg arg = at(index);
        return arg != null && arg.player();
    }

    @Nullable private CommandArg at(int index) {
        CommandDef def = def();
        return def == null ? null : def.at(index);
    }
}
