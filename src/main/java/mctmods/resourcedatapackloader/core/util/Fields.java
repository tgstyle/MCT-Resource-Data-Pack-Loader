package mctmods.resourcedatapackloader.core.util;

import java.lang.reflect.Field;
import javax.annotation.Nullable;

public final class Fields {
    private Fields() {}

    public static Field open(String owner, String name) {
        try { return open(Class.forName(owner, false, Fields.class.getClassLoader()), name); }
        catch (ClassNotFoundException e) { throw new IllegalStateException("No class " + owner, e); }
    }

    public static Field open(Class<?> owner, String name) {
        try {
            Field field = owner.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException e) {
            throw new IllegalStateException("No field " + name + " in " + owner.getName(), e);
        }
    }

    @Nullable public static Object read(Field field, @Nullable Object holder) {
        try { return field.get(holder); }
        catch (IllegalAccessException e) { throw new IllegalStateException("Could not read " + field.getName(), e); }
    }

    public static void write(Field field, Object holder, @Nullable Object value) {
        try { field.set(holder, value); }
        catch (IllegalAccessException e) { throw new IllegalStateException("Could not write " + field.getName(), e); }
    }
}
