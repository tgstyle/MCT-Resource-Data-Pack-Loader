package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ViewerHidesMessage(List<Identifier> recipes, List<Integer> displays) implements CustomPacketPayload {
    public static final Type<ViewerHidesMessage> TYPE = new Type<>(ResourceDataPackLoader.id("viewer_hides"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ViewerHidesMessage> CODEC = StreamCodec.composite(Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()), ViewerHidesMessage::recipes, ByteBufCodecs.VAR_INT.apply(ByteBufCodecs.list()), ViewerHidesMessage::displays, ViewerHidesMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
