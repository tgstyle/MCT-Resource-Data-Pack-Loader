package mctmods.resourcedatapackloader.core.integration.gamestages;

import mctmods.resourcedatapackloader.common.pack.definitions.PackRequirements;

import net.minecraftforge.common.MinecraftForge;

public final class ContentGameStages {
    private ContentGameStages() {}

    public static void install() { if (PackRequirements.modLoaded("gamestages")) { MinecraftForge.EVENT_BUS.register(GameStagesEvents.class); } }
}
