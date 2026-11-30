package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Map;
import net.minecraft.resources.Identifier;

public final class LastWins {
    private LastWins() {}

    public static void claim(Map<String, Identifier> owners, String kind, String name, Identifier source) {
        Identifier earlier = owners.put(kind + " " + name, source);
        if (earlier != null) { replaced(kind, name, earlier, source); }
    }

    public static void replaced(String kind, Object name, Object earlier, Object later) {
        ContentLog.LOGGER.warn("{} '{}' from {} replaces the one from {}, the last pack wins", kind, name, later, earlier);
    }
}
