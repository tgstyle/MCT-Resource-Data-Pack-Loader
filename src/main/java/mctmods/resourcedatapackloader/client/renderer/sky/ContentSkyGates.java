package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ContentSkyGates {
    private static Set<String> open = Set.of();
    private static final Set<String> MISSING = new HashSet<>();
    private static final Map<String, Boolean> MEMO = new HashMap<>();

    private ContentSkyGates() {}

    public static void receive(List<String> gates) {
        Set<String> next = Set.copyOf(gates);
        if (next.equals(open)) { return; }
        open(next);
    }

    public static void clear() { open(Set.of()); }

    private static void open(Set<String> gates) {
        open = gates;
        MEMO.clear();
        SkyOccluder.invalidate();
    }

    public static boolean hides(String gate) {
        if (gate.isEmpty()) { return false; }
        return MEMO.computeIfAbsent(gate, ContentSkyGates::decide);
    }

    private static boolean decide(String gate) {
        GateDef def = ContentGates.find(gate);
        if (def == null) {
            if (MISSING.add(gate)) { ContentLog.LOGGER.error("A sky element names the gate {}, which no gate defines, so it shows", gate); }
            return false;
        }
        return !open.contains(def.id());
    }
}
