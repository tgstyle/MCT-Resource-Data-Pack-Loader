package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.blocks.BlockVariants;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ScriptWorldEvents {
    private static final String FELL = "rdplScriptFell";
    private static final Map<World, List<Pending>> QUEUES = new WeakHashMap<>();

    private ScriptWorldEvents() {}

    @SubscribeEvent(priority = EventPriority.LOW) public static void onExplosion(ExplosionEvent.Detonate event) {
        World world = event.getWorld();
        if (!ScriptEvents.has(ScriptEventDef.EXPLOSION) || world.isRemote) { return; }
        Explosion explosion = event.getExplosion();
        BlockPos pos = new BlockPos(explosion.getPosition());
        Entity source = explosion.exploder;
        if (ScriptEventHandlers.fireWith(ScriptEventDef.EXPLOSION, world, pos, null, source, ItemStack.EMPTY, null, ScriptEvents.POS, pos, "blocks", event.getAffectedBlocks(), ScriptEvents.ENTITY, source)) { event.getAffectedBlocks().clear(); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onWorldTick(TickEvent.WorldTickEvent event) {
        World world = event.world;
        if (event.phase != TickEvent.Phase.END || world.isRemote) { return; }
        drain(world);
        if (!ScriptEvents.has(ScriptEventDef.LEVEL_TICK)) { return; }
        long time = world.getTotalWorldTime();
        if (ScriptEvents.idle(ScriptEventDef.LEVEL_TICK, time)) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.LEVEL_TICK, world, BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null, "tick", time, "dimension", world.provider.getDimension());
    }

    public static void serverStarted(MinecraftServer server) { serverEvent(ScriptEventDef.SERVER_STARTED, server); }

    public static void serverStopping(MinecraftServer server) { serverEvent(ScriptEventDef.SERVER_STOPPING, server); }

    private static void serverEvent(String kind, MinecraftServer server) {
        if (!ScriptEvents.has(kind)) { return; }
        ScriptEventHandlers.fireWith(kind, server.getWorld(0), BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onFallStart(EntityJoinWorldEvent event) {
        Entity entity = event.getEntity();
        if (!(entity instanceof EntityFallingBlock) || event.getWorld().isRemote || !ScriptEvents.has(ScriptEventDef.BLOCK_FALL_START) || entity.getEntityData().getBoolean(FELL)) { return; }
        entity.getEntityData().setBoolean(FELL, true);
        BlockPos pos = entity.getPosition();
        IBlockState state = ((EntityFallingBlock) entity).getBlock();
        ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_FALL_START, event.getWorld(), pos, state, entity, ItemStack.EMPTY, null, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.ENTITY, entity);
    }

    public static void randomTicked(World world, BlockPos pos, IBlockState state) {
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_RANDOM_TICK) || !(world instanceof WorldServer)) { return; }
        queue(world, new Pending(ScriptEventDef.BLOCK_RANDOM_TICK, pos.toImmutable(), state, null, null));
    }

    public static void fallEnded(EntityFallingBlock entity, BlockPos landing) {
        World world = entity.world;
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_FALL_END) || !(world instanceof WorldServer)) { return; }
        queue(world, new Pending(ScriptEventDef.BLOCK_FALL_END, landing.toImmutable(), entity.getBlock(), entity, null));
    }

    public static void detectorChanged(World world, BlockPos pos, IBlockState state, String detector) {
        if (!ScriptEvents.has(ScriptEventDef.DETECTOR_CHANGE) || !(world instanceof WorldServer)) { return; }
        queue(world, new Pending(ScriptEventDef.DETECTOR_CHANGE, pos.toImmutable(), state, null, detector));
    }

    private static void queue(World world, Pending pending) { QUEUES.computeIfAbsent(world, key -> new ArrayList<>()).add(pending); }

    private static void drain(World world) {
        if (QUEUES.isEmpty()) { return; }
        List<Pending> due = QUEUES.remove(world);
        if (due == null) { return; }
        for (Pending pending : due) {
            if (pending.entity != null && !world.getBlockState(pending.pos).equals(pending.state)) { continue; }
            if (pending.detector != null) { detected(world, pending); continue; }
            ScriptEventHandlers.fireWith(pending.kind, world, pending.pos, pending.state, pending.entity, ItemStack.EMPTY, null, ScriptEvents.POS, pending.pos, ScriptEvents.STATE, pending.state, ScriptEvents.ENTITY, pending.entity);
        }
    }

    private static void detected(World world, Pending pending) {
        if (world.getBlockState(pending.pos).getBlock() != pending.state.getBlock()) { return; }
        ScriptEventHandlers.fireWith(pending.kind, world, pending.pos, pending.state, null, ItemStack.EMPTY, null, ScriptEvents.POS, pending.pos, ScriptEvents.STATE, pending.state, EventFilter.DETECTOR, pending.detector, "powered", pending.state.getValue(BlockVariants.POWERED));
    }

    private static final class Pending {
        private final String kind;
        private final BlockPos pos;
        private final IBlockState state;
        @Nullable private final Entity entity;
        @Nullable private final String detector;

        private Pending(String kind, BlockPos pos, IBlockState state, @Nullable Entity entity, @Nullable String detector) {
            this.kind = kind;
            this.pos = pos;
            this.state = state;
            this.entity = entity;
            this.detector = detector;
        }
    }
}
