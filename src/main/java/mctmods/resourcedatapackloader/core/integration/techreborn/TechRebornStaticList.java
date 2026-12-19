package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;

import java.util.List;
import java.util.Objects;

abstract class TechRebornStaticList extends ListTarget {
    private final String holder;
    private final String field;

    TechRebornStaticList(String holder, String field) {
        this.holder = holder;
        this.field = field;
    }

    @Override protected final List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(holder), field))); }

    @Override public final int remove(Object entry) throws ReflectiveOperationException {
        int index = entries().indexOf(entry);
        return index >= 0 && TableLists.remove(live(), entry) >= 0 ? index : -1;
    }

    @Override public final void restore(Object entry, int index) throws ReflectiveOperationException { live().add(entry); }
}
