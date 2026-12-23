package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.ClientPackCommands;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptHost;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ClientScripts {
    public static final String RDPL = "rdpl";
    public static final String PLAYER = "player";
    public static final String DRAW = "draw";
    public static final String WIDTH = "width";
    public static final String HEIGHT = "height";
    private static final Set<String> TOLD = new HashSet<>();
    private static final Object FAILED = new Object();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static ScriptMemory memory = new ScriptMemory();

    private ClientScripts() {}

    public static void listen() {
        ScriptHost.clientWarmup((_, scope) -> {
            Minecraft game = Minecraft.getInstance();
            Context.javaToJS(new ClientRdplApi(game, null), scope);
            Context.javaToJS(new ClientPlayerView(null), scope);
            Context.javaToJS(new ClientLevelView(null), scope);
            Context.javaToJS(ItemStack.EMPTY, scope);
            Context.javaToJS(memory, scope);
        });
    }

    public static ScriptMemory memory() { return memory; }

    public static void clearSession() {
        memory = new ScriptMemory();
        ClientScheduler.clear();
        ClientDraw.forget();
    }

    public static void refresh() {
        if (ClientCompat.loading(Minecraft.getInstance())) { return; }
        if (GENERATION.stale() && ClientEventRunner.started()) { ScriptHost.CLIENT.reload(); }
    }

    public static void reload() {
        clearSession();
        if (!ClientEventRunner.started()) { return; }
        Path root = PackManager.get().getRoot();
        if (root != null) { PackManager.get().scan(root); }
        GENERATION.stale();
        ScriptHost.CLIENT.reload();
        ClientPackCommands.refresh();
    }

    @Nullable public static String run(ClientEventDef def, @Nullable Player player) { return run(def, player, Collections.emptyMap()); }

    @Nullable public static String run(ClientEventDef def, @Nullable Player player, Map<String, Object> extra) { return run(def.script, def.id, player, extra); }

    public static void draw(GuiGraphicsExtractor graphics, ScriptRef script, String id, int width, int height) {
        ClientDraw draw = new ClientDraw(graphics);
        Map<String, Object> extra = new HashMap<>();
        extra.put(DRAW, draw);
        extra.put(WIDTH, width);
        extra.put(HEIGHT, height);
        try { run(script, id, Minecraft.getInstance().player, extra); }
        finally { draw.close(); }
    }

    @Nullable public static String run(@Nullable ScriptRef script, String id, @Nullable Player player, Map<String, Object> extra) {
        if (script == null) { return null; }
        if (!Minecraft.getInstance().isSameThread()) {
            ContentLog.LOGGER.errorOnce(TOLD, id, "Client script {} was called off the client thread, so it did not run", id);
            return null;
        }
        ScriptHost.CLIENT.prepare();
        return ScriptHost.CLIENT.run(script, bindings(player, extra), true, id);
    }

    public static boolean allows(ScriptRef script, String entry, Player player) {
        if (!Minecraft.getInstance().isSameThread()) { return false; }
        ScriptHost.CLIENT.prepare();
        Object result = ScriptHost.CLIENT.result(script, bindings(player, Collections.emptyMap()), FAILED);
        if (result == FAILED) {
            ScriptEngine.logHeldBack(script, entry);
            return false;
        }
        return Context.toBoolean(result);
    }

    private static Map<String, Object> bindings(@Nullable Player player, Map<String, Object> extra) {
        Minecraft game = Minecraft.getInstance();
        Map<String, Object> bindings = new HashMap<>(extra);
        ClientPlayerView view = game.player == null || player == null ? null : new ClientPlayerView(game.player);
        bindings.put(RDPL, new ClientRdplApi(game, view));
        bindings.put(PLAYER, view);
        return bindings;
    }
}
