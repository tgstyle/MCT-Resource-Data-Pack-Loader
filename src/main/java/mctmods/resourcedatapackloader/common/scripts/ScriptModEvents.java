package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.enchanting.EnchantmentLevelSetEvent;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScriptModEvents {
    private static final Map<Class<?>, List<ScriptEventDef>> BY_CLASS = new ConcurrentHashMap<>();
    private static final Set<Class<?>> RUNNING = new HashSet<>();
    private static final Map<Class<?>, Consumer<?>> LISTENERS = new ConcurrentHashMap<>();
    private static final double TABLE_REACH = 8.0D;
    private static final String GAME_BUS = "forge";

    private ScriptModEvents() {}

    public static void clear() {
        BY_CLASS.clear();
        for (Consumer<?> listener : LISTENERS.values()) { NeoForge.EVENT_BUS.unregister(listener); }
        LISTENERS.clear();
    }

    public static void accept(Identifier owner, ScriptEventDef def) {
        String name = def.className();
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("{}: a mod_event needs a class, ignoring it", owner);
            return;
        }
        if (!GAME_BUS.equals(def.busName())) {
            ContentLog.LOGGER.error("{}: the bus {} is not known, use one of {}, ignoring it", owner, def.busName(), GAME_BUS);
            return;
        }
        Class<?> found;
        try {
            found = Class.forName(name, false, ScriptModEvents.class.getClassLoader());
        } catch (ClassNotFoundException | LinkageError e) {
            ContentLog.LOGGER.error("{}: the class {} was not found, ignoring it", owner, name);
            return;
        }
        if (!Event.class.isAssignableFrom(found)) {
            ContentLog.LOGGER.error("{}: the class {} is not a Forge event, ignoring it", owner, name);
            return;
        }
        if (Modifier.isAbstract(found.getModifiers()) && !def.subclasses()) {
            ContentLog.LOGGER.error("{}: the class {} is abstract, so Forge never posts it; add \"subclasses\": true, ignoring it", owner, name);
            return;
        }
        if (IModBusEvent.class.isAssignableFrom(found)) {
            ContentLog.LOGGER.warn("{}: {} is posted on the mod bus, never on the forge bus, so this entry never runs", owner, name);
            return;
        }
        boolean heard = false;
        for (Class<? extends Event> target : targets(found.asSubclass(Event.class))) {
            if (unheard(target)) { continue; }
            BY_CLASS.putIfAbsent(target, new ArrayList<>());
            BY_CLASS.get(target).add(def);
            heard = true;
        }
        if (!heard) {
            ContentLog.LOGGER.error("{}: the class {} is not a Forge event, ignoring it", owner, name);
            return;
        }
        ContentLog.LOGGER.info("{}: mod_event hears {} on the {} bus{}", owner, name, GAME_BUS, def.subclasses() ? ", and every event that extends it" : "");
    }

    private static List<Class<? extends Event>> targets(Class<? extends Event> type) {
        if (!Modifier.isAbstract(type.getModifiers())) { return List.of(type); }
        List<Class<? extends Event>> all = new ArrayList<>();
        for (Class<?> inner : type.getDeclaredClasses()) {
            if (Event.class.isAssignableFrom(inner)) { all.addAll(targets(inner.asSubclass(Event.class))); }
        }
        return all;
    }

    private static <T extends Event> boolean unheard(Class<T> type) {
        if (LISTENERS.containsKey(type)) { return false; }
        Consumer<T> listener = event -> onAny(type, event);
        try {
            NeoForge.EVENT_BUS.addListener(EventPriority.LOW, false, type, listener);
        } catch (IllegalArgumentException e) {
            return true;
        }
        LISTENERS.put(type, listener);
        return false;
    }

    private static void onAny(Class<?> type, Event event) {
        List<ScriptEventDef> named = BY_CLASS.get(type);
        if (named == null) { return; }
        List<ScriptEventDef> entries = event.getClass() == type ? named : named.stream().filter(ScriptEventDef::subclasses).toList();
        if (!entries.isEmpty()) { fire(entries, event); }
    }

    private static void fire(List<ScriptEventDef> entries, Event event) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null || !server.isSameThread()) { return; }
        if (!(levelOf(server, event) instanceof ServerLevel level) || !RUNNING.add(event.getClass())) { return; }
        try {
            Entity entity = actorOf(event, level);
            Player player = entity instanceof Player who ? who : null;
            Map<String, Object> bindings = ScriptEvents.bind(level, player);
            bindings.put("event", event);
            bindings.put(ScriptEvents.PLAYER, player);
            BlockPos pos = posOf(event, entity);
            ScriptEvents.complete(bindings, pos, entity, entity instanceof LivingEntity living ? living.getMainHandItem() : ItemStack.EMPTY, player);
            long time = level.getGameTime();
            boolean cancelled = false;
            for (ScriptEventDef entry : entries) {
                if (!entry.due(time) || !entry.filter().matches(level, pos, null, entity, ItemStack.EMPTY)) { continue; }
                if (ScriptActions.apply(entry, level, pos, bindings, true)) { cancelled = true; }
            }
            if (cancelled && event instanceof ICancellableEvent cancellable) { cancellable.setCanceled(true); }
        }
        finally { RUNNING.remove(event.getClass()); }
    }

    private static Object levelOf(MinecraftServer server, Event event) {
        if (event instanceof EntityEvent entityEvent) { return entityEvent.getEntity().level(); }
        if (event instanceof LevelEvent levelEvent) { return levelEvent.getLevel(); }
        if (event instanceof BlockEvent blockEvent) { return blockEvent.getLevel(); }
        if (event instanceof ItemEntityPickupEvent pickup) { return pickup.getPlayer().level(); }
        if (event instanceof EnchantmentLevelSetEvent enchanting) { return enchanting.getLevel(); }
        return event instanceof AnvilUpdateEvent anvil ? anvil.getPlayer().level() : server.overworld();
    }

    @Nullable private static Entity actorOf(Event event, ServerLevel level) {
        if (event instanceof EntityEvent entityEvent) { return entityEvent.getEntity(); }
        if (event instanceof BreakBlockEvent breaking) { return breaking.getPlayer(); }
        if (event instanceof BlockEvent.EntityPlaceEvent placed) { return placed.getEntity(); }
        if (event instanceof ItemEntityPickupEvent pickup) { return pickup.getPlayer(); }
        if (event instanceof AnvilUpdateEvent anvil) { return anvil.getPlayer(); }
        if (!(event instanceof EnchantmentLevelSetEvent enchanting)) { return null; }
        BlockPos at = enchanting.getPos();
        return level.getNearestPlayer(at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, TABLE_REACH, false);
    }

    private static BlockPos posOf(Event event, @Nullable Entity entity) {
        if (event instanceof BlockEvent blockEvent) { return blockEvent.getPos(); }
        if (event instanceof EnchantmentLevelSetEvent enchanting) { return enchanting.getPos(); }
        return entity == null ? BlockPos.ZERO : entity.blockPosition();
    }
}
