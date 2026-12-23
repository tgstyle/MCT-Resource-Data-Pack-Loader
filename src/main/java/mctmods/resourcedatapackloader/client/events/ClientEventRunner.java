package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.scripts.ClientScheduler;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;
import net.neoforged.neoforge.client.event.RenderHighlightEvent;

public final class ClientEventRunner {
    private static final double GROW = 0.002D;
    private static boolean started;
    private static boolean joined;
    private static long ticks;
    private static long shownTicks = -1L;
    private static float shownPartial = -1.0F;
    private static List<String> shownLeft = new ArrayList<>();
    private static List<String> shownRight = new ArrayList<>();

    private ClientEventRunner() {}

    public static void onTick(ClientTickEvent.Post ignoredEvent) {
        Minecraft game = Minecraft.getInstance();
        if (!started) {
            started = true;
            fire(ClientEventDef.CLIENT_START, game.player);
        }
        if (game.player == null) {
            joined = false;
            return;
        }
        ticks++;
        ClientScripts.refresh();
        if (!joined) {
            joined = true;
            fire(ClientEventDef.CLIENT_LOGIN, game.player);
        }
        fire(ClientEventDef.CLIENT_TICK, game.player);
        ClientScheduler.tick();
    }

    public static boolean started() { return started; }

    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut ignoredEvent) {
        joined = false;
        fire(ClientEventDef.CLIENT_LOGOUT, null);
    }

    public static void onText(CustomizeGuiOverlayEvent.DebugText event) {
        if (!Minecraft.getInstance().getDebugOverlay().showDebugScreen()) { return; }
        event.getLeft().addAll(debugLines(false));
        event.getRight().addAll(debugLines(true));
    }

    public static List<String> debugLines(boolean right) {
        Minecraft game = Minecraft.getInstance();
        if (game.player == null) { return new ArrayList<>(); }
        float partial = game.getTimer().getGameTimeDeltaPartialTick(false);
        if (shownTicks != ticks || shownPartial != partial) { buildDebug(game.player, partial); }
        return new ArrayList<>(right ? shownRight : shownLeft);
    }

    private static void buildDebug(Player player, float partial) {
        List<String> left = new ArrayList<>();
        List<String> right = new ArrayList<>();
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.DEBUG_TEXT);
        for (ClientEventDef def : defs) {
            if (!def.line.isEmpty() && passes(def, player, player.blockPosition(), null)) { (def.right ? right : left).add(def.lineValue.text(DataReader.client())); }
        }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("left", left);
        bindings.put("right", right);
        for (ClientEventDef def : defs) {
            if (def.script != null && passes(def, player, player.blockPosition(), null)) { ClientScripts.run(def, player, bindings); }
        }
        shownLeft = left;
        shownRight = right;
        shownTicks = ticks;
        shownPartial = partial;
    }

    public static void onHighlight(RenderHighlightEvent.Block event) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.BLOCK_HIGHLIGHT);
        Minecraft game = Minecraft.getInstance();
        ClientLevel level = game.level;
        if (defs.isEmpty() || level == null || game.player == null) { return; }
        BlockPos pos = event.getTarget().getBlockPos();
        BlockState state = level.getBlockState(pos);
        if (state.isAir() || !level.getWorldBorder().isWithinBounds(pos)) { return; }
        for (ClientEventDef def : defs) {
            if (!passes(def, game.player, pos, state)) { continue; }
            event.setCanceled(true);
            if (def.script == null || !ScriptEngine.CANCEL.equals(ClientScripts.run(def, game.player, shape(pos, state)))) { box(event, def, game.player, level, pos, state); }
            return;
        }
    }

    private static Map<String, Object> shape(BlockPos pos, BlockState state) {
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("pos", pos);
        bindings.put("state", state);
        return bindings;
    }

    private static void fire(String kind, @Nullable Player player) {
        for (ClientEventDef def : ClientEvents.of(kind)) {
            if (def.due(ticks) && (player == null ? def.when == null : passes(def, player, player.blockPosition(), null))) { run(def, player); }
        }
    }

    private static void run(ClientEventDef def, @Nullable Player player) {
        if (!ScriptEngine.CANCEL.equals(ClientScripts.run(def, player))) { ClientActions.run(def); }
    }

    private static boolean passes(ClientEventDef def, Player player, BlockPos pos, @Nullable BlockState state) { return passes(def, player, pos, state, player.getMainHandItem()); }

    public static boolean passes(ClientEventDef def, Player player, BlockPos pos, @Nullable BlockState state, ItemStack stack) {
        if (!def.filter.matches(player.level(), pos, state, player, stack)) { return false; }
        return def.when == null || ClientWhen.met(def.when, player);
    }

    private static void box(RenderHighlightEvent.Block event, ClientEventDef def, Player player, ClientLevel level, BlockPos pos, BlockState state) {
        Vec3 camera = event.getCamera().getPosition();
        AABB shape = state.getShape(level, pos, CollisionContext.of(player)).bounds().move(pos).inflate(GROW).move(-camera.x, -camera.y, -camera.z);
        LevelRenderer.renderLineBox(event.getPoseStack(), event.getMultiBufferSource().getBuffer(RenderType.lines()), shape, def.red, def.green, def.blue, def.alpha);
    }
}
