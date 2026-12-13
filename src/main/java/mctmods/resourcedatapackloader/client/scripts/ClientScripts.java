package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptHost;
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

    private static void reload() {
        clearSession();
        if (!ClientEventRunner.started()) { return; }
        Path root = PackManager.get().getRoot();
        if (root != null) { PackManager.get().scan(root); }
        ScriptHost.CLIENT.reload();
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

    @Nullable private static String run(@Nullable ScriptRef script, String id, @Nullable EntityPlayer player, Map<String, Object> extra) {
        if (script == null) { return null; }
        Minecraft game = game();
        if (!game.isCallingFromMinecraftThread()) {
            ContentLog.LOGGER.errorOnce("Client script {} was called off the client thread, so it did not run", id);
            return null;
        }
        ScriptHost.CLIENT.prepare();
        Map<String, Object> bindings = new HashMap<>(extra);
        ClientPlayerView view = player == null ? null : new ClientPlayerView(player);
        bindings.put(RDPL, new ClientRdplApi(game, view));
        bindings.put(PLAYER, view);
        return ScriptHost.CLIENT.run(script, bindings, true, id);
    }

    private static Minecraft game() { return Minecraft.getMinecraft(); }
}
