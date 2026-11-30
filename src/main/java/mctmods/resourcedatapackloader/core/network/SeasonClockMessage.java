package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;

public record SeasonClockMessage(long ticks, long total, Map<ResourceLocation, Long> days) implements CustomPacketPayload {
    private static final StreamCodec<ByteBuf, Map<ResourceLocation, Long>> DAYS = ByteBufCodecs.map(LinkedHashMap::new, ResourceLocation.STREAM_CODEC, ByteBufCodecs.VAR_LONG);
    public static final Type<SeasonClockMessage> TYPE = new Type<>(ResourceDataPackLoader.id("seasonclock"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SeasonClockMessage> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_LONG, SeasonClockMessage::ticks, ByteBufCodecs.VAR_LONG, SeasonClockMessage::total, DAYS, SeasonClockMessage::days, SeasonClockMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
