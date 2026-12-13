package mctmods.resourcedatapackloader.core.integration.thermal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

final class ThermalReflect {
    private static final String BASE = "cofh.thermalexpansion.util.managers.";

    private ThermalReflect() {}

    static Class<?> manager(String name) throws ClassNotFoundException { return type(BASE + name); }

    static Class<?> type(String name) throws ClassNotFoundException { return Class.forName(name, true, ThermalReflect.class.getClassLoader()); }

    static Field access(Class<?> type, String name) throws NoSuchFieldException {
        Field field = type.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }

    static Object field(Class<?> type, String name) throws ReflectiveOperationException { return access(type, name).get(null); }

    static Object member(Object target, String name) throws ReflectiveOperationException { return target.getClass().getField(name).get(target); }

    static Object call(Object target, String name, Object... args) throws ReflectiveOperationException { return invoke(target, target.getClass(), name, args); }

    @Nullable static Object invoke(@Nullable Object target, Class<?> type, String name, Object... args) throws ReflectiveOperationException {
        Method method = pick(type, name, args);
        method.setAccessible(true);
        return method.invoke(target, args);
    }

    static Object create(String name, Object... args) throws ReflectiveOperationException {
        Class<?> type = type(name);
        for (Constructor<?> constructor : type.getDeclaredConstructors()) {
            if (!fits(constructor.getParameterTypes(), args)) { continue; }
            constructor.setAccessible(true);
            return constructor.newInstance(args);
        }
        throw new NoSuchMethodException(type + ".<init>");
    }

    private static Method pick(Class<?> type, String name, Object[] args) throws NoSuchMethodException {
        for (Class<?> level = type; level != null; level = level.getSuperclass()) {
            for (Method method : level.getDeclaredMethods()) {
                if (method.getName().equals(name) && !method.isBridge() && fits(method.getParameterTypes(), args)) { return method; }
            }
        }
        throw new NoSuchMethodException(type + "." + name);
    }

    private static boolean fits(Class<?>[] params, Object[] args) {
        if (params.length != args.length) { return false; }
        for (int i = 0; i < params.length; i++) {
            if (!fit(params[i], args[i])) { return false; }
        }
        return true;
    }

    private static boolean fit(Class<?> param, @Nullable Object arg) {
        if (param == int.class) { return arg instanceof Integer; }
        if (param == boolean.class) { return arg instanceof Boolean; }
        return !param.isPrimitive() && (arg == null || param.isInstance(arg));
    }
}
