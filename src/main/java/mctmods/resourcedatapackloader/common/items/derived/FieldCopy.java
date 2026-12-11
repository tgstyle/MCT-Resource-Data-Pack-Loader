package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.Unsafes;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class FieldCopy {
    private static final String DELEGATE = "net.minecraftforge.registries.RegistryDelegate";

    private FieldCopy() {}

    public static Object copy(Object from, Class<?> type) {
        Object copy = Unsafes.allocate(type);
        all(from, copy);
        return copy;
    }

    public static void all(Object from, Object to) { each(from, from, to, to); }

    public static void replace(Object target, Object old, Object made) { each(target, old, made, target); }

    public static <T extends IForgeRegistryEntry<T>> void rename(T copy, Class<T> type, ResourceLocation key) throws ReflectiveOperationException {
        Constructor<?> made = Class.forName(DELEGATE).getDeclaredConstructor(Object.class, Class.class);
        made.setAccessible(true);
        MemberNames.accessibleField(type, "delegate").set(copy, made.newInstance(copy, type));
        MemberNames.accessibleField(type, "registryName").set(copy, null);
        copy.setRegistryName(key);
    }

    private static void each(Object from, Object old, Object made, Object to) {
        for (Class<?> level = from.getClass(); level != null && level != Object.class; level = level.getSuperclass()) {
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
