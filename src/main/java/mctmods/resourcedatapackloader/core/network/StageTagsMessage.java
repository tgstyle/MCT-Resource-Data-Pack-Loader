package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record StageTagsMessage(List<String> tags) implements CustomPacketPayload {
    public static final Type<StageTagsMessage> TYPE = new Type<>(ResourceDataPackLoader.id("stage_tags"));
    public static final StreamCodec<RegistryFriendlyByteBuf, StageTagsMessage> CODEC = StringListCodec.of(StageTagsMessage::tags, StageTagsMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
