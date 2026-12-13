package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.common.collect.BiMap;
import java.lang.reflect.Field;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;

final class BridgeRegistry {
    private final RecipeBridge bridge;
    private final ForgeRegistry<?> registry;
    private final BiMap<ResourceLocation, Object> names;
    private final BiMap<Integer, Object> ids;
    private final BiMap<Object, Object> owners;
    private final List<Object> view = new AbstractList<Object>() {
        @Override public Object get(int index) { return entries().get(index); }

        @Override public int size() { return registry.getValuesCollection().size(); }

        @Override public void add(int index, Object entry) { register(entry); }
    };

    private BridgeRegistry(RecipeBridge bridge, ForgeRegistry<?> registry, BiMap<ResourceLocation, Object> names, BiMap<Integer, Object> ids, BiMap<Object, Object> owners) {
        this.bridge = bridge;
        this.registry = registry;
        this.names = names;
        this.ids = ids;
        this.owners = owners;
    }

    @Nullable static BridgeRegistry open(RecipeBridge bridge, ForgeRegistry<?> registry) {
        Object names = table(registry, "names");
        Object ids = table(registry, "ids");
        Object owners = table(registry, "owners");
        if (names == null || ids == null || owners == null) {
            ContentLog.LOGGER.error("Recipe bridge {}: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it", bridge.id());
            return null;
        }
        return new BridgeRegistry(bridge, registry, ReflectionUtil.cast(names), ReflectionUtil.cast(ids), ReflectionUtil.cast(owners));
    }

    @Nullable private static Object table(ForgeRegistry<?> registry, String name) {
        Field field = ReflectionUtil.fieldOrNull(ForgeRegistry.class, name);
        try { return field == null ? null : field.get(registry); }
        catch (IllegalAccessException | RuntimeException ex) { return null; }
    }

    List<Object> view() { return view; }

    List<Object> entries() { return new ArrayList<>(registry.getValuesCollection()); }

    @Nullable BridgeLedger.Added located(Object entry) {
        int index = 0;
        for (Object candidate : registry.getValuesCollection()) {
            if (candidate == entry) { return new BridgeLedger.Added(entry, null, index); }
            index++;
        }
        return null;
    }

    List<BridgeLedger.Removed> removeAll(List<Object> remaining) {
        List<BridgeLedger.Removed> out = new ArrayList<>();
        boolean locked = thaw();
        try {
            for (Object value : entries()) {
                if (!BridgeStore.take(remaining, value)) { continue; }
                ResourceLocation name = names.inverse().remove(value);
                Integer id = ids.inverse().remove(value);
                Object owner = owners.inverse().remove(value);
                out.add(new BridgeLedger.Removed(value, new Slot(name, owner), id == null ? -1 : id));
            }
        }
        finally { freeze(locked); }
        return out;
    }

    void putBack(BridgeLedger.Removed removed) {
        if (!(removed.key() instanceof Slot)) { return; }
        Slot slot = (Slot) removed.key();
        boolean locked = thaw();
        try {
            names.put(slot.name, removed.entry());
            if (removed.index() >= 0) { ids.put(removed.index(), removed.entry()); }
            if (slot.owner != null) { owners.put(slot.owner, removed.entry()); }
        }
        catch (RuntimeException ex) { ContentLog.LOGGER.error("Recipe bridge {}: putting {} back into the Forge registry failed: {}", bridge.id(), slot.name, ex.toString()); }
        finally { freeze(locked); }
    }

    private void register(Object entry) {
        if (!registry.getRegistrySuperType().isInstance(entry)) {
            ContentLog.LOGGER.error("Recipe bridge {}: {} is not a {}, ignoring the add", bridge.id(), entry.getClass().getName(), registry.getRegistrySuperType().getName());
            return;
        }
        boolean locked = thaw();
        try { put(registry, entry); }
        catch (RuntimeException ex) { ContentLog.LOGGER.error("Recipe bridge {}: registering {} in the Forge registry failed: {}", bridge.id(), entry, ex.toString()); }
        finally { freeze(locked); }
    }

    private static <V extends IForgeRegistryEntry<V>> void put(ForgeRegistry<V> target, Object entry) { target.register(ReflectionUtil.cast(entry)); }

    <T> T thawed(Supplier<T> work) {
        boolean locked = thaw();
        try { return work.get(); }
        finally { freeze(locked); }
    }

    private boolean thaw() {
        boolean locked = registry.isLocked();
        registry.unfreeze();
        return locked;
    }

    private void freeze(boolean locked) {
        if (locked) { registry.freeze(); }
    }

    static final class Slot {
        private final ResourceLocation name;
        @Nullable private final Object owner;

        private Slot(ResourceLocation name, @Nullable Object owner) {
            this.name = name;
            this.owner = owner;
        }
    }
}
