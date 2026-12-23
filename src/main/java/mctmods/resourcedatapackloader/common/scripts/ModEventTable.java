package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.event.IModBusEvent;

public final class ModEventTable<T> {
    private static final String FORGE_BUS = "forge";
    private final String kind;
    private final BiConsumer<List<T>, Event> handler;
    private final Function<T, EventPriority> priority;
    private final Map<Class<?>, List<Entry<T>>> byClass = new ConcurrentHashMap<>();
    private final Map<Class<?>, Map<EventPriority, List<T>>> resolved = new ConcurrentHashMap<>();

    public ModEventTable(String kind, Function<T, EventPriority> priority, BiConsumer<List<T>, Event> handler) {
        this.kind = kind;
        this.priority = priority;
        this.handler = handler;
    }

    public void register() {
        for (EventPriority at : EventPriority.values()) { MinecraftForge.EVENT_BUS.addListener(at, false, Event.class, event -> onAny(at, event)); }
    }

    public void clear() {
        byClass.clear();
        resolved.clear();
    }

    public void accept(ResourceLocation owner, @Nullable String name, @Nullable String busName, boolean subclasses, T def) {
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("{}: a {} needs a class, ignoring it", owner, kind);
            return;
        }
        if (!FORGE_BUS.equals(busName)) {
            ContentLog.LOGGER.error("{}: the bus {} is not known, use one of {}, ignoring it", owner, busName, FORGE_BUS);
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
        if (IModBusEvent.class.isAssignableFrom(found)) {
            ContentLog.LOGGER.warn("{}: {} is posted on the mod bus, never on the {} bus, so this entry never runs", owner, name, FORGE_BUS);
            return;
        }
        byClass.computeIfAbsent(found, key -> new ArrayList<>()).add(new Entry<>(def, subclasses));
        resolved.clear();
        ContentLog.LOGGER.info("{}: {} hears {} on the {} bus{}", owner, kind, name, FORGE_BUS, subclasses ? ", and every event that extends it" : "");
    }

    private void onAny(EventPriority at, Event event) {
        if (byClass.isEmpty()) { return; }
        List<T> entries = resolve(event.getClass()).get(at);
        if (entries != null) { handler.accept(entries, event); }
    }

    private Map<EventPriority, List<T>> resolve(Class<?> eventClass) {
        return resolved.computeIfAbsent(eventClass, key -> {
            Map<EventPriority, List<T>> heard = new EnumMap<>(EventPriority.class);
            for (Class<?> level = key; level != null && Event.class.isAssignableFrom(level); level = level.getSuperclass()) {
                List<Entry<T>> named = byClass.get(level);
                if (named == null) { continue; }
                for (Entry<T> entry : named) {
                    if (level == key || entry.subclasses) { heard.computeIfAbsent(priority.apply(entry.def), at -> new ArrayList<>()).add(entry.def); }
                }
            }
            return heard;
        });
    }

    private record Entry<T>(T def, boolean subclasses) {}
}
