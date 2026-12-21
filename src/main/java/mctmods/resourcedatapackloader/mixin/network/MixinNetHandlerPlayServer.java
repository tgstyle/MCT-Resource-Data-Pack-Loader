package mctmods.resourcedatapackloader.mixin.network;

import mctmods.resourcedatapackloader.common.scripts.ScriptInputEvents;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ChatType;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NetHandlerPlayServer.class) public class MixinNetHandlerPlayServer {
    @Shadow public EntityPlayerMP player;

    @Inject(method = "handleAnimation", at = @At("TAIL")) private void rdpl$swing(CPacketAnimation packetIn, CallbackInfo ci) { ScriptInputEvents.swung(player, packetIn.getHand()); }

    @ModifyConstant(method = "isMovePlayerPacketInvalid", slice = @Slice(from = @At(value = "INVOKE:LAST", target = "Lnet/minecraft/network/play/client/CPacketPlayer;getY(D)D"), to = @At(value = "INVOKE:LAST", target = "Lnet/minecraft/network/play/client/CPacketPlayer;getZ(D)D")), constant = @Constant(doubleValue = 3.0E7D), require = 0) private static double rdpl$getMaxY(double old) { return Integer.MAX_VALUE - 4096; }

    @Redirect(method = "processTryUseItemOnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/MinecraftServer;getBuildLimit()I")) private int rdpl$buildCeiling(MinecraftServer server) { return GenHeights.ceiling(player.world, server.getBuildLimit()); }

    @Inject(method = "processTryUseItemOnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/EntityPlayerMP;markPlayerActive()V", shift = At.Shift.AFTER), cancellable = true) private void rdpl$buildFloor(CPacketPlayerTryUseItemOnBlock packetIn, CallbackInfo ci) {
        World world = player.world;
        if (!GenHeights.rubic(world)) { return; }
        int floor = GenHeights.floor(world, 0);
        BlockPos at = packetIn.getPos();
        if (at.getY() > floor || (packetIn.getDirection() != EnumFacing.DOWN && at.getY() >= floor)) { return; }
        TextComponentTranslation said = new TextComponentTranslation("rdpl.build.toolow", floor);
        said.getStyle().setColor(TextFormatting.RED);
        player.connection.sendPacket(new SPacketChat(said, ChatType.GAME_INFO));
        player.connection.sendPacket(new SPacketBlockChange(world, at));
        player.connection.sendPacket(new SPacketBlockChange(world, at.offset(packetIn.getDirection())));
        ci.cancel();
    }
}
