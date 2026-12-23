package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.PackMarks;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class LastWins {
    private static final Map<String, String> OWNERS = new HashMap<>();
    private LastWins() {}

    public static void claim(Map<String, ResourceLocation> owners, String kind, String name, ResourceLocation source) {
        ResourceLocation earlier = owners.put(kind + " " + name, source);
        if (earlier != null) { replaced(kind, name, earlier, source); }
    }

    public static <K, V> void put(Map<K, V> map, String kind, K key, V value) {
        String pack = PackMarks.current();
        String slot = kind + " " + key;
        V earlier = map.put(key, value);
        String earlierPack = pack == null ? OWNERS.remove(slot) : OWNERS.put(slot, pack);
        if (earlier != null && earlierPack != null && !earlierPack.equals(pack)) { replaced(kind, key, earlierPack, pack); }
    }

    public static void replaced(String kind, Object name, Object earlier, Object later) {
        ContentLog.LOGGER.warn("{} '{}' from {} replaces the one from {}, the last pack wins", kind, name, later, earlier);
    }
}
