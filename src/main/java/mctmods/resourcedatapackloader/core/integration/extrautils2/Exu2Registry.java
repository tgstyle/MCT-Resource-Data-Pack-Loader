package mctmods.resourcedatapackloader.core.integration.extrautils2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

abstract class Exu2Registry implements AdapterTarget {
    static final String BASE = "com.rwtema.extrautils2.machine.EnergyBaseRecipe$EnergyBaseItem";
    private static final String MACHINE = "com.rwtema.extrautils2.api.machine.Machine";
    private static final String REGISTRY = "com.rwtema.extrautils2.api.machine.MachineRecipeRegistry";
    private static final String GENERIC = "com.rwtema.extrautils2.recipes.GenericMachineRecipe";

    abstract Object machine() throws ReflectiveOperationException;

    final Object registry() throws ReflectiveOperationException {
        return Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(MACHINE), "recipes_registry").get(machine()));
    }

    final List<?> slots(String member) throws ReflectiveOperationException {
        return (List<?>) Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(MACHINE), member).get(machine()));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object recipe : (Iterable<?>) registry()) { found.add(recipe); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        if (AdapterReflect.type(BASE).isInstance(entry)) {
            Object ref = Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(BASE), "itemRef").get(entry));
            Collection<Object> stacks = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(ref, "getSubItems")));
            found.addAll(stacks);
        }
        else if (AdapterReflect.type(GENERIC).isInstance(entry)) {
            found.addAll(stacks(entry, "inputItemStackMap"));
            Map<Object, List<String>> fluids = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(GENERIC), "inputFluidStackMap").get(entry)));
            for (List<String> names : fluids.values()) {
                for (String fluidName : names) {
                    Fluid fluid = FluidRegistry.getFluid(fluidName);
                    if (fluid != null) { found.add(new FluidStack(fluid, 1)); }
                }
            }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        if (!AdapterReflect.type(GENERIC).isInstance(entry)) { return new ArrayList<>(); }
        return stacks(entry, "outputItemStackMap");
    }

    private static List<Object> stacks(Object entry, String member) throws ReflectiveOperationException {
        Map<Object, List<ItemStack>> slots = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(GENERIC), member).get(entry)));
        List<Object> found = new ArrayList<>();
        for (List<ItemStack> list : slots.values()) { found.addAll(list); }
        return found;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = entries().indexOf(entry);
        if (index < 0) { return -1; }
        return Boolean.TRUE.equals(AdapterReflect.call(registry(), "removeRecipe", entry)) ? index : -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object registry = registry();
        AdapterReflect.call(registry, "addRecipe", entry);
        List<Object> live = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(REGISTRY), "recipes").get(registry)));
        live.remove(live.size() - 1);
        live.add(Math.min(Math.max(index, 0), live.size()), entry);
    }
}
