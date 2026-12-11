package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.core.network.handler.AbstractServerMessageHandler;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class KeyPressMessage implements IMessage {
    private static final int MAX_ID = 128;
    private String id = "";

    public KeyPressMessage() {}

    public KeyPressMessage(String id) { this.id = id; }

    @Override public void fromBytes(ByteBuf buf) { id = ByteBufUtils.readUTF8String(buf); }

    @Override public void toBytes(ByteBuf buf) { ByteBufUtils.writeUTF8String(buf, id); }

    public static void receive(EntityPlayerMP player, String id) { if (id.length() <= MAX_ID) { Keybinds.press(player, id); } }

    public static class Handler extends AbstractServerMessageHandler<KeyPressMessage> {
        @Override public void handleServerMessage(EntityPlayerMP player, KeyPressMessage message, MessageContext ctx) { receive(player, message.id); }
    }
}
