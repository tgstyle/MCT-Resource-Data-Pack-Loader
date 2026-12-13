package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.util.block.Detectors;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class ScriptWorldEvents {
    private static final String FELL = "rdplScriptFell";
    private static final Map<Level, List<Pending>> QUEUES = new WeakHashMap<>();

    private ScriptWorldEvents() {}

    @SubscribeEvent(priority = EventPriority.LOW) public static void onExplosion(ExplosionEvent.Detonate event) {
        if (!ScriptEvents.has(ScriptEventDef.EXPLOSION) || !(event.getLevel() instanceof ServerLevel level)) { return; }
        Explosion explosion = event.getExplosion();
        BlockPos pos = BlockPos.containing(explosion.getPosition());
        Entity source = explosion.getDirectSourceEntity();
        if (ScriptEventHandlers.fireWith(ScriptEventDef.EXPLOSION, level, pos, null, source, ItemStack.EMPTY, null, ScriptEvents.POS, pos, "blocks", event.getAffectedBlocks(), ScriptEvents.ENTITY, source)) { event.getAffectedBlocks().clear(); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) { return; }
        drain(level);
        if (!ScriptEvents.has(ScriptEventDef.LEVEL_TICK)) { return; }
        long time = level.getGameTime();
        if (ScriptEvents.idle(ScriptEventDef.LEVEL_TICK, time)) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.LEVEL_TICK, level, BlockPos.ZERO, null, null, ItemStack.EMPTY, null, "tick", time, "dimension", level.dimension().location().toString());
    }

    public static void serverStarted(MinecraftServer server) {
        ScriptHooks.started();
        serverEvent(ScriptEventDef.SERVER_STARTED, server);
    }

    public static void serverStopping(MinecraftServer server) {
        serverEvent(ScriptEventDef.SERVER_STOPPING, server);
        ScriptHooks.stopped();
    }

    private static void serverEvent(String kind, MinecraftServer server) {
        if (ScriptEvents.has(kind)) { ScriptEventHandlers.fireWith(kind, server.overworld(), BlockPos.ZERO, null, null, ItemStack.EMPTY, null); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onFallStart(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (!(entity instanceof FallingBlockEntity falling) || !(event.getLevel() instanceof ServerLevel level) || !ScriptEvents.has(ScriptEventDef.BLOCK_FALL_START) || entity.getPersistentData().getBoolean(FELL)) { return; }
        entity.getPersistentData().putBoolean(FELL, true);
        BlockPos pos = entity.blockPosition();
        BlockState state = falling.getBlockState();
        ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_FALL_START, level, pos, state, entity, ItemStack.EMPTY, null, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.ENTITY, entity);
    }

    public static void randomTicked(Level level, BlockPos pos, BlockState state) {
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_RANDOM_TICK) || !(level instanceof ServerLevel)) { return; }
        queue(level, new Pending(ScriptEventDef.BLOCK_RANDOM_TICK, pos.immutable(), state, null, null));
    }

    public static void fallEnded(FallingBlockEntity entity, BlockPos landing) {
        Level level = entity.level();
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_FALL_END) || !(level instanceof ServerLevel)) { return; }
        queue(level, new Pending(ScriptEventDef.BLOCK_FALL_END, landing.immutable(), entity.getBlockState(), entity, null));
    }

    public static void detectorChanged(Level level, BlockPos pos, BlockState state, String detector) {
        if (!ScriptEvents.has(ScriptEventDef.DETECTOR_CHANGE) || !(level instanceof ServerLevel)) { return; }
        queue(level, new Pending(ScriptEventDef.DETECTOR_CHANGE, pos.immutable(), state, null, detector));
    }

    private static void queue(Level level, Pending pending) { QUEUES.computeIfAbsent(level, key -> new ArrayList<>()).add(pending); }

    private static void drain(ServerLevel level) {
        if (QUEUES.isEmpty()) { return; }
        List<Pending> due = QUEUES.remove(level);
        if (due == null) { return; }
        for (Pending pending : due) {
            if (pending.entity != null && !level.getBlockState(pending.pos).equals(pending.state)) { continue; }
            if (pending.detector != null) { detected(level, pending); continue; }
            ScriptEventHandlers.fireWith(pending.kind, level, pending.pos, pending.state, pending.entity, ItemStack.EMPTY, null, ScriptEvents.POS, pending.pos, ScriptEvents.STATE, pending.state, ScriptEvents.ENTITY, pending.entity);
        }
    }

    private static void detected(ServerLevel level, Pending pending) {
        if (!level.getBlockState(pending.pos).is(pending.state.getBlock())) { return; }
        ScriptEventHandlers.fireWith(pending.kind, level, pending.pos, pending.state, null, ItemStack.EMPTY, null, ScriptEvents.POS, pending.pos, ScriptEvents.STATE, pending.state, EventFilter.DETECTOR, pending.detector, "powered", pending.state.getValue(Detectors.POWERED));
    }

    private record Pending(String kind, BlockPos pos, BlockState state, @Nullable Entity entity, @Nullable String detector) {}
}
