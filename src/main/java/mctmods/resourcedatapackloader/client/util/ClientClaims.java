package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.core.network.ClaimMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = ResourceDataPackLoader.MOD_ID) @SideOnly(Side.CLIENT) public final class ClientClaims {
    private static final long ASK_EVERY = 500L;
    @Nullable private static BlockPos asked;
    @Nullable private static String owner;
    private static long askedAt;
    private static int dimension;

    private ClientClaims() {}

    @Nullable public static String ownerAt(World world, BlockPos pos) {
        long now = System.currentTimeMillis();
        boolean moved = !pos.equals(asked) || world.provider.getDimension() != dimension;
        if (moved) {
            asked = pos.toImmutable();
            dimension = world.provider.getDimension();
            owner = null;
        }
        if (moved || now - askedAt >= ASK_EVERY) {
            askedAt = now;
            RDPLNetwork.askClaim(asked);
        }
        return owner;
    }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { ClientResets.onDisconnect(ClientClaims::reset); }

    private static void reset() {
        asked = null;
        owner = null;
    }

    public static class Handler extends AbstractClientMessageHandler<ClaimMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, ClaimMessage message, MessageContext ctx) {
            if (message.pos.equals(asked)) { owner = message.owner; }
        }
    }
}
