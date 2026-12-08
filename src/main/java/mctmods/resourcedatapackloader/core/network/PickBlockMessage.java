package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;

import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

public record PickBlockMessage(BlockPos pos) implements CustomPacketPayload {
    public static final Type<PickBlockMessage> TYPE = new Type<>(ResourceDataPackLoader.id("pickblock"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PickBlockMessage> CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, PickBlockMessage::pos, PickBlockMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void apply(ServerPlayer player, BlockPos pos) {
        if (!player.isCreative() || !player.level().isLoaded(pos)) { return; }
        double reach = player.blockInteractionRange() + 3;
        if (player.distanceToSqr(Vec3.atCenterOf(pos)) >= reach * reach) { return; }
        ScriptPlayerEvents.picked(player, pos);
    }
}
