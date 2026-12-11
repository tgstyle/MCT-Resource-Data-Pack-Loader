package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.keybinds.Keybinds;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public record KeyPressMessage(String id) {
    private static final int MAX_ID = 128;

    public static void write(KeyPressMessage message, FriendlyByteBuf buf) { buf.writeUtf(message.id); }

    public static KeyPressMessage read(FriendlyByteBuf buf) { return new KeyPressMessage(buf.readUtf()); }

    public static void receive(ServerPlayer player, String id) { if (id.length() <= MAX_ID) { Keybinds.press(player, id); } }
}
