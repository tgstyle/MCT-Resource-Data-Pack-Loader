package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

abstract class TechRebornHandlerTarget implements AdapterTarget {
    private final String holder;
    private final String field;
    private final String listMethod;
    private final String removeMethod;

    TechRebornHandlerTarget(String holder, String field, String listMethod, String removeMethod) {
        this.holder = holder;
        this.field = field;
        this.listMethod = listMethod;
        this.removeMethod = removeMethod;
    }

    final Object handler() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(holder), field)); }

    private Collection<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(handler(), listMethod))); }

    @Override public final List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(live()); }

    @Override public final int remove(Object entry) throws ReflectiveOperationException {
        int index = entries().indexOf(entry);
        return index >= 0 && Boolean.TRUE.equals(AdapterReflect.call(handler(), removeMethod, entry)) ? index : -1;
    }

    @Override public final void restore(Object entry, int index) throws ReflectiveOperationException { live().add(entry); }

    final List<Object> sources(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object each : ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getInputIngredients")))) { found.add(TechRebornJson.unwrap(each)); }
        return found;
    }
}
