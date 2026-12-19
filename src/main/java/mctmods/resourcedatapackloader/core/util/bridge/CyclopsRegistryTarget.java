package mctmods.resourcedatapackloader.core.util.bridge;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.util.List;
import java.util.Objects;

public abstract class CyclopsRegistryTarget extends ListTarget {
    private final String block;
    private final String name;

    protected CyclopsRegistryTarget(String block, String name) {
        this.block = block;
        this.name = name;
    }

    private Object registry() throws ReflectiveOperationException {
        Object machine = AdapterReflect.invoke(null, AdapterReflect.type(block), "getInstance");
        if (machine == null) { throw new IllegalStateException("the " + name + " machine " + block + " is not built yet"); }
        return Objects.requireNonNull(AdapterReflect.call(machine, "getRecipeRegistry"));
    }

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(registry(), "allRecipes"))); }

    protected final void register(Object input, Object output, Object properties) throws ReflectiveOperationException {
        Object registry = registry();
        AdapterReflect.invoke(registry, registry.getClass(), "registerRecipe", input, output, properties);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(Objects.requireNonNull(AdapterReflect.call(entry, "getInput")), "getIngredient"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(Objects.requireNonNull(AdapterReflect.call(entry, "getOutput")), "getFirstItemStack"); }
}
