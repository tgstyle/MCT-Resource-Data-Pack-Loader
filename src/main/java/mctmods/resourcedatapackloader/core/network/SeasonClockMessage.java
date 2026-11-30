package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import io.netty.buffer.ByteBuf;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SeasonClockMessage(long ticks, long total, Map<Identifier, Long> days) implements CustomPacketPayload {
    private static final StreamCodec<ByteBuf, Map<Identifier, Long>> DAYS = ByteBufCodecs.map(LinkedHashMap::new, Identifier.STREAM_CODEC, ByteBufCodecs.VAR_LONG);
    public static final Type<SeasonClockMessage> TYPE = new Type<>(ResourceDataPackLoader.id("season_clock"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SeasonClockMessage> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_LONG, SeasonClockMessage::ticks, ByteBufCodecs.VAR_LONG, SeasonClockMessage::total, DAYS, SeasonClockMessage::days, SeasonClockMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
