package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.common.command.custom.ClientCommandActions;
import mctmods.resourcedatapackloader.common.command.custom.PackCommands;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.neoforged.neoforge.client.ClientCommandHandler;

public final class ClientPackCommands {
    private static final Set<String> NAMES = new HashSet<>();

    private ClientPackCommands() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        NAMES.clear();
        PackCommands.registerClient(dispatcher, NAMES, ClientPackCommands::run);
    }

    @SuppressWarnings("UnstableApiUsage") public static void refresh() {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection == null) { return; }
        CommandDispatcher<SharedSuggestionProvider> kept = new CommandDispatcher<>();
        for (CommandNode<SharedSuggestionProvider> node : connection.getCommands().getRoot().getChildren()) {
            if (!NAMES.contains(node.getName())) { kept.getRoot().addChild(node); }
        }
        connection.commands = ClientCommandHandler.mergeServerCommands(kept, CommandBuildContext.simple(connection.registryAccess(), connection.enabledFeatures()));
    }

    private static void run(String name, @Nullable ScriptRef script, ClientCommandActions actions, Map<String, Object> bindings) {
        String verdict = ClientScripts.run(script, "client command /" + name, Minecraft.getInstance().player, bindings);
        if (!ScriptEngine.CANCEL.equals(verdict)) { ClientActions.run("Client command /" + name, actions.show(), actions.hide(), actions.sound(), actions.volume(), actions.pitch()); }
    }
}
