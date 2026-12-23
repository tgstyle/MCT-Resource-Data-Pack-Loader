package mctmods.resourcedatapackloader.client.util;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.CommandBuildContext;
import net.neoforged.neoforge.client.ClientCommandHandler;

public final class LineClientCommands {
    private LineClientCommands() {}

    @SuppressWarnings("UnstableApiUsage") static void refresh(ClientPacketListener connection) {
        CommandDispatcher<ClientSuggestionProvider> kept = new CommandDispatcher<>();
        for (CommandNode<ClientSuggestionProvider> node : connection.getCommands().getRoot().getChildren()) {
            if (!ClientPackCommands.owns(node.getName())) { kept.getRoot().addChild(node); }
        }
        connection.commands = ClientCommandHandler.mergeServerCommands(kept, CommandBuildContext.simple(connection.registryAccess(), connection.enabledFeatures()));
    }
}
