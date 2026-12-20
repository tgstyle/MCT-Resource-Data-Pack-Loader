package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

abstract class Ae2Machine implements AdapterTarget {
    private final String accessor;
    private final String registryType;

    Ae2Machine(String accessor, String registryType) {
        this.accessor = accessor;
        this.registryType = registryType;
    }

    final Object registry() throws ReflectiveOperationException { return Ae2Access.registry(accessor, registryType); }

    @Nullable static ItemStack unwrap(@Nullable Object optional) {
        return optional == null ? null : (ItemStack) ((Optional<?>) optional).orElse(null);
    }

    static List<Object> copyOf(Object holder, String getter) throws ReflectiveOperationException {
        Collection<Object> held = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(holder, getter)));
        return new ArrayList<>(held);
    }

    @Override public final List<Object> entries() throws ReflectiveOperationException { return copyOf(registry(), "getRecipes"); }

    @Override public final int remove(Object entry) throws ReflectiveOperationException {
        return Boolean.TRUE.equals(AdapterReflect.call(registry(), "removeRecipe", entry)) ? 0 : -1;
    }

    @Override public final void restore(Object entry, int index) throws ReflectiveOperationException { AdapterReflect.call(registry(), "addRecipe", entry); }
}
