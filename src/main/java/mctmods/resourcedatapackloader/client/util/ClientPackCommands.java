package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.common.command.custom.ClientCommandActions;
import mctmods.resourcedatapackloader.common.command.custom.PackCommands;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;

import com.mojang.brigadier.CommandDispatcher;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.commands.CommandSourceStack;

public final class ClientPackCommands {
    private static final Set<String> NAMES = new HashSet<>();

    private ClientPackCommands() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        NAMES.clear();
        PackCommands.registerClient(dispatcher, NAMES, ClientPackCommands::run);
    }

    public static void refresh() {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection != null) { LineClientCommands.refresh(connection); }
    }

    static boolean owns(String name) { return NAMES.contains(name); }

    private static void run(String name, @Nullable ScriptRef script, ClientCommandActions actions, Map<String, Object> bindings) {
        String verdict = ClientScripts.run(script, "client command /" + name, Minecraft.getInstance().player, bindings);
        if (!ScriptEngine.CANCEL.equals(verdict)) { ClientActions.run("Client command /" + name, actions.show(), actions.hide(), actions.sound(), actions.volume(), actions.pitch()); }
    }
}
