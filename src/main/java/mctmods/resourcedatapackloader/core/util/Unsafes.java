package mctmods.resourcedatapackloader.core.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;

public final class Unsafes {
    private static Object unsafe;
    private static MethodHandle allocator;
    private static MethodHandle fieldOffset;
    private static MethodHandle putObject;

    private Unsafes() {}

    public static <T> T allocate(Class<T> type) {
        try {
            return type.cast(allocator().invoke(type));
        } catch (Throwable e) {
            throw new IllegalStateException("Could not allocate " + type.getName() + ": " + e, e);
        }
    }

    public static void set(Object target, String name, Object value) {
        try {
            Field field = target.getClass().getDeclaredField(name);
            long offset = (long) fieldOffset().invoke(field);
            putObject().invoke(target, offset, value);
        } catch (Throwable e) {
            throw new IllegalStateException("Could not set " + name + " on " + target.getClass().getName() + ": " + e, e);
        }
    }

    private static synchronized MethodHandle allocator() throws ReflectiveOperationException {
        if (allocator == null) { allocator = bound("allocateInstance", MethodType.methodType(Object.class, Class.class)); }
        return allocator;
    }

    private static synchronized MethodHandle fieldOffset() throws ReflectiveOperationException {
        if (fieldOffset == null) { fieldOffset = bound("objectFieldOffset", MethodType.methodType(long.class, Field.class)); }
        return fieldOffset;
    }

    private static synchronized MethodHandle putObject() throws ReflectiveOperationException {
        if (putObject == null) { putObject = bound("putObject", MethodType.methodType(void.class, Object.class, long.class, Object.class)); }
        return putObject;
    }

    private static MethodHandle bound(String name, MethodType type) throws ReflectiveOperationException {
        if (unsafe == null) {
            Field field = Class.forName("sun.misc.Unsafe").getDeclaredField("theUnsafe");
            field.setAccessible(true);
            unsafe = field.get(null);
        }
        return MethodHandles.lookup().findVirtual(unsafe.getClass(), name, type).bindTo(unsafe);
    }
}
