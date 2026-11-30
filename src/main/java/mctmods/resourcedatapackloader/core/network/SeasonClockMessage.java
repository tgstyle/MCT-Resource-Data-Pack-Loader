package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import java.util.LinkedHashMap;
import java.util.Map;

public record SeasonClockMessage(long ticks, long total, Map<ResourceLocation, Long> days) {
    public static void write(SeasonClockMessage message, FriendlyByteBuf buf) {
        buf.writeLong(message.ticks);
        buf.writeLong(message.total);
        buf.writeMap(message.days, FriendlyByteBuf::writeResourceLocation, FriendlyByteBuf::writeLong);
    }

    public static SeasonClockMessage read(FriendlyByteBuf buf) { return new SeasonClockMessage(buf.readLong(), buf.readLong(), buf.readMap(LinkedHashMap::new, FriendlyByteBuf::readResourceLocation, FriendlyByteBuf::readLong)); }
}
