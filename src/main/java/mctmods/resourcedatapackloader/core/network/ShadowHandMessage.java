package mctmods.resourcedatapackloader.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class ShadowHandMessage implements IMessage {
    public String texture = "";
    public int ticks;

    public ShadowHandMessage() {}

    public ShadowHandMessage(String texture, int ticks) {
        this.texture = texture;
        this.ticks = ticks;
    }

    @Override public void fromBytes(ByteBuf buf) {
        texture = ByteBufUtils.readUTF8String(buf);
        ticks = buf.readInt();
    }

    @Override public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, texture);
        buf.writeInt(ticks);
    }
}
