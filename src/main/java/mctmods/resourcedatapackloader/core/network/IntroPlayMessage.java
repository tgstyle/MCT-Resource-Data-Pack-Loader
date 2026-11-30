package mctmods.resourcedatapackloader.core.network;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class IntroPlayMessage implements IMessage {
    public boolean held;
    public List<ResourceLocation> keys = new ArrayList<>();

    public IntroPlayMessage() {}

    public IntroPlayMessage(boolean held, List<ResourceLocation> keys) {
        this.held = held;
        this.keys = keys;
    }

    @Override public void fromBytes(ByteBuf buf) {
        held = buf.readBoolean();
        if (!buf.isReadable()) { return; }
        int count = ByteBufUtils.readVarInt(buf, 5);
        for (int i = 0; i < count; i++) { keys.add(new ResourceLocation(ByteBufUtils.readUTF8String(buf))); }
    }

    @Override public void toBytes(ByteBuf buf) {
        buf.writeBoolean(held);
        ByteBufUtils.writeVarInt(buf, keys.size(), 5);
        for (ResourceLocation key : keys) { ByteBufUtils.writeUTF8String(buf, key.toString()); }
    }
}
