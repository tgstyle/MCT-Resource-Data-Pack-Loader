package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.scripts.ClientMessages;
import mctmods.resourcedatapackloader.core.network.handler.AbstractServerMessageHandler;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class ScriptSendMessage implements IMessage {
    private String name = "";
    private String json = "";

    public ScriptSendMessage() {}

    public ScriptSendMessage(String name, String json) {
        this.name = name;
        this.json = json;
    }

    @Override public void fromBytes(ByteBuf buf) {
        name = ByteBufUtils.readUTF8String(buf);
        json = ByteBufUtils.readUTF8String(buf);
    }

    @Override public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, name);
        ByteBufUtils.writeUTF8String(buf, json);
    }

    public static class Handler extends AbstractServerMessageHandler<ScriptSendMessage> {
        @Override public void handleServerMessage(EntityPlayerMP player, ScriptSendMessage message, MessageContext ctx) { ClientMessages.receive(player, message.name, message.json); }
    }
}
