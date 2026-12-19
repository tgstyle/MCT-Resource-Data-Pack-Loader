package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record SaltMessage(long salt) implements CustomPacketPayload {
    public static final Type<SaltMessage> TYPE = new Type<>(ResourceDataPackLoader.id("hardness_salt"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SaltMessage> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_LONG, SaltMessage::salt, SaltMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
