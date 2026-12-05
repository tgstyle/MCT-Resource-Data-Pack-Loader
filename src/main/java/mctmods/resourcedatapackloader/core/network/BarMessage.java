package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;

public record BarMessage(String said) {
    public static void write(BarMessage message, FriendlyByteBuf buf) { buf.writeUtf(message.said); }

    public static BarMessage read(FriendlyByteBuf buf) { return new BarMessage(buf.readUtf()); }
}
