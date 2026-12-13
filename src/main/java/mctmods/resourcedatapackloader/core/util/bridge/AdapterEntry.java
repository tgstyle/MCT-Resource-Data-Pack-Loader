package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.Arrays;

public final class AdapterEntry {
    public final Object key;
    public final Object[] values;

    public AdapterEntry(Object key, Object... values) {
        this.key = key;
        this.values = values;
    }

    @Override public boolean equals(Object other) {
        if (!(other instanceof AdapterEntry)) { return false; }
        AdapterEntry that = (AdapterEntry) other;
        return key.equals(that.key) && Arrays.equals(values, that.values);
    }

    @Override public int hashCode() { return key.hashCode() * 31 + Arrays.hashCode(values); }
}
