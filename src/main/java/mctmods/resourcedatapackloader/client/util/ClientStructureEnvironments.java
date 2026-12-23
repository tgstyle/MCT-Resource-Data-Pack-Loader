package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.core.network.StructureHereMessage;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = ResourceDataPackLoader.MOD_ID) @SideOnly(Side.CLIENT) public final class ClientStructureEnvironments {
    private static Set<String> here = Collections.emptySet();

    private ClientStructureEnvironments() {}

    public static boolean holdsAny(Iterable<String> wanted) {
        for (String name : wanted) {
            if (here.contains(name)) { return true; }
        }
        return false;
    }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { ClientResets.onDisconnect(() -> here = Collections.emptySet()); }

    public static class Handler extends AbstractClientMessageHandler<StructureHereMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, StructureHereMessage message, MessageContext ctx) { here = new HashSet<>(message.names); }
    }
}
