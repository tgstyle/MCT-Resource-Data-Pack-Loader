package mctmods.resourcedatapackloader.core.network;

import io.netty.buffer.ByteBuf;
import java.util.Collection;
import java.util.List;

public class EatenMessage extends AbstractStringListMessage {
    public final List<String> eaten = values;
    public int recent;

    public EatenMessage() {}

    public EatenMessage(Collection<String> eaten, int recent) {
        super(eaten);
        this.recent = recent;
    }

    @Override public void fromBytes(ByteBuf buf) {
        super.fromBytes(buf);
        recent = buf.readInt();
    }

    @Override public void toBytes(ByteBuf buf) {
        super.toBytes(buf);
        buf.writeInt(recent);
    }
}
