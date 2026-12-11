package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class DerivedLog {
    private static final Set<String> BLOCKS = ConcurrentHashMap.newKeySet();

    private DerivedLog() {}

    static void block(Object owner) { BLOCKS.add(String.valueOf(owner)); }

    static void same(Object nested, Object owner) {
        if (BLOCKS.contains(String.valueOf(owner))) { block(nested); }
    }

    public static String kind(Object owner) { return BLOCKS.contains(String.valueOf(owner)) ? "block" : "item"; }

    static void skip(Object owner, String what, Object... args) {
        Object[] all = new Object[args.length + 2];
        all[0] = kind(owner);
        all[1] = owner;
        System.arraycopy(args, 0, all, 2, args.length);
        ContentLog.LOGGER.error("Derived {} {} " + what + ", leaving it out", all);
    }
}
