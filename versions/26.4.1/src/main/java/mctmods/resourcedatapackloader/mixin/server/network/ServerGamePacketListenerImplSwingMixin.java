package mctmods.resourcedatapackloader.mixin.server.network;

import mctmods.resourcedatapackloader.common.scripts.ScriptInputEvents;

import net.minecraft.network.protocol.game.ServerboundPunchPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class) public abstract class ServerGamePacketListenerImplSwingMixin {
    @Shadow public ServerPlayer player;

    @Inject(method = "handlePunch", at = @At("TAIL")) private void rdpl$punch(ServerboundPunchPacket packet, CallbackInfo ci) { ScriptInputEvents.swung(player, InteractionHand.MAIN_HAND); }
}
