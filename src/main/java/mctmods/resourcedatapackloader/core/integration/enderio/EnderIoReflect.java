package mctmods.resourcedatapackloader.core.integration.enderio;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class EnderIoReflect {
    private static final String BASE = "crazypants.enderio.base.";

    private EnderIoReflect() {}

    static Class<?> type(String name) throws ClassNotFoundException { return Class.forName(BASE + name, true, EnderIoReflect.class.getClassLoader()); }

    static Object singleton(String name) throws ReflectiveOperationException { return invoke(null, type(name), "getInstance"); }

    static Object call(Object target, String name, Object... args) throws ReflectiveOperationException { return invoke(target, target.getClass(), name, args); }

    @Nullable static Object invoke(@Nullable Object target, Class<?> type, String name, Object... args) throws ReflectiveOperationException {
        Method method = pick(type, name, args.length);
        method.setAccessible(true);
        return method.invoke(target, args);
    }

    static Field lookupField(Class<?> type) throws NoSuchFieldException {
        Field field = type.getDeclaredField("lookup");
        field.setAccessible(true);
        return field;
    }

    static Field field(Class<?> type, String name) throws NoSuchFieldException {
        for (Class<?> level = type; level != null; level = level.getSuperclass()) {
            for (Field field : level.getDeclaredFields()) {
                if (!field.getName().equals(name)) { continue; }
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(type + "." + name);
    }

    @Nullable static Object read(Object target, String name) throws ReflectiveOperationException { return field(target.getClass(), name).get(target); }

    static void write(Object target, String name, @Nullable Object value) throws ReflectiveOperationException { field(target.getClass(), name).set(target, value); }

    static void leaves(@Nullable Object value, List<Object> into) {
        if (value instanceof ItemStack) { into.add(value); }
        else if (value instanceof Collection) {
            for (Object each : (Collection<?>) value) { leaves(each, into); }
        }
    }

    private static Method pick(Class<?> type, String name, int count) throws NoSuchMethodException {
        for (Class<?> level = type; level != null; level = level.getSuperclass()) {
            for (Method method : level.getDeclaredMethods()) {
                if (method.getName().equals(name) && method.getParameterTypes().length == count && !method.isBridge()) { return method; }
            }
        }
        throw new NoSuchMethodException(type + "." + name);
    }
}
