package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.anvils.AnvilRules;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.core.config.Config;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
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
    private static final ModEventTable<ScriptEventDef> TABLE = new ModEventTable<>(ScriptEventDef.MOD_EVENT);
    private static final Set<Class<?>> RUNNING = new HashSet<>();
    private static final double TABLE_REACH = 8.0D;

    private ScriptModEvents() {}

    public static void register() {
        for (ScriptEventBus bus : ScriptEventBus.values()) { bus.bus.register(new Listener(bus)); }
    }

    public static void clear() { TABLE.clear(); }

    public static void accept(ResourceLocation owner, ScriptEventDef def) { TABLE.accept(owner, def.className, def.busName, def.subclasses, def); }

    public static final class Listener {
        private final ScriptEventBus bus;

        private Listener(ScriptEventBus bus) { this.bus = bus; }

        @SubscribeEvent(priority = EventPriority.HIGHEST) public void onHighest(Event event) { hear(EventPriority.HIGHEST, event); }

        @SubscribeEvent(priority = EventPriority.HIGH) public void onHigh(Event event) { hear(EventPriority.HIGH, event); }

        @SubscribeEvent(priority = EventPriority.NORMAL) public void onNormal(Event event) { hear(EventPriority.NORMAL, event); }

        @SubscribeEvent(priority = EventPriority.LOW) public void onLow(Event event) { hear(EventPriority.LOW, event); }

        @SubscribeEvent(priority = EventPriority.LOWEST) public void onLowest(Event event) { hear(EventPriority.LOWEST, event); }

        private void hear(EventPriority priority, Event event) {
            if (TABLE.empty(bus)) { return; }
            List<ScriptEventDef> entries = new ArrayList<>();
            for (ScriptEventDef entry : TABLE.resolve(bus, event.getClass())) {
                if (entry.priority == priority) { entries.add(entry); }
            }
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
            boolean disable = ScriptEventDef.disablesOnError(ScriptEventDef.MOD_EVENT);
            IBlockState state = event instanceof BlockEvent ? ((BlockEvent) event).getState() : null;
            for (ScriptEventDef entry : entries) {
                if (!entry.due(time) || !entry.filter.matches(world, pos, dimension, state, entity, ItemStack.EMPTY)) { continue; }
                if (ScriptActions.apply(entry, world, pos, bindings, disable)) {
                    cancelled = true;
                    if (Config.scripts.stopOnCancel && event.isCancelable()) { break; }
                }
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
