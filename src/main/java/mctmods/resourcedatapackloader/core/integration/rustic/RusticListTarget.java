package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;

import java.util.List;

abstract class RusticListTarget extends ListTarget {
    private final String field;

    RusticListTarget(String field) { this.field = field; }

    @Override protected List<Object> live() throws ReflectiveOperationException { return RusticJson.list(field); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getResult"); }

    void append(Object recipe) throws ReflectiveOperationException { live().add(recipe); }
}
