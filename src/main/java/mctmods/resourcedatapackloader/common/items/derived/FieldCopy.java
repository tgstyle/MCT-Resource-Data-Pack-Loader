package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public final class FieldCopy {
    private FieldCopy() {}

    static void write(Class<?> owner, Object target, String name, Object value) {
        Field found = MemberNames.field(owner, name);
        if (found == null) { throw new IllegalStateException(owner.getSimpleName() + " has no field " + name); }
        try {
            found.setAccessible(true);
            found.set(target, value);
        }
        catch (ReflectiveOperationException e) { throw new IllegalStateException("Could not write " + name + " of " + target.getClass().getName() + ": " + e, e); }
    }

    static void replace(Object target, Object from, Object to) {
        for (Class<?> level = target.getClass(); level != null && level != Object.class; level = level.getSuperclass()) {
            for (Field field : level.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.getType().isPrimitive()) { continue; }
                try {
                    field.setAccessible(true);
                    if (field.get(target) == from) { field.set(target, to); }
                }
                catch (ReflectiveOperationException e) { throw new IllegalStateException("Could not replace field " + field.getName() + " of " + level.getName() + ": " + e, e); }
            }
        }
    }

    public static void all(Object from, Object to) {
        for (Class<?> level = from.getClass(); level != null && level != Object.class; level = level.getSuperclass()) {
            for (Field field : level.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) { continue; }
                try {
                    field.setAccessible(true);
                    Object value = field.get(from);
                    field.set(to, value == from ? to : value);
                }
                catch (ReflectiveOperationException e) {
                    throw new IllegalStateException("Could not copy field " + field.getName() + " of " + level.getName() + ": " + e, e);
                }
            }
        }
    }
}
