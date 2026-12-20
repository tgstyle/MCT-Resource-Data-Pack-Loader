package mctmods.resourcedatapackloader.core.integration.draconic;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

public final class EnergyCoreEdits {
    public static final String INNER = "inner";
    public static final String OUTER = "outer";
    private static final String STRUCTURE = "com.brandon3055.draconicevolution.world.EnergyCoreStructure";
    private static final String STORAGE = "com.brandon3055.brandonscore.lib.MultiBlockStorage";
    private static final String DRACONIUM = "draconicevolution:draconium_block";
    private static final String DRACONIC = "draconicevolution:draconic_block";
    private static final String REDSTONE = "minecraft:redstone_block";
    private static final int LAST_TIER = 8;
    private static final Map<String, String> EDITS = new TreeMap<>();
    private static final Map<Object, String[][][][]> TRACKED = new WeakHashMap<>();

    private EnergyCoreEdits() {}

    public static boolean has(int tier, String role) { return INNER.equals(role) ? tier >= 4 : tier >= 2; }

    public static String slot(int tier, String role) { return tier + ":" + role; }

    public static synchronized List<Map.Entry<String, String>> snapshot() { return new ArrayList<>(EDITS.entrySet()); }

    public static synchronized void track(Object structure) {
        try {
            String[][][][] pristine = copy(grids(structure));
            TRACKED.put(structure, pristine);
            apply(structure, pristine);
        }
        catch (ReflectiveOperationException | RuntimeException ex) { ContentLog.LOGGER.error("Draconic Evolution energy core edit: could not read the structure: {}", ex.toString()); }
    }

    public static synchronized void set(int tier, String role, @Nullable String name) throws ReflectiveOperationException {
        if (name == null) { EDITS.remove(slot(tier, role)); }
        else { EDITS.put(slot(tier, role), name); }
        for (Map.Entry<Object, String[][][][]> held : new ArrayList<>(TRACKED.entrySet())) { apply(held.getKey(), held.getValue()); }
    }

    private static String[][][][] grids(Object structure) throws ReflectiveOperationException {
        Object[] storages = (Object[]) AdapterReflect.access(AdapterReflect.type(STRUCTURE), "structureTiers").get(structure);
        String[][][][] found = new String[storages.length][][][];
        for (int tier = 0; tier < storages.length; tier++) { found[tier] = (String[][][]) AdapterReflect.access(AdapterReflect.type(STORAGE), "blockStorage").get(storages[tier]); }
        return found;
    }

    private static String[][][][] copy(String[][][][] source) {
        String[][][][] copied = new String[source.length][][][];
        for (int tier = 0; tier < source.length; tier++) {
            copied[tier] = new String[source[tier].length][][];
            for (int x = 0; x < source[tier].length; x++) {
                copied[tier][x] = new String[source[tier][x].length][];
                for (int y = 0; y < source[tier][x].length; y++) { copied[tier][x][y] = source[tier][x][y].clone(); }
            }
        }
        return copied;
    }

    private static void apply(Object structure, String[][][][] pristine) throws ReflectiveOperationException {
        String[][][][] live = grids(structure);
        for (int tier = 0; tier < live.length; tier++) {
            for (int x = 0; x < live[tier].length; x++) {
                for (int y = 0; y < live[tier][x].length; y++) {
                    for (int z = 0; z < live[tier][x][y].length; z++) { live[tier][x][y][z] = replaced(tier + 1, pristine[tier][x][y][z]); }
                }
            }
        }
    }

    @Nullable private static String roleOf(int tier, String name) {
        if (DRACONIUM.equals(name)) { return tier == LAST_TIER ? INNER : OUTER; }
        if (DRACONIC.equals(name) && tier == LAST_TIER) { return OUTER; }
        return REDSTONE.equals(name) && tier < LAST_TIER ? INNER : null;
    }

    private static String replaced(int tier, String name) {
        String role = name == null ? null : roleOf(tier, name);
        String edit = role == null ? null : EDITS.get(slot(tier, role));
        return edit == null ? name : edit;
    }
}
