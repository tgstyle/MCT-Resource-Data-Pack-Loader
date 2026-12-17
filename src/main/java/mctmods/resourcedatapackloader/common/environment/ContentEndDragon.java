package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentVoidWorld;

import net.minecraft.server.level.ServerLevel;

public final class ContentEndDragon {
    private ContentEndDragon() {}

    public static boolean unwanted(ServerLevel level) {
        boolean unasked = !ContentVoidWorld.voidApplies(level);
        return !ContentControl.flag(ContentControl.STRUCTURES, "dragonFight", unasked);
    }
}
