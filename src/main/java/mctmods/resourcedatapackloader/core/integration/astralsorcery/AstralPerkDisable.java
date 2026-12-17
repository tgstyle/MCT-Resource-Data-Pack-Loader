package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.mixin.integration.forge.IEventBus;

import com.google.gson.JsonObject;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.IEventListener;
import net.minecraftforge.fml.common.eventhandler.ListenerList;

final class AstralPerkDisable implements AstralPerkOp {
    private static final String EVENT = "hellfirepvp.astralsorcery.common.event.APIRegistryEvent$PerkDisable";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("op", "perk"));
    private static final Map<Object, Integer> DISABLED = new ConcurrentHashMap<>();
    private static final IEventListener LISTENER = AstralPerkDisable::onEvent;
    private static ListenerList listeners;
    private static volatile Method perkOf;
    private static volatile Method setDisabled;
    private final Object perk;
    private boolean held;

    private AstralPerkDisable(Object perk) { this.perk = perk; }

    @Nullable static AstralPerkOp read(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object perk = AstralPerkOps.perkOf(entry, "perk", where);
        return perk == null ? null : new AstralPerkDisable(perk);
    }

    @Override public void apply() throws ReflectiveOperationException {
        AstralPerkPlayers.around(() -> {
            hold(perk);
            held = true;
            AstralPerkTree.refresh(perk);
        });
    }

    @Override public void revert() throws ReflectiveOperationException {
        if (!held) { return; }
        AstralPerkPlayers.around(() -> {
            release(perk);
            held = false;
            AstralPerkTree.refresh(perk);
        });
    }

    private static void hold(Object perk) throws ReflectiveOperationException {
        prepare();
        if (DISABLED.isEmpty()) { listeners.register(busId(), EventPriority.NORMAL, LISTENER); }
        DISABLED.merge(perk, 1, Integer::sum);
    }

    private static void release(Object perk) {
        DISABLED.computeIfPresent(perk, (key, count) -> count == 1 ? null : count - 1);
        if (DISABLED.isEmpty()) { listeners.unregister(busId(), LISTENER); }
    }

    private static void prepare() throws ReflectiveOperationException {
        if (listeners != null) { return; }
        Class<?> type = AdapterReflect.type(EVENT);
        perkOf = type.getMethod("getPerk");
        setDisabled = type.getMethod("setPerkDisabled", boolean.class);
        listeners = ((Event) AdapterReflect.create(type, null, null, null)).getListenerList();
    }

    private static int busId() { return ((IEventBus) MinecraftForge.EVENT_BUS).getBusID(); }

    private static void onEvent(Event event) {
        try {
            if (DISABLED.containsKey(perkOf.invoke(event))) { setDisabled.invoke(event, Boolean.TRUE); }
        }
        catch (ReflectiveOperationException | RuntimeException ex) { ContentLog.LOGGER.errorOnce("Astral perk disable could not read a perk event: {}", ex.toString()); }
    }
}
