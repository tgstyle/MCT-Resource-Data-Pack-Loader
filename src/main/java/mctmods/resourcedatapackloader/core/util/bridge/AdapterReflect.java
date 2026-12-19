package mctmods.resourcedatapackloader.core.util.bridge;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public final class AdapterReflect {
    private AdapterReflect() {}

    public static Class<?> type(String name) throws ClassNotFoundException { return Class.forName(name, true, AdapterReflect.class.getClassLoader()); }

    public static Field access(Class<?> type, String name) throws NoSuchFieldException {
        Field field = type.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }

    @Nullable public static Object field(Class<?> type, String name) throws ReflectiveOperationException { return access(type, name).get(null); }

    @Nullable public static Object call(Object target, String name, Object... args) throws ReflectiveOperationException { return invoke(target, target.getClass(), name, args); }

    public static List<Object> single(Object target, String getter) throws ReflectiveOperationException { return Collections.singletonList(call(target, getter)); }

    public static List<Object> pair(Object target, String first, String second) throws ReflectiveOperationException { return Arrays.asList(call(target, first), call(target, second)); }

    public static List<Object> copyOf(Object target, String getter) throws ReflectiveOperationException { return new ArrayList<>(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(call(target, getter)))); }

    @Nullable public static Object invoke(@Nullable Object target, Class<?> type, String name, Object... args) throws ReflectiveOperationException {
        Method method = pick(type, name, args);
        method.setAccessible(true);
        return method.invoke(target, args);
    }

    public static ItemStack recipeOutput(Object recipe, String type) throws ReflectiveOperationException { return (ItemStack) invoke(recipe, type(type), "getRecipeOutput"); }

    public static Object create(Class<?> type, Object... args) throws ReflectiveOperationException {
        for (Constructor<?> constructor : type.getDeclaredConstructors()) {
            if (!fits(constructor.getParameterTypes(), args)) { continue; }
            constructor.setAccessible(true);
            return constructor.newInstance(args);
        }
        throw new NoSuchMethodException(type + ".<init>");
    }

    public static Object createExact(Class<?> type, Class<?>[] params, Object... args) throws ReflectiveOperationException {
        Constructor<?> constructor = type.getDeclaredConstructor(params);
        constructor.setAccessible(true);
        return constructor.newInstance(args);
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
        if (param == long.class) { return arg instanceof Long; }
        if (param == float.class) { return arg instanceof Float; }
        if (param == boolean.class) { return arg instanceof Boolean; }
        return !param.isPrimitive() && (arg == null || param.isInstance(arg));
    }
}
