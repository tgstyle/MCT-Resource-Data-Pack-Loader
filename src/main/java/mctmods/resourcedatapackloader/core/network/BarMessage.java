package mctmods.resourcedatapackloader.core.network;

import com.google.common.base.Strings;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class BarMessage implements IMessage {
    public String said = "";

    public BarMessage() {}

    public BarMessage(String said) { this.said = Strings.nullToEmpty(said); }

    @Override public void fromBytes(ByteBuf buf) { said = ByteBufUtils.readUTF8String(buf); }

    @Override public void toBytes(ByteBuf buf) { ByteBufUtils.writeUTF8String(buf, said); }
}
