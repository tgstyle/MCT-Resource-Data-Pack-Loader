package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;

public record ScriptSendMessage(String name, String json) {
    public static void write(ScriptSendMessage message, FriendlyByteBuf buf) {
        buf.writeUtf(message.name);
        buf.writeUtf(message.json);
    }

    public static ScriptSendMessage read(FriendlyByteBuf buf) { return new ScriptSendMessage(buf.readUtf(), buf.readUtf()); }
}
