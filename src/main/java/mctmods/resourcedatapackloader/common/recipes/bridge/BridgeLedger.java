package mctmods.resourcedatapackloader.common.recipes.bridge;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class BridgeLedger {
    private final List<Record> entries = new ArrayList<>();

    public void record(Record record) { entries.add(record); }

    public List<Record> journal() { return Collections.unmodifiableList(entries); }

    public void clear() { entries.clear(); }

    public interface Record {}

    public static final class Removed implements Record {
        private final Object entry;
        @Nullable private final Object key;
        private final int index;

        public Removed(Object entry, @Nullable Object key, int index) {
            this.entry = entry;
            this.key = key;
            this.index = index;
        }

        public Object entry() { return entry; }

        @Nullable public Object key() { return key; }

        public int index() { return index; }
    }

    public static final class Swapped implements Record {
        private final BridgePath.Slot slot;
        @Nullable private final Object before;
        @Nullable private final Object entry;
        @Nullable private final Object oldKey;
        @Nullable private final Object newKey;

        public Swapped(BridgePath.Slot slot, @Nullable Object before, @Nullable Object entry, @Nullable Object oldKey, @Nullable Object newKey) {
            this.slot = slot;
            this.before = before;
            this.entry = entry;
            this.oldKey = oldKey;
            this.newKey = newKey;
        }

        public BridgePath.Slot slot() { return slot; }

        @Nullable public Object before() { return before; }

        @Nullable public Object entry() { return entry; }

        @Nullable public Object oldKey() { return oldKey; }

        @Nullable public Object newKey() { return newKey; }
    }

    public static final class Added implements Record {
        private final Object entry;
        @Nullable private final Object key;
        private final int index;

        public Added(Object entry, @Nullable Object key, int index) {
            this.entry = entry;
            this.key = key;
            this.index = index;
        }

        public Object entry() { return entry; }

        @Nullable public Object key() { return key; }

        public int index() { return index; }
    }
}
