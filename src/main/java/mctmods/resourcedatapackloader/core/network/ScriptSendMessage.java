package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ScriptSendMessage(String name, String json) implements CustomPacketPayload {
    public static final Type<ScriptSendMessage> TYPE = new Type<>(ResourceDataPackLoader.id("script_send"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ScriptSendMessage> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, ScriptSendMessage::name, ByteBufCodecs.STRING_UTF8, ScriptSendMessage::json, ScriptSendMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
