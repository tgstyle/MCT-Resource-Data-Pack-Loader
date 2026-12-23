package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.command.custom.CommandDef;
import mctmods.resourcedatapackloader.common.command.custom.PackCommands;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.command.ICommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientPackCommands {
    private static final Map<String, ClientPackCommand> INSTANCES = new HashMap<>();

    private ClientPackCommands() {}

    public static void refresh() {
        Map<String, ICommand> registry = ClientCommandHandler.instance.getCommands();
        Map<String, CommandDef> found = PackCommands.clientDefs();
        for (Map.Entry<String, ClientPackCommand> entry : INSTANCES.entrySet()) {
            if (registry.get(entry.getKey()) == entry.getValue()) { registry.remove(entry.getKey()); }
        }
        INSTANCES.clear();
        for (Map.Entry<String, CommandDef> entry : found.entrySet()) {
            String name = entry.getKey();
            if (registry.containsKey(name)) {
                ContentLog.LOGGER.error("Client command /{} is already used by another client command, ignoring it", name);
                continue;
            }
            ClientPackCommand command = new ClientPackCommand(name, entry.getValue());
            INSTANCES.put(name, command);
            ClientCommandHandler.instance.registerCommand(command);
        }
    }
}
