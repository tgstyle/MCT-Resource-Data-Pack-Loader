package mctmods.resourcedatapackloader.common.util.messages;

import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
public final class Toasts {
    public static final int ADVANCEMENTS = 1;
    public static final int RECIPES = 2;
    public static final int TUTORIAL = 4;
    public static final int SYSTEM = 8;
    public static final int OTHER = 16;
    private static final int ALL = ADVANCEMENTS | RECIPES | TUTORIAL | SYSTEM | OTHER;
    private static final String KEY = "toasts";
    private static volatile int shown;

    private Toasts() {}

    public static boolean hides(int kind) { return (shown & kind) == 0; }

    public static void show(int kinds) { shown = kinds; }

    public static void leave() { shown = 0; }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) { if (event.player instanceof EntityPlayerMP) { RDPLNetwork.sendToasts((EntityPlayerMP) event.player, allowed()); } }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { leave(); }

    private static int allowed() {
        if (ContentControl.notArray(ContentControl.CHUNKS, KEY)) { return ContentControl.flag(ContentControl.CHUNKS, KEY, false) ? ALL : 0; }
        int kinds = 0;
        for (String name : ContentControl.list(ContentControl.CHUNKS, KEY, new String[0])) {
            int kind = kind(name);
            if (kind == 0) { ContentLog.LOGGER.error("The active world template lists '{}' under toasts, which is not advancements, recipes, tutorial, system or other, so it is skipped", name); }
            kinds |= kind;
        }
        return kinds;
    }

    private static int kind(String name) {
        switch (Settings.lower(name)) {
            case "advancements": return ADVANCEMENTS;
            case "recipes": return RECIPES;
            case "tutorial": return TUTORIAL;
            case "system": return SYSTEM;
            case "other": return OTHER;
            default: return 0;
        }
    }
}
