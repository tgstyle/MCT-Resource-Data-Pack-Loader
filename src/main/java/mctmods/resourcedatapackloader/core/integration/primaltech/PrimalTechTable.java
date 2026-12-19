package mctmods.resourcedatapackloader.core.integration.primaltech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;

import java.util.List;
import java.util.Objects;

abstract class PrimalTechTable extends ListTarget {
    private final String type;

    PrimalTechTable(String type) { this.type = type; }

    final Class<?> recipeType() throws ClassNotFoundException { return AdapterReflect.type(type); }

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(recipeType(), "recipes"))); }

    final void register(Object recipe) throws ReflectiveOperationException { live().add(recipe); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }
}
