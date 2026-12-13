package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.ResourceLocation;

public final class ClassRequires {
    public static final String PREFIX = "class:";
    private static final Map<String, Boolean> PRESENT = new ConcurrentHashMap<>();

    private ClassRequires() {}

    public static boolean holds(String requirement, ResourceLocation key) {
        String name = requirement.substring(PREFIX.length()).trim();
        if (PRESENT.computeIfAbsent(name, ClassRequires::loads)) { return true; }
        ContentLog.LOGGER.debug("Skipping {}, it requires {}", key, requirement);
        return false;
    }

    private static boolean loads(String name) {
        try {
            Class.forName(name, false, ClassRequires.class.getClassLoader());
            return true;
        }
        catch (ClassNotFoundException | LinkageError ex) { return false; }
    }
}
