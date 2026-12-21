package mctmods.resourcedatapackloader.core.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;

public final class Unsafes {
    private static Object unsafe;
    private static MethodHandle allocator;
    private static MethodHandle offset;
    private static MethodHandle putter;

    private Unsafes() {}

    public static <T> T allocate(Class<T> type) {
        try {
            init();
            return type.cast(allocator.invoke(type));
        } catch (Throwable e) {
            throw new IllegalStateException("Could not allocate " + type.getName() + ": " + e, e);
        }
    }

    public static void set(Object target, String field, Object value) {
        try {
            init();
            long at = (long) offset.invoke(target.getClass().getDeclaredField(field));
            putter.invoke(target, at, value);
        } catch (Throwable e) {
            throw new IllegalStateException("Could not set " + field + " on " + target.getClass().getName() + ": " + e, e);
        }
    }

    private static synchronized void init() throws ReflectiveOperationException {
        if (unsafe != null) { return; }
        Class<?> type = Class.forName("sun.misc.Unsafe");
        Field field = type.getDeclaredField("theUnsafe");
        field.setAccessible(true);
        Object instance = field.get(null);
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        allocator = lookup.findVirtual(type, "allocateInstance", MethodType.methodType(Object.class, Class.class)).bindTo(instance);
        offset = lookup.findVirtual(type, "objectFieldOffset", MethodType.methodType(long.class, Field.class)).bindTo(instance);
        putter = lookup.findVirtual(type, "putObject", MethodType.methodType(void.class, Object.class, long.class, Object.class)).bindTo(instance);
        unsafe = instance;
    }
}
