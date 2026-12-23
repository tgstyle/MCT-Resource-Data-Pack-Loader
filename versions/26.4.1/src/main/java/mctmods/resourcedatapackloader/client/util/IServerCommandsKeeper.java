package mctmods.resourcedatapackloader.client.util;

import javax.annotation.Nullable;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;

public interface IServerCommandsKeeper {
    @Nullable ClientboundCommandsPacket rdpl$serverCommands();
}
