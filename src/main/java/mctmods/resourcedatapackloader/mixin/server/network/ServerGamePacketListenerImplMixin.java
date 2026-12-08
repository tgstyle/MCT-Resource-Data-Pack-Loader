package mctmods.resourcedatapackloader.mixin.server.network;

import mctmods.resourcedatapackloader.common.pack.loading.ContentServer;
import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;

import net.minecraft.network.protocol.game.ServerboundChatSessionUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundPickItemFromBlockPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class) public abstract class ServerGamePacketListenerImplMixin {
    @Shadow public ServerPlayer player;

    @Inject(method = "handleChatSessionUpdate", at = @At("HEAD"), cancellable = true) private void rdpl$keepNoSession(ServerboundChatSessionUpdatePacket packet, CallbackInfo ci) { if (ContentServer.chatUnsigned()) { ci.cancel(); } }

    @Inject(method = "handlePickItemFromBlock(Lnet/minecraft/network/protocol/game/ServerboundPickItemFromBlockPacket;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;")) private void rdpl$picked(ServerboundPickItemFromBlockPacket packet, CallbackInfo ci) { if (player.isCreative()) { ScriptPlayerEvents.picked(player, packet.pos()); } }
}
