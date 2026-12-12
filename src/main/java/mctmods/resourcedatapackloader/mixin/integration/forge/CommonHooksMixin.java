package mctmods.resourcedatapackloader.mixin.integration.forge;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.neoforged.neoforge.common.CommonHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = CommonHooks.class, remap = false) public abstract class CommonHooksMixin {
    @WrapOperation(method = {"fireBlockBreak", "onPlaceItemIntoWorld"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;send(Lnet/minecraft/network/protocol/Packet;)V")) private static void rdpl$skipDetachedResync(ServerGamePacketListenerImpl connection, Packet<?> packet, Operation<Void> original) {
        if (connection != null) { original.call(connection, packet); }
    }
}
