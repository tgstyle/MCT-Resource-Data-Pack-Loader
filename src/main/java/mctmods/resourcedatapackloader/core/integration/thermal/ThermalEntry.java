package mctmods.resourcedatapackloader.core.integration.thermal;

import java.util.Arrays;

final class ThermalEntry {
    final Object key;
    final Object[] values;

    ThermalEntry(Object key, Object... values) {
        this.key = key;
        this.values = values;
    }

    @Override public boolean equals(Object other) {
        if (!(other instanceof ThermalEntry)) { return false; }
        ThermalEntry that = (ThermalEntry) other;
        return key.equals(that.key) && Arrays.equals(values, that.values);
    }

    @Override public int hashCode() { return key.hashCode() * 31 + Arrays.hashCode(values); }
}
