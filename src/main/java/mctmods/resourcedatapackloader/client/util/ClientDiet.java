package mctmods.resourcedatapackloader.client.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ClientDiet {
    private static volatile Set<String> eaten = Collections.emptySet();
    private static volatile boolean known;
    private static volatile int recent;

    private ClientDiet() {}

    public static void receive(List<String> kinds, int distinct) {
        eaten = new HashSet<>(kinds);
        recent = distinct;
        known = true;
    }

    public static int recent() { return known ? recent : -1; }

    public static boolean waiting() { return !known; }

    public static int kinds() { return known ? eaten.size() : -1; }

    public static boolean ate(String kind) { return eaten.contains(kind); }

    public static void clear() {
        known = false;
        recent = 0;
        eaten = Collections.emptySet();
    }
}
