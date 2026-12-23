package mctmods.resourcedatapackloader.client.util;

import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import javax.annotation.Nonnull;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import net.neoforged.neoforge.client.ClientCommandHandler;

public final class LineClientCommands {
    private LineClientCommands() {}

    @SuppressWarnings("UnstableApiUsage") static void refresh(ClientPacketListener connection) {
        ClientboundCommandsPacket sent = ((IServerCommandsKeeper) connection).rdpl$serverCommands();
        connection.commandSuggestions = ClientCommandHandler.mergeServerCommands(connection, sent == null ? nothingSent() : sent);
    }

    private static ClientboundCommandsPacket nothingSent() {
        return new ClientboundCommandsPacket(new RootCommandNode<>(), new ClientboundCommandsPacket.NodeInspector<>() {
            @Override public boolean isExecutable(@Nonnull CommandNode<?> node) { return false; }

            @Override public boolean isRestricted(@Nonnull CommandNode<?> node) { return false; }
        });
    }
}
