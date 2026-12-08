package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.anvils.AnvilRules;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public final class ScriptModEvents {
    private static final Map<ScriptEventBus, Map<Class<?>, List<ScriptEventDef>>> BY_CLASS = new EnumMap<>(ScriptEventBus.class);
    private static final Map<ScriptEventBus, Map<Class<?>, List<ScriptEventDef>>> RESOLVED = new EnumMap<>(ScriptEventBus.class);
    private static final Set<Class<?>> RUNNING = new HashSet<>();
    private static final double TABLE_REACH = 8.0D;

    static {
        for (ScriptEventBus bus : ScriptEventBus.values()) {
            BY_CLASS.put(bus, new ConcurrentHashMap<>());
            RESOLVED.put(bus, new ConcurrentHashMap<>());
        }
    }

    private ScriptModEvents() {}

    public static void register() {
        for (ScriptEventBus bus : ScriptEventBus.values()) { bus.bus.register(new Listener(bus)); }
    }

    public static void clear() {
        BY_CLASS.values().forEach(Map::clear);
        RESOLVED.values().forEach(Map::clear);
    }

    public static void accept(ResourceLocation owner, ScriptEventDef def) {
        String name = def.className;
        if (name == null || name.isEmpty()) {
            ContentLog.LOGGER.error("{}: a mod_event needs a class, ignoring it", owner);
            return;
        }
        ScriptEventBus bus = def.busName == null ? null : ScriptEventBus.parse(def.busName);
        if (bus == null) {
            ContentLog.LOGGER.error("{}: the bus {} is not known, use one of {}, ignoring it", owner, def.busName, ScriptEventBus.ACCEPTED);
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
        if (Modifier.isAbstract(found.getModifiers()) && !def.subclasses) {
            ContentLog.LOGGER.error("{}: the class {} is abstract, so Forge never posts it; add \"subclasses\": true, ignoring it", owner, name);
            return;
        }
        ScriptEventBus posted = ScriptEventBus.postedOn(found);
        if (posted != null && posted != bus) {
            ContentLog.LOGGER.warn("{}: {} is posted on the {} bus, never on the {} bus, so this entry never runs; set \"bus\": \"{}\"", owner, name, posted.id, bus.id, posted.id);
        }
        ContentLog.LOGGER.info("{}: mod_event hears {} on the {} bus{}", owner, name, bus.id, def.subclasses ? ", and every event that extends it" : "");
        BY_CLASS.get(bus).computeIfAbsent(found, key -> new ArrayList<>()).add(def);
        RESOLVED.get(bus).clear();
    }

    private static List<ScriptEventDef> resolve(ScriptEventBus bus, Class<?> eventClass) {
        return RESOLVED.get(bus).computeIfAbsent(eventClass, key -> {
            List<ScriptEventDef> heard = new ArrayList<>();
            Map<Class<?>, List<ScriptEventDef>> entries = BY_CLASS.get(bus);
            for (Class<?> level = key; level != null && Event.class.isAssignableFrom(level); level = level.getSuperclass()) {
                List<ScriptEventDef> named = entries.get(level);
                if (named == null) { continue; }
                for (ScriptEventDef def : named) {
                    if (level == key || def.subclasses) { heard.add(def); }
                }
            }
            return heard;
        });
    }

    public static final class Listener {
        private final ScriptEventBus bus;

        private Listener(ScriptEventBus bus) { this.bus = bus; }

        @SubscribeEvent(priority = EventPriority.LOW) public void onAny(Event event) {
            if (BY_CLASS.get(bus).isEmpty()) { return; }
            List<ScriptEventDef> entries = resolve(bus, event.getClass());
            if (!entries.isEmpty()) { fire(entries, event); }
        }
    }

    private static void fire(List<ScriptEventDef> entries, Event event) {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null || !server.isCallingFromMinecraftThread()) { return; }
        World world = worldOf(server, event);
        if (!(world instanceof WorldServer) || !RUNNING.add(event.getClass())) { return; }
        try {
            Entity entity = actorOf(event, world);
            EntityPlayer player = entity instanceof EntityPlayer ? (EntityPlayer) entity : null;
            Map<String, Object> bindings = ScriptEvents.bind((WorldServer) world, player);
            bindings.put("event", event);
            bindings.put(ScriptEvents.PLAYER, player);
            BlockPos pos = posOf(event, entity);
            ScriptEvents.complete(bindings, pos, entity, entity instanceof EntityLivingBase ? ((EntityLivingBase) entity).getHeldItemMainhand() : ItemStack.EMPTY, player);
            long time = world.getTotalWorldTime();
            int dimension = world.provider.getDimension();
            boolean cancelled = false;
            for (ScriptEventDef entry : entries) {
                if (!entry.due(time) || !entry.filter.matches(world, pos, dimension, null, entity, ItemStack.EMPTY)) { continue; }
                if (ScriptActions.apply(entry, world, pos, bindings, true)) { cancelled = true; }
            }
            if (cancelled && event.isCancelable()) { event.setCanceled(true); }
        } finally { RUNNING.remove(event.getClass()); }
    }

    private static World worldOf(MinecraftServer server, Event event) {
        if (event instanceof EntityEvent) { return ((EntityEvent) event).getEntity().world; }
        if (event instanceof WorldEvent) { return ((WorldEvent) event).getWorld(); }
        if (event instanceof BlockEvent) { return ((BlockEvent) event).getWorld(); }
        if (event instanceof PlayerEvent) { return ((PlayerEvent) event).player.world; }
        if (event instanceof EnchantmentLevelSetEvent) { return ((EnchantmentLevelSetEvent) event).getWorld(); }
        EntityPlayer worker = event instanceof AnvilUpdateEvent ? AnvilRules.worker() : null;
        return worker == null ? server.getWorld(0) : worker.world;
    }

    @Nullable private static Entity actorOf(Event event, World world) {
        if (event instanceof EntityEvent) { return ((EntityEvent) event).getEntity(); }
        if (event instanceof BlockEvent.BreakEvent) { return ((BlockEvent.BreakEvent) event).getPlayer(); }
        if (event instanceof BlockEvent.EntityPlaceEvent) { return ((BlockEvent.EntityPlaceEvent) event).getEntity(); }
        if (event instanceof PlayerEvent) { return ((PlayerEvent) event).player; }
        if (event instanceof AnvilUpdateEvent) { return AnvilRules.worker(); }
        if (!(event instanceof EnchantmentLevelSetEvent)) { return null; }
        BlockPos at = ((EnchantmentLevelSetEvent) event).getPos();
        return world.getClosestPlayer(at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, TABLE_REACH, false);
    }

    private static BlockPos posOf(Event event, @Nullable Entity entity) {
        if (event instanceof BlockEvent) { return ((BlockEvent) event).getPos(); }
        if (event instanceof EnchantmentLevelSetEvent) { return ((EnchantmentLevelSetEvent) event).getPos(); }
        return entity == null ? BlockPos.ORIGIN : entity.getPosition();
    }
}
