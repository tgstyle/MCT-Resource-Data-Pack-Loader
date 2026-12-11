package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public final class FieldCopy {
    private FieldCopy() {}

    static Field field(Class<?> owner, String name) {
        Field found = MemberNames.field(owner, name);
        if (found == null) { throw new IllegalStateException(owner.getSimpleName() + " has no field " + name); }
        found.setAccessible(true);
        return found;
    }

    public static void all(Object from, Object to) { each(from, from, to, to); }

    public static void replace(Object target, Object old, Object made) { each(target, old, made, target); }

    private static void each(Object from, Object old, Object made, Object to) {
        for (Class<?> level = from.getClass(); level != null && level != Object.class && !level.getName().startsWith("java."); level = level.getSuperclass()) {
            for (Field field : level.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) { continue; }
                try {
                    field.setAccessible(true);
                    Object value = field.get(from);
                    if (value == old) { field.set(to, made); }
                    else if (from != to) { field.set(to, value); }
                }
                catch (ReflectiveOperationException e) {
                    throw new IllegalStateException("Could not copy field " + field.getName() + " of " + level.getName() + ": " + e, e);
                }
            }
        }
    }
}
