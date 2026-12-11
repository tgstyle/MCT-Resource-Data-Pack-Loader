package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;

import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public record KeyPressMessage(String id) implements CustomPacketPayload {
    private static final int MAX_ID = 128;
    public static final Type<KeyPressMessage> TYPE = new Type<>(ResourceDataPackLoader.id("keypress"));
    public static final StreamCodec<RegistryFriendlyByteBuf, KeyPressMessage> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, KeyPressMessage::id, KeyPressMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void receive(ServerPlayer player, String id) { if (id.length() <= MAX_ID) { Keybinds.press(player, id); } }
}
