package mctmods.resourcedatapackloader.core.integration.extrautils2;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Exu2BasePower {
    private static final String PREFIX = "generators:";
    private static final Map<String, Float> SCALES = new ConcurrentHashMap<>();

    private Exu2BasePower() {}

    public static float scale(Collection<?> types) {
        if (SCALES.isEmpty()) { return 1.0F; }
        for (Object type : types) {
            Float scale = SCALES.get(String.valueOf(type));
            if (scale != null) { return scale; }
        }
        return 1.0F;
    }

    static void set(String generator, float scale) {
        String key = PREFIX + generator;
        if (scale == 1.0F) { SCALES.remove(key); } else { SCALES.put(key, scale); }
    }
}
