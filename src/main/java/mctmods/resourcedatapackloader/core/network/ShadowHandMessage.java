package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;

public record ShadowHandMessage(String texture, int ticks) {
    public static void write(ShadowHandMessage message, FriendlyByteBuf buf) {
        buf.writeUtf(message.texture);
        buf.writeInt(message.ticks);
    }

    public static ShadowHandMessage read(FriendlyByteBuf buf) { return new ShadowHandMessage(buf.readUtf(), buf.readInt()); }
}
