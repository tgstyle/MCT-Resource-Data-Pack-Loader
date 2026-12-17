package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

final class AstralPerkLevels implements AstralPerkOp {
    private static final String MANAGER = "hellfirepvp.astralsorcery.common.constellation.perk.PerkLevelManager";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("op", "cap", "xp"));
    private final int cap;
    private final long[] steps;
    private int oldCap;
    @Nullable private Object oldTable;

    private AstralPerkLevels(int cap, long[] steps) {
        this.cap = cap;
        this.steps = steps;
    }

    @Nullable static AstralPerkOp read(JsonObject entry, String where) {
        Json.unknownKeys(entry, where, KEYS);
        JsonElement xp = entry.get("xp");
        long[] steps = new long[0];
        if (xp != null) {
            if (!xp.isJsonArray() || xp.getAsJsonArray().size() == 0 || xp.getAsJsonArray().size() > 100) { return AdapterJson.fail(where, "xp must be a list of 1 to 100 whole numbers, one per level"); }
            steps = new long[xp.getAsJsonArray().size()];
            for (int i = 0; i < steps.length; i++) {
                Integer step = Json.whole(xp.getAsJsonArray().get(i), 1, Integer.MAX_VALUE);
                if (step == null) { return AdapterJson.fail(where, "xp entry " + (i + 1) + " must be a whole number of 1 or more"); }
                steps[i] = step;
            }
        }
        if (steps.length == 0 && !entry.has("cap")) { return AdapterJson.fail(where, "levels needs a cap or an xp list"); }
        Integer cap = AdapterJson.wholeOr(entry, "cap", where, 1, 100, steps.length);
        if (cap == null) { return null; }
        if (steps.length != 0 && steps.length != cap) { return AdapterJson.fail(where, "xp has " + steps.length + " entries but cap is " + cap + ", they must match"); }
        return new AstralPerkLevels(cap, steps);
    }

    @Override public void apply() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(MANAGER);
        Object manager = Objects.requireNonNull(AdapterReflect.field(type, "INSTANCE"));
        Field limit = AdapterReflect.access(type, "LEVEL_CAP");
        Field levels = AdapterReflect.access(type, "totalExpLevelRequired");
        oldCap = limit.getInt(null);
        oldTable = levels.get(manager);
        levels.set(manager, table(Math.max(cap, oldCap)));
        limit.setInt(null, cap);
    }

    @Override public void revert() throws ReflectiveOperationException {
        if (oldTable == null) { return; }
        Class<?> type = AdapterReflect.type(MANAGER);
        Object manager = Objects.requireNonNull(AdapterReflect.field(type, "INSTANCE"));
        AdapterReflect.access(type, "LEVEL_CAP").setInt(null, oldCap);
        AdapterReflect.access(type, "totalExpLevelRequired").set(manager, oldTable);
    }

    private Map<Integer, Long> table(int top) {
        Map<Integer, Long> next = new HashMap<>();
        long total = 0L;
        for (int level = 1; level <= top; level++) {
            total += level <= steps.length ? steps[level - 1] : 150L + (1L << (level / 2 + 3));
            next.put(level, total);
        }
        return next;
    }
}
