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
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.event.IModBusEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public final class ScriptModEvents {
    private static final Map<Class<?>, List<ScriptEventDef>> BY_CLASS = new ConcurrentHashMap<>();
    private static final Map<Class<?>, List<ScriptEventDef>> RESOLVED = new ConcurrentHashMap<>();
    private static final Set<Class<?>> RUNNING = new HashSet<>();
    private static final String FORGE_BUS = "forge";
    private static final double TABLE_REACH = 8.0D;

    private ScriptModEvents() {}

    public static void clear() {
        BY_CLASS.clear();
        RESOLVED.clear();
    }

    public static void accept(ResourceLocation owner, ScriptEventDef def) {
        String name = def.className();
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("{}: a mod_event needs a class, ignoring it", owner);
            return;
        }
        if (!FORGE_BUS.equals(def.busName())) {
            ContentLog.LOGGER.error("{}: the bus {} is not known, use one of {}, ignoring it", owner, def.busName(), FORGE_BUS);
            return;
        }
        Class<?> found;
        try { found = Class.forName(name, false, ScriptModEvents.class.getClassLoader()); }
        catch (ClassNotFoundException | LinkageError e) {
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
            ContentLog.LOGGER.warn("{}: {} is posted on the mod bus, never on the {} bus, so this entry never runs", owner, name, FORGE_BUS);
        }
        ContentLog.LOGGER.info("{}: mod_event hears {} on the {} bus{}", owner, name, FORGE_BUS, def.subclasses() ? ", and every event that extends it" : "");
        BY_CLASS.computeIfAbsent(found, key -> new ArrayList<>()).add(def);
        RESOLVED.clear();
    }

    private static List<ScriptEventDef> resolve(Class<?> eventClass) {
        return RESOLVED.computeIfAbsent(eventClass, key -> {
            List<ScriptEventDef> heard = new ArrayList<>();
            for (Class<?> level = key; level != null && Event.class.isAssignableFrom(level); level = level.getSuperclass()) {
                List<ScriptEventDef> named = BY_CLASS.get(level);
                if (named == null) { continue; }
                for (ScriptEventDef def : named) {
                    if (level == key || def.subclasses()) { heard.add(def); }
                }
            }
            return heard;
        });
    }

    public static void onAny(Event event) {
        if (BY_CLASS.isEmpty()) { return; }
        List<ScriptEventDef> entries = resolve(event.getClass());
        if (!entries.isEmpty()) { fire(entries, event); }
    }

    private static void fire(List<ScriptEventDef> entries, Event event) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) { return; }
        if (!server.isSameThread()) {
            if (server.isRunning()) { server.submit(() -> fire(entries, event)).join(); }
            return;
        }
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
            if (cancelled && event.isCancelable()) { event.setCanceled(true); }
        }
        finally { RUNNING.remove(event.getClass()); }
    }

    private static LevelAccessor levelOf(MinecraftServer server, Event event) {
        if (event instanceof EntityEvent entityEvent) { return entityEvent.getEntity().level(); }
        if (event instanceof LevelEvent levelEvent) { return levelEvent.getLevel(); }
        if (event instanceof BlockEvent blockEvent) { return blockEvent.getLevel(); }
        if (event instanceof EnchantmentLevelSetEvent enchanting) { return enchanting.getLevel(); }
        return event instanceof AnvilUpdateEvent anvil ? anvil.getPlayer().level() : server.overworld();
    }

    @Nullable private static Entity actorOf(Event event, ServerLevel level) {
        if (event instanceof EntityEvent entityEvent) { return entityEvent.getEntity(); }
        if (event instanceof BlockEvent.BreakEvent breaking) { return breaking.getPlayer(); }
        if (event instanceof BlockEvent.EntityPlaceEvent placed) { return placed.getEntity(); }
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
