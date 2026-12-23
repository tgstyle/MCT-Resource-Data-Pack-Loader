package mctmods.resourcedatapackloader.mixin.client.multiplayer;

import mctmods.resourcedatapackloader.client.util.IServerCommandsKeeper;

import javax.annotation.Nullable;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonPacketListenerImpl.class) public abstract class ClientCommonPacketListenerImplMixin implements IServerCommandsKeeper {
    @Unique @Nullable private ClientboundCommandsPacket rdpl$sentCommands;

    @Inject(method = "handleCommands(Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket;)V", at = @At("TAIL")) private void rdpl$keepServerCommands(ClientboundCommandsPacket packet, CallbackInfo ci) { this.rdpl$sentCommands = packet; }

    @Override @Nullable public ClientboundCommandsPacket rdpl$serverCommands() { return this.rdpl$sentCommands; }
}
