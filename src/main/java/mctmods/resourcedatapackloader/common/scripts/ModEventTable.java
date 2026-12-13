package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.Event;

public final class ModEventTable<T> {
    private final String kind;
    private final Map<ScriptEventBus, Map<Class<?>, List<Entry<T>>>> byClass = new EnumMap<>(ScriptEventBus.class);
    private final Map<ScriptEventBus, Map<Class<?>, List<T>>> resolved = new EnumMap<>(ScriptEventBus.class);

    public ModEventTable(String kind) {
        this.kind = kind;
        for (ScriptEventBus bus : ScriptEventBus.values()) {
            byClass.put(bus, new ConcurrentHashMap<>());
            resolved.put(bus, new ConcurrentHashMap<>());
        }
    }

    public void clear() {
        byClass.values().forEach(Map::clear);
        resolved.values().forEach(Map::clear);
    }

    public boolean empty(ScriptEventBus bus) { return byClass.get(bus).isEmpty(); }

    public void accept(ResourceLocation owner, @Nullable String name, @Nullable String busName, boolean subclasses, T def) {
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("{}: a {} needs a class, ignoring it", owner, kind);
            return;
        }
        ScriptEventBus bus = busName == null ? null : ScriptEventBus.parse(busName);
        if (bus == null) {
            ContentLog.LOGGER.error("{}: the bus {} is not known, use one of {}, ignoring it", owner, busName, ScriptEventBus.ACCEPTED);
            return;
        }
        Class<?> found;
        try {
            found = Class.forName(name, false, ModEventTable.class.getClassLoader());
        } catch (ClassNotFoundException | LinkageError e) {
            ContentLog.LOGGER.error("{}: the class {} was not found, ignoring it", owner, name);
            return;
        }
        if (!Event.class.isAssignableFrom(found)) {
            ContentLog.LOGGER.error("{}: the class {} is not a Forge event, ignoring it", owner, name);
            return;
        }
        if (Modifier.isAbstract(found.getModifiers()) && !subclasses) {
            ContentLog.LOGGER.error("{}: the class {} is abstract, so Forge never posts it; add \"subclasses\": true, ignoring it", owner, name);
            return;
        }
        ScriptEventBus posted = ScriptEventBus.postedOn(found);
        if (posted != null && posted != bus) {
            ContentLog.LOGGER.warn("{}: {} is posted on the {} bus, never on the {} bus, so this entry never runs; set \"bus\": \"{}\"", owner, name, posted.id, bus.id, posted.id);
        }
        ContentLog.LOGGER.info("{}: {} hears {} on the {} bus{}", owner, kind, name, bus.id, subclasses ? ", and every event that extends it" : "");
        byClass.get(bus).computeIfAbsent(found, key -> new ArrayList<>()).add(new Entry<>(def, subclasses));
        resolved.get(bus).clear();
    }

    public List<T> resolve(ScriptEventBus bus, Class<?> eventClass) {
        return resolved.get(bus).computeIfAbsent(eventClass, key -> {
            List<T> heard = new ArrayList<>();
            Map<Class<?>, List<Entry<T>>> entries = byClass.get(bus);
            for (Class<?> level = key; level != null && Event.class.isAssignableFrom(level); level = level.getSuperclass()) {
                List<Entry<T>> named = entries.get(level);
                if (named == null) { continue; }
                for (Entry<T> entry : named) {
                    if (level == key || entry.subclasses) { heard.add(entry.def); }
                }
            }
            return heard;
        });
    }

    private static final class Entry<T> {
        private final T def;
        private final boolean subclasses;

        private Entry(T def, boolean subclasses) {
            this.def = def;
            this.subclasses = subclasses;
        }
    }
}
