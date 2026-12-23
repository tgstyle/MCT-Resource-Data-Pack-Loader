package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.core.util.PacketUtils;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class AbstractStringListMessage implements IMessage {
    public static final int MOST = 4096;
    protected final List<String> values = new ArrayList<>();

    public boolean more;

    protected AbstractStringListMessage() {}

    protected AbstractStringListMessage(Collection<String> values) { this.values.addAll(values); }

    protected AbstractStringListMessage(Collection<String> values, boolean more) {
        this.values.addAll(values);
        this.more = more;
    }

    public static List<List<String>> chunks(Collection<String> all) {
        List<String> list = new ArrayList<>(all);
        List<List<String>> out = new ArrayList<>();
        for (int from = 0; from < list.size(); from += MOST) { out.add(list.subList(from, Math.min(list.size(), from + MOST))); }
        if (out.isEmpty()) { out.add(list); }
        return out;
    }

    @Override public void fromBytes(ByteBuf buf) {
        int count = Math.min(buf.readShort(), MOST);
        values.clear();
        values.addAll(PacketUtils.readStrings(buf, count));
        more = buf.readBoolean();
    }

    @Override public void toBytes(ByteBuf buf) {
        int count = Math.min(values.size(), MOST);
        buf.writeShort(count);
        PacketUtils.writeStrings(buf, values, count);
        buf.writeBoolean(more);
    }
}
