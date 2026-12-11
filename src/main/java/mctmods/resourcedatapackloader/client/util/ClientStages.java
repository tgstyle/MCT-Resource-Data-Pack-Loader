package mctmods.resourcedatapackloader.client.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ClientStages {
    private static Set<String> held = Set.of();

    private ClientStages() {}

    public static boolean has(String tag) { return held.contains(tag); }

    public static void receive(List<String> tags) { held = new HashSet<>(tags); }

    public static void clear() { held = Set.of(); }
}
