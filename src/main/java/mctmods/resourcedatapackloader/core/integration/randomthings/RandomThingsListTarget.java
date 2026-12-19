package mctmods.resourcedatapackloader.core.integration.randomthings;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;

import java.util.List;
import java.util.Objects;

abstract class RandomThingsListTarget extends ListTarget {
    private final String handler;
    private final String field;

    RandomThingsListTarget(String handler, String field) {
        this.handler = handler;
        this.field = field;
    }

    @Override protected final List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(handler), field))); }
}
