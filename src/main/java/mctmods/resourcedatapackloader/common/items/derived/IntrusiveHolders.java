package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;

final class IntrusiveHolders {
    private IntrusiveHolders() {}

    static <T> Holder.Reference<T> create(ResourceKey<? extends Registry<T>> registry, T value) { return registry(registry).createIntrusiveHolder(value); }

    static <T> void release(ResourceKey<? extends Registry<T>> registry, T value) {
        Field held = MemberNames.field(MappedRegistry.class, "unregisteredIntrusiveHolders");
        if (held == null) { return; }
        try {
            held.setAccessible(true);
            Object map = held.get(registry(registry));
            if (map instanceof Map<?, ?> pending) { pending.remove(value); }
        }
        catch (ReflectiveOperationException e) { ContentLog.LOGGER.error("Could not release the registry holder of {}: {}", value, e.toString()); }
    }

    @SuppressWarnings("unchecked") private static <T> MappedRegistry<T> registry(ResourceKey<? extends Registry<T>> key) { return (MappedRegistry<T>) BuiltInRegistries.REGISTRY.get(key.location()); }
}
