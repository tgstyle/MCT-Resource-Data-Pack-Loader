package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.common.command.custom.ClientCommandActions;
import mctmods.resourcedatapackloader.common.command.custom.CommandArg;
import mctmods.resourcedatapackloader.common.command.custom.CommandDef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) final class ClientPackCommand extends CommandBase {
    private final String name;
    private final CommandDef def;

    ClientPackCommand(String name, CommandDef def) {
        this.name = name;
        this.def = def;
    }

    @Override @Nonnull public String getName() { return name; }

    @Override @Nonnull public String getUsage(@Nonnull ICommandSender sender) { return def.usage; }

    @Override public int getRequiredPermissionLevel() { return 0; }

    @Override public boolean checkPermission(@Nullable MinecraftServer server, @Nonnull ICommandSender sender) { return true; }

    @Override public void execute(@Nullable MinecraftServer server, @Nonnull ICommandSender sender, @Nonnull String[] given) throws CommandException {
        int required = 0;
        for (CommandArg arg : def.args) {
            if (!arg.optional) { required++; }
        }
        boolean open = !def.args.isEmpty() && def.args.get(def.args.size() - 1).text();
        if (given.length < required || !open && given.length > def.args.size()) { throw new WrongUsageException(def.usage); }
        Map<String, Object> bindings = new HashMap<>();
        for (int i = 0; i < def.args.size(); i++) {
            CommandArg arg = def.args.get(i);
            bindings.put(arg.name, arg.typed(arg.value(null, sender, given, i, def.usage, true)));
        }
        String verdict = ClientScripts.run(def.script, "client command /" + name, Minecraft.getMinecraft().player, bindings);
        ClientCommandActions actions = def.actions;
        if (actions != null && !ScriptEngine.CANCEL.equals(verdict)) { ClientActions.run("Client command /" + name, actions.show, actions.hide, actions.sound, actions.volume, actions.pitch); }
    }
}
