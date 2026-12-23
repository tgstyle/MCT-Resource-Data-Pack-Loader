package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record EatenMessage(List<String> eaten, int recent) implements CustomPacketPayload {
    public static final Type<EatenMessage> TYPE = new Type<>(ResourceDataPackLoader.id("eaten"));
    public static final StreamCodec<RegistryFriendlyByteBuf, EatenMessage> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list(StringListCodec.MOST)), EatenMessage::eaten, ByteBufCodecs.VAR_INT, EatenMessage::recent, EatenMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
