package mctmods.resourcedatapackloader.client.util;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class ClientStructureEnvironments {
    private static volatile Set<String> here = Collections.emptySet();

    private ClientStructureEnvironments() {}

    public static void receive(List<String> names) { here = Set.copyOf(names); }

    public static boolean holdsAny(Iterable<String> wanted) {
        Set<String> held = here;
        for (String name : wanted) {
            if (held.contains(name)) { return true; }
        }
        return false;
    }

    public static void clear() { here = Collections.emptySet(); }
}
