package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

public record PickBlockMessage(BlockPos pos) {
    public static void write(PickBlockMessage message, FriendlyByteBuf buf) { buf.writeBlockPos(message.pos); }

    public static PickBlockMessage read(FriendlyByteBuf buf) { return new PickBlockMessage(buf.readBlockPos()); }

    public static void apply(ServerPlayer player, BlockPos pos) {
        if (!player.isCreative() || !player.level().isLoaded(pos) || Vec3.atCenterOf(pos).distanceToSqr(player.position()) >= Math.pow(player.getBlockReach() + 3.0D, 2)) { return; }
        ScriptPlayerEvents.picked(player, pos);
    }
}
