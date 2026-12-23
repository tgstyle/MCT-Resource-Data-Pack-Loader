package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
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
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientScripts {
    public static final String RDPL = "rdpl";
    public static final String PLAYER = "player";
    public static final String DRAW = "draw";
    public static final String WIDTH = "width";
    public static final String HEIGHT = "height";
    private static final Object FAILED = new Object();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static ScriptMemory memory = new ScriptMemory();

    private ClientScripts() {}

    public static void listen() {
        ScriptHost.clientWarmup((cx, scope) -> {
            Minecraft game = Minecraft.getMinecraft();
            Context.javaToJS(new ClientRdplApi(game, null), scope);
            Context.javaToJS(new ClientPlayerView(null), scope);
            Context.javaToJS(new ClientLevelView(null), scope);
            Context.javaToJS(ItemStack.EMPTY, scope);
            Context.javaToJS(memory, scope);
        });
        IResourceManager resources = game().getResourceManager();
        if (resources instanceof IReloadableResourceManager) { ((IReloadableResourceManager) resources).registerReloadListener(reloaded -> reload()); }
    }

    public static ScriptMemory memory() { return memory; }

    public static void clearSession() {
        memory = new ScriptMemory();
        ClientScheduler.clear();
        ClientDraw.forget();
    }

    public static void refresh() {
        if (GENERATION.stale() && ClientEventRunner.started()) { ScriptHost.CLIENT.reload(); }
    }

    private static void reload() {
        clearSession();
        if (!ClientEventRunner.started()) { return; }
        Path root = PackManager.get().getRoot();
        if (root != null) { PackManager.get().scan(root); }
        ScriptHost.CLIENT.reload();
        ClientPackCommands.refresh();
    }

    @Nullable public static String run(ClientEventDef def, @Nullable EntityPlayer player) { return run(def, player, Collections.emptyMap()); }

    @Nullable public static String run(ClientEventDef def, @Nullable EntityPlayer player, Map<String, Object> extra) { return run(def.script, def.id, player, extra); }

    public static void draw(ScriptRef script, String id, int width, int height) {
        ClientDraw draw = new ClientDraw();
        Map<String, Object> extra = new HashMap<>();
        extra.put(DRAW, draw);
        extra.put(WIDTH, width);
        extra.put(HEIGHT, height);
        try { run(script, id, game().player, extra); }
        finally { draw.close(); }
    }

    @Nullable public static String run(@Nullable ScriptRef script, String id, @Nullable EntityPlayer player, Map<String, Object> extra) {
        if (script == null) { return null; }
        Minecraft game = game();
        if (!game.isCallingFromMinecraftThread()) {
            ContentLog.LOGGER.errorOnce("Client script {} was called off the client thread, so it did not run", id);
            return null;
        }
        ScriptHost.CLIENT.prepare();
        return ScriptHost.CLIENT.run(script, bindings(player, extra), true, id);
    }

    public static boolean allows(ScriptRef script, String entry, EntityPlayer player) {
        ScriptHost.CLIENT.prepare();
        Object result = ScriptHost.CLIENT.result(script, bindings(player, Collections.emptyMap()), FAILED);
        if (result == FAILED) {
            ScriptEngine.logHeldBack(script, entry);
            return false;
        }
        return Context.toBoolean(result);
    }

    private static Map<String, Object> bindings(@Nullable EntityPlayer player, Map<String, Object> extra) {
        Map<String, Object> bindings = new HashMap<>(extra);
        ClientPlayerView view = player == null ? null : new ClientPlayerView(player);
        bindings.put(RDPL, new ClientRdplApi(game(), view));
        bindings.put(PLAYER, view);
        return bindings;
    }

    private static Minecraft game() { return Minecraft.getMinecraft(); }
}
