package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.core.config.Config;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.enchanting.EnchantmentLevelSetEvent;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScriptModEvents {
    private static final ModEventTable<ScriptEventDef> TABLE = new ModEventTable<>(ScriptEventDef.MOD_EVENT, ScriptEventDef::priority, ScriptModEvents::fire);
    private static final Set<Class<?>> RUNNING = new HashSet<>();
    private static final double TABLE_REACH = 8.0D;

    private ScriptModEvents() {}

    public static void clear() { TABLE.clear(); }

    public static void accept(ResourceLocation owner, ScriptEventDef def) { TABLE.accept(owner, def.className(), def.busName(), def.subclasses(), def); }

    private static void fire(List<ScriptEventDef> entries, Event event) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null || !server.isSameThread()) { return; }
        if (!(levelOf(server, event) instanceof ServerLevel level) || !RUNNING.add(event.getClass())) { return; }
        try {
            Entity entity = actorOf(event, level);
            Player player = entity instanceof Player found ? found : null;
            Map<String, Object> bindings = ScriptEvents.bind(level, player);
            bindings.put("event", event);
            bindings.put(ScriptEvents.PLAYER, player);
            BlockPos pos = posOf(event, entity);
            ScriptEvents.complete(bindings, pos, entity, entity instanceof LivingEntity living ? living.getMainHandItem() : ItemStack.EMPTY, player);
            long time = level.getGameTime();
            boolean cancelled = false;
            boolean disable = ScriptEventDef.disablesOnError(ScriptEventDef.MOD_EVENT);
            BlockState state = event instanceof BlockEvent blockEvent ? blockEvent.getState() : null;
            for (ScriptEventDef entry : entries) {
                if (!entry.due(time) || !entry.filter().matches(level, pos, state, entity, ItemStack.EMPTY)) { continue; }
                if (ScriptActions.apply(entry, level, pos, bindings, disable)) {
                    cancelled = true;
                    if (Config.scripts.stopOnCancel() && event instanceof ICancellableEvent) { break; }
                }
            }
            if (cancelled && event instanceof ICancellableEvent cancellable) { cancellable.setCanceled(true); }
        } finally { RUNNING.remove(event.getClass()); }
    }

    private static LevelAccessor levelOf(MinecraftServer server, Event event) {
        if (event instanceof EntityEvent entityEvent) { return entityEvent.getEntity().level(); }
        if (event instanceof LevelEvent levelEvent) { return levelEvent.getLevel(); }
        if (event instanceof BlockEvent blockEvent) { return blockEvent.getLevel(); }
        if (event instanceof ItemEntityPickupEvent pickup) { return pickup.getPlayer().level(); }
        if (event instanceof EnchantmentLevelSetEvent enchanting) { return enchanting.getLevel(); }
        return event instanceof AnvilUpdateEvent anvil ? anvil.getPlayer().level() : server.overworld();
    }

    @Nullable private static Entity actorOf(Event event, ServerLevel level) {
        if (event instanceof EntityEvent entityEvent) { return entityEvent.getEntity(); }
        if (event instanceof BlockEvent.BreakEvent breaking) { return breaking.getPlayer(); }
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
