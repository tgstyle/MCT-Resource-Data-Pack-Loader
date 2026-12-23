package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;

import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket;
import net.minecraftforge.fml.ModList;

public final class ClientReload {
    private ClientReload() {}

    public static void run() {
        Path root = PackManager.get().getRoot();
        if (root != null) {
            PackManager.get().scan(root);
            Generators.rerun();
        }
        ClientPackCommands.refresh();
        BedrockModels.reload();
        restartViewer();
    }

    private static void restartViewer() {
        Minecraft minecraft = Minecraft.getInstance();
        ClientPacketListener connection = minecraft.getConnection();
        if (connection != null && minecraft.player != null && ModList.get().isLoaded("jei")) { connection.handleUpdateRecipes(new ClientboundUpdateRecipesPacket(connection.getRecipeManager().getRecipes())); }
    }
}
