package mctmods.resourcedatapackloader.core.integration.lightningcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;

import java.util.List;
import java.util.Objects;

abstract class LightningCraftListTarget extends ListTarget {
    private final String recipes;

    LightningCraftListTarget(String recipes) { this.recipes = recipes; }

    @Override protected final List<Object> live() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(recipes);
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(Objects.requireNonNull(AdapterReflect.invoke(null, type, "instance")), "getRecipeList")));
    }

    @Override public final List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }
}
