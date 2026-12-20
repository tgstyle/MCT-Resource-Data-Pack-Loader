package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

final class Ae2Access {
    private static final String ENTRY = "appeng.api.AEApi";
    private static final String API = "appeng.api.IAppEngApi";
    private static final String CONTAINER = "appeng.api.features.IRegistryContainer";

    private Ae2Access() {}

    static Object registry(String accessor, String registryType) throws ReflectiveOperationException {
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

    static <T> T held(Object registry, String field) throws ReflectiveOperationException {
        return ReflectionUtil.cast(AdapterReflect.access(registry.getClass(), field).get(registry));
    }

    static <K, V> Map<K, V> map(Object registry, String field) throws ReflectiveOperationException { return held(registry, field); }
}
