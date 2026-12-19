package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.HashMap;
import java.util.Map;

public final class InPlaceSnapshot {
    public interface Undo { void run() throws ReflectiveOperationException; }

    private static final class Held {
        private final Undo restore;
        private int users;

        private Held(Undo restore) { this.restore = restore; }
    }

    private final Map<String, Held> undo = new HashMap<>();

    public void keep(String key, Undo restore) { undo.computeIfAbsent(key, ignored -> new Held(restore)).users++; }

    public boolean holds(String key) { return undo.containsKey(key); }

    public void revert(Object[] keys) throws ReflectiveOperationException {
        for (Object key : keys) {
            Held held = undo.get(key.toString());
            if (held == null || --held.users > 0) { continue; }
            undo.remove(key.toString());
            held.restore.run();
        }
    }
}
