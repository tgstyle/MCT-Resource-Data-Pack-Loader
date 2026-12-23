package mctmods.resourcedatapackloader.core.util;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public final class PackMarks {
    private static final ThreadLocal<String> CURRENT = new ThreadLocal<>();
    private static final Set<String> MARKED = new LinkedHashSet<>();
    private static final Set<String> WARNED = new LinkedHashSet<>();

    private static int generation;

    private PackMarks() {}

    public static synchronized void markWarned(String pack) { WARNED.add(pack); }

    public static synchronized List<String> warned() { return new ArrayList<>(WARNED); }

    public static synchronized void reset() {
        MARKED.clear();
        WARNED.clear();
        generation++;
    }

    public static synchronized int generation() { return generation; }

    public static synchronized void mark(String pack) { MARKED.add(pack); }

    public static synchronized List<String> marked() { return new ArrayList<>(MARKED); }

    @Nullable public static String current() { return CURRENT.get(); }

    public static void during(@Nullable String pack, Runnable work) {
        during(pack, () -> {
            work.run();
            return null;
        });
    }

    @Nullable public static <T> T during(@Nullable String pack, Supplier<T> work) {
        if (pack == null) { return work.get(); }
        String outer = CURRENT.get();
        CURRENT.set(pack);
        try { return work.get(); }
        finally {
            if (outer == null) { CURRENT.remove(); }
            else { CURRENT.set(outer); }
        }
    }
}
