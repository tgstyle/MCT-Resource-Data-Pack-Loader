package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class ModEventTable<T> {
    private static final String FORGE_BUS = "forge";
    private final String kind;
    private final BiConsumer<List<T>, Event> handler;
    private final Map<Heard, List<Entry<T>>> byClass = new ConcurrentHashMap<>();
    private final Map<Heard, Consumer<?>> listeners = new ConcurrentHashMap<>();

    public ModEventTable(String kind, BiConsumer<List<T>, Event> handler) {
        this.kind = kind;
        this.handler = handler;
    }

    public void clear() {
        byClass.clear();
        for (Consumer<?> listener : listeners.values()) { NeoForge.EVENT_BUS.unregister(listener); }
        listeners.clear();
    }

    public void accept(Identifier owner, @Nullable String name, @Nullable String busName, boolean subclasses, EventPriority priority, T def) {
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
            ContentLog.LOGGER.warn("{}: {} is posted on the mod bus, never on the forge bus, so this entry never runs", owner, name);
            return;
        }
        boolean heard = false;
        for (Class<? extends Event> target : targets(found.asSubclass(Event.class))) {
            Heard heardAt = new Heard(target, priority);
            if (unheard(target, heardAt)) { continue; }
            byClass.computeIfAbsent(heardAt, _ -> new ArrayList<>()).add(new Entry<>(def, subclasses));
            heard = true;
        }
        if (!heard) {
            ContentLog.LOGGER.error("{}: the class {} is not a Forge event, ignoring it", owner, name);
            return;
        }
        ContentLog.LOGGER.info("{}: {} hears {} on the {} bus{}", owner, kind, name, FORGE_BUS, subclasses ? ", and every event that extends it" : "");
    }

    private static List<Class<? extends Event>> targets(Class<? extends Event> type) {
        if (!Modifier.isAbstract(type.getModifiers())) { return List.of(type); }
        List<Class<? extends Event>> all = new ArrayList<>();
        for (Class<?> inner : type.getDeclaredClasses()) {
            if (Event.class.isAssignableFrom(inner)) { all.addAll(targets(inner.asSubclass(Event.class))); }
        }
        return all;
    }

    private <E extends Event> boolean unheard(Class<E> type, Heard heard) {
        if (listeners.containsKey(heard)) { return false; }
        Consumer<E> listener = event -> onAny(heard, event);
        try {
            NeoForge.EVENT_BUS.addListener(heard.priority, false, type, listener);
        } catch (IllegalArgumentException e) {
            return true;
        }
        listeners.put(heard, listener);
        return false;
    }

    private void onAny(Heard heard, Event event) {
        List<Entry<T>> named = byClass.get(heard);
        if (named == null) { return; }
        boolean exact = event.getClass() == heard.type;
        List<T> entries = new ArrayList<>();
        for (Entry<T> entry : named) {
            if (exact || entry.subclasses) { entries.add(entry.def); }
        }
        if (!entries.isEmpty()) { handler.accept(entries, event); }
    }

    private record Entry<T>(T def, boolean subclasses) {}

    private record Heard(Class<?> type, EventPriority priority) {}
}
