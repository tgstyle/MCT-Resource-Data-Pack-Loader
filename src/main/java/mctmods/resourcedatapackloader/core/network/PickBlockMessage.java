package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;
import mctmods.resourcedatapackloader.core.network.handler.AbstractServerMessageHandler;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PickBlockMessage implements IMessage {
    private BlockPos pos = BlockPos.ORIGIN;

    public PickBlockMessage() {}

    public PickBlockMessage(BlockPos pos) { this.pos = pos; }

    @Override public void fromBytes(ByteBuf buf) { pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt()); }

    @Override public void toBytes(ByteBuf buf) {
        buf.writeInt(pos.getX());
        buf.writeInt(pos.getY());
        buf.writeInt(pos.getZ());
    }

    public static class Handler extends AbstractServerMessageHandler<PickBlockMessage> {
        @Override public void handleServerMessage(EntityPlayerMP player, PickBlockMessage message, MessageContext ctx) {
            if (!player.isCreative() || !player.world.isBlockLoaded(message.pos)) { return; }
            double reach = player.getEntityAttribute(EntityPlayer.REACH_DISTANCE).getAttributeValue() + 3;
            if (player.getDistanceSq(message.pos.getX() + 0.5D, message.pos.getY() + 0.5D, message.pos.getZ() + 0.5D) >= reach * reach) { return; }
            ScriptPlayerEvents.picked(player, message.pos);
        }
    }
}
