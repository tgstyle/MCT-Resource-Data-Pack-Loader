package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

abstract class TComplementList implements AdapterTarget {
    private final String field;

    TComplementList(String field) { this.field = field; }

    final List<Object> store() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(TComplementValues.REGISTRY), field))); }

    @Override public final List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(store()); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> store = store();
        for (int i = 0; i < store.size(); i++) {
            if (store.get(i) != entry) { continue; }
            store.remove(i);
            return i;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> store = store();
        store.add(Math.min(index, store.size()), entry);
    }
}
