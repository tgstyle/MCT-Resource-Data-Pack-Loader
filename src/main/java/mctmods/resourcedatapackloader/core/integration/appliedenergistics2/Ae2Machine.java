package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

abstract class Ae2Machine implements AdapterTarget {
    private static final String ENTRY = "appeng.api.AEApi";
    private static final String API = "appeng.api.IAppEngApi";
    private static final String CONTAINER = "appeng.api.features.IRegistryContainer";
    private final String accessor;
    private final String registryType;

    Ae2Machine(String accessor, String registryType) {
        this.accessor = accessor;
        this.registryType = registryType;
    }

    final Object registry() throws ReflectiveOperationException {
        try {
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            Class<?> api = AdapterReflect.type(API);
            Class<?> container = AdapterReflect.type(CONTAINER);
            Object held = lookup.findStatic(AdapterReflect.type(ENTRY), "instance", MethodType.methodType(api)).invoke();
            Object registries = lookup.findVirtual(api, "registries", MethodType.methodType(container)).invoke(held);
            return lookup.findVirtual(container, accessor, MethodType.methodType(AdapterReflect.type(registryType))).invoke(registries);
        }
        catch (ReflectiveOperationException | RuntimeException | Error ex) { throw ex; }
        catch (Throwable ex) { throw new InvocationTargetException(ex); }
    }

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
