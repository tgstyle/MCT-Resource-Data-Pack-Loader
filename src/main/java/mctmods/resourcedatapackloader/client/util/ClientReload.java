package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.integration.jei.JeiRestart;

import java.nio.file.Path;
import net.neoforged.fml.ModList;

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
        if (ModList.get().isLoaded("jei")) { JeiRestart.restart(); }
    }
}
