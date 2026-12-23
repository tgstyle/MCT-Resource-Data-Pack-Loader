package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import javax.annotation.Nonnull;

public record ReloadMessage() implements CustomPacketPayload {
    public static final Type<ReloadMessage> TYPE = new Type<>(ResourceDataPackLoader.id("reload"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ReloadMessage> CODEC = StreamCodec.unit(new ReloadMessage());

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
