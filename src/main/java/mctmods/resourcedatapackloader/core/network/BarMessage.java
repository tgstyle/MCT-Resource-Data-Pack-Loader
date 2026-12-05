package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import javax.annotation.Nonnull;

public record BarMessage(String said) implements CustomPacketPayload {
    public static final Type<BarMessage> TYPE = new Type<>(ResourceDataPackLoader.id("bar"));
    public static final StreamCodec<RegistryFriendlyByteBuf, BarMessage> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, BarMessage::said, BarMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
