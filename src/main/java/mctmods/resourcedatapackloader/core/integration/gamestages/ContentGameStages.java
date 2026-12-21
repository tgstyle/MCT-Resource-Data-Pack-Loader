package mctmods.resourcedatapackloader.core.integration.gamestages;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;

public final class ContentGameStages {
    private ContentGameStages() {}

    public static void install() { if (Loader.isModLoaded("gamestages")) { MinecraftForge.EVENT_BUS.register(GameStagesEvents.class); } }
}
