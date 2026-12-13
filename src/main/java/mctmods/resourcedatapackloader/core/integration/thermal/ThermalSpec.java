package mctmods.resourcedatapackloader.core.integration.thermal;

import javax.annotation.Nullable;

final class ThermalSpec {
    final String manager;
    final ThermalKind kind;
    final String[] tables;
    final String[] members;
    final boolean fluidValue;
    final String add;
    @Nullable final String remove;

    ThermalSpec(String manager, ThermalKind kind, String[] tables, String[] members, boolean fluidValue, String add, @Nullable String remove) {
        this.manager = manager;
        this.kind = kind;
        this.tables = tables;
        this.members = members;
        this.fluidValue = fluidValue;
        this.add = add;
        this.remove = remove;
    }

    static ThermalSpec ints(String manager, ThermalKind kind, String[] tables, String[] members, String add, @Nullable String remove) {
        return new ThermalSpec(manager, kind, tables, members, false, add, remove);
    }

    static ThermalSpec tapper(ThermalKind kind, String table, String add) {
        return new ThermalSpec("device.TapperManager", kind, new String[] {table}, new String[] {"output"}, true, add, null);
    }
}
