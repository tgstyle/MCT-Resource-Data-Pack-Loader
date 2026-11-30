package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import java.util.List;
import javax.annotation.Nonnull;

public record IntroPlayMessage(boolean landBeingMade, List<ResourceLocation> keys) implements CustomPacketPayload {
    public static final Type<IntroPlayMessage> TYPE = new Type<>(ResourceDataPackLoader.id("introplay"));
    public static final StreamCodec<RegistryFriendlyByteBuf, IntroPlayMessage> CODEC = StreamCodec.composite(ByteBufCodecs.BOOL, IntroPlayMessage::landBeingMade, ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs.list()), IntroPlayMessage::keys, IntroPlayMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
