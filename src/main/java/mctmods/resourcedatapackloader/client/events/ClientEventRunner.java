package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.client.event.RenderHighlightEvent;
import net.minecraftforge.event.TickEvent;

public final class ClientEventRunner {
    private static final double GROW = 0.002D;
    private static boolean started;
    private static boolean joined;
    private static long ticks;

    private ClientEventRunner() {}

    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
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
        if (!joined) {
            joined = true;
            fire(ClientEventDef.CLIENT_LOGIN, game.player);
        }
        fire(ClientEventDef.CLIENT_TICK, game.player);
    }

    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut ignoredEvent) {
        joined = false;
        fire(ClientEventDef.CLIENT_LOGOUT, null);
    }

    public static void onText(CustomizeGuiOverlayEvent.DebugText event) {
        if (!Minecraft.getInstance().options.renderDebug) { return; }
        event.getLeft().addAll(debugLines(false));
        event.getRight().addAll(debugLines(true));
    }

    public static List<String> debugLines(boolean right) {
        List<String> lines = new ArrayList<>();
        Minecraft game = Minecraft.getInstance();
        if (game.player == null) { return lines; }
        for (ClientEventDef def : ClientEvents.of(ClientEventDef.DEBUG_TEXT)) {
            if (def.right == right && passes(def, game.player, game.player.blockPosition(), null)) { lines.add(def.lineValue.text(DataReader.client())); }
        }
        return lines;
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
            box(event, def, game.player, level, pos, state);
            return;
        }
    }

    private static void fire(String kind, @Nullable Player player) {
        for (ClientEventDef def : ClientEvents.of(kind)) {
            if (def.due(ticks) && (player == null ? def.when == null : passes(def, player, player.blockPosition(), null))) { ClientActions.run(def); }
        }
    }

    private static boolean passes(ClientEventDef def, Player player, BlockPos pos, @Nullable BlockState state) {
        if (!def.filter.matches(player.level(), pos, state, player, player.getMainHandItem())) { return false; }
        return def.when == null || ClientWhen.met(def.when, player);
    }

    private static void box(RenderHighlightEvent.Block event, ClientEventDef def, Player player, ClientLevel level, BlockPos pos, BlockState state) {
        Vec3 camera = event.getCamera().getPosition();
        AABB shape = state.getShape(level, pos, CollisionContext.of(player)).bounds().move(pos).inflate(GROW).move(-camera.x, -camera.y, -camera.z);
        LevelRenderer.renderLineBox(event.getPoseStack(), event.getMultiBufferSource().getBuffer(RenderType.lines()), shape, def.red, def.green, def.blue, def.alpha);
    }
}
