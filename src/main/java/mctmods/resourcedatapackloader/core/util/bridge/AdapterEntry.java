package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class AdapterEntry {
    public final Object key;
    public final Object[] values;

    public AdapterEntry(Object key, Object... values) {
        this.key = key;
        this.values = values;
    }

    public static List<Object> keyList(Object entry) { return Collections.singletonList(((AdapterEntry) entry).key); }

    public static List<Object> valueList(Object entry) { return Collections.singletonList(((AdapterEntry) entry).values[0]); }

    @Override public boolean equals(Object other) {
        if (!(other instanceof AdapterEntry)) { return false; }
        AdapterEntry that = (AdapterEntry) other;
        return key.equals(that.key) && Arrays.equals(values, that.values);
    }

    @Override public int hashCode() { return key.hashCode() * 31 + Arrays.hashCode(values); }
}
