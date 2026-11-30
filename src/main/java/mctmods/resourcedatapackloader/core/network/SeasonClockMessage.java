package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;

import io.netty.buffer.ByteBuf;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class SeasonClockMessage implements IMessage {
    private long ticks;
    private long total;
    private Map<Integer, Long> days;

    public SeasonClockMessage() {}

    public SeasonClockMessage(long ticks, long total, Map<Integer, Long> days) {
        this.ticks = ticks;
        this.total = total;
        this.days = days;
    }

    @Override public void fromBytes(ByteBuf buf) {
        ticks = buf.readLong();
        total = buf.readLong();
        int size = buf.readInt();
        days = new LinkedHashMap<>();
        for (int index = 0; index < size; index++) { days.put(buf.readInt(), buf.readLong()); }
    }

    @Override public void toBytes(ByteBuf buf) {
        buf.writeLong(ticks);
        buf.writeLong(total);
        buf.writeInt(days.size());
        for (Map.Entry<Integer, Long> entry : days.entrySet()) {
            buf.writeInt(entry.getKey());
            buf.writeLong(entry.getValue());
        }
    }

    public static class Handler extends AbstractClientMessageHandler<SeasonClockMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, SeasonClockMessage message, MessageContext ctx) { SeasonClock.received(message.ticks, message.total, message.days); }
    }
}
