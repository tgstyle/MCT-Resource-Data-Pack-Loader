package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.core.config.Config;

import java.util.ArrayList;
import java.util.List;

public final class VanillaClients {
    private static final List<Runnable> EARLY = new ArrayList<>();
    private static boolean configRead;

    private VanillaClients() {}

    public static void clientDrawn(Object owner, String key) {
        if (!configRead) {
            String named = String.valueOf(owner);
            EARLY.add(() -> clientDrawn(named, key));
            return;
        }
        if (Config.content.vanillaClients) { ContentLog.LOGGER.warn("{} sets {}, which only clients with the mod draw; vanilla clients get the rest", owner, key); }
    }

    public static void configRead() {
        configRead = true;
        EARLY.forEach(Runnable::run);
        EARLY.clear();
    }
}
