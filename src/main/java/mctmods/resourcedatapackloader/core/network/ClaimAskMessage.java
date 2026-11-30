package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.core.integration.ClaimProbe;
import mctmods.resourcedatapackloader.core.network.handler.AbstractServerMessageHandler;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class ClaimAskMessage implements IMessage {
    private static final double REACH_SQ = 4096.0D;
    private BlockPos pos = BlockPos.ORIGIN;

    public ClaimAskMessage() {}

    public ClaimAskMessage(BlockPos pos) { this.pos = pos; }

    @Override public void fromBytes(ByteBuf buf) { pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt()); }

    @Override public void toBytes(ByteBuf buf) {
        buf.writeInt(pos.getX());
        buf.writeInt(pos.getY());
        buf.writeInt(pos.getZ());
    }

    public static class Handler extends AbstractServerMessageHandler<ClaimAskMessage> {
        @Override public void handleServerMessage(EntityPlayerMP player, ClaimAskMessage message, MessageContext ctx) {
            if (!ClaimProbe.claimsActive() || player.getDistanceSqToCenter(message.pos) > REACH_SQ || !player.world.isBlockLoaded(message.pos)) { return; }
            RDPLNetwork.sendClaim(player, message.pos, ClaimProbe.ownerLabel(player.world, message.pos));
        }
    }
}
