package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.ClientProxy;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridges;
import mctmods.resourcedatapackloader.core.network.ReloadMessage;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;

import java.nio.file.Path;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientReload {
    private ClientReload() {}

    public static void run() {
        Path root = PackManager.get().getRoot();
        if (root != null) {
            PackManager.get().scan(root);
            Generators.rerun();
        }
        ClientPackCommands.refresh();
        ClientProxy.reload();
        RecipeBridges.reload();
        ClientProxy.restartViewer();
    }

    public static class Handler extends AbstractClientMessageHandler<ReloadMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, ReloadMessage message, MessageContext ctx) { run(); }
    }
}
