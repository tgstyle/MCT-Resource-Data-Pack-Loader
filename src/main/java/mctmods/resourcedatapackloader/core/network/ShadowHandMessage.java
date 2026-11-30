package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import javax.annotation.Nonnull;

public record ShadowHandMessage(String texture, int ticks) implements CustomPacketPayload {
    public static final Type<ShadowHandMessage> TYPE = new Type<>(ResourceDataPackLoader.id("shadowhand"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ShadowHandMessage> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, ShadowHandMessage::texture, ByteBufCodecs.INT, ShadowHandMessage::ticks, ShadowHandMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
