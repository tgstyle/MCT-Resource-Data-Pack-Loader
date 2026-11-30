package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.core.network.RecipeLocksMessage;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = ResourceDataPackLoader.MOD_ID) @SideOnly(Side.CLIENT) public final class ClientRecipeLocks {
    private static Set<String> barred = Collections.emptySet();
    @Nullable private static Runnable listing;

    private ClientRecipeLocks() {}

    public static void receive(List<String> ids) {
        barred = new HashSet<>(ids);
        refresh();
    }

    public static boolean hides(ResourceLocation id) { return barred.contains(id.toString()); }

    public static void listing(Runnable apply) { listing = apply; }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { ClientResets.onDisconnect(ClientRecipeLocks::reset); }

    private static void reset() {
        if (barred.isEmpty()) { return; }
        barred = Collections.emptySet();
        refresh();
    }

    private static void refresh() {
        if (listing != null) { listing.run(); }
    }

    public static class Handler extends AbstractClientMessageHandler<RecipeLocksMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, RecipeLocksMessage message, MessageContext ctx) { receive(message.barred); }
    }
}
