package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.ClientFacts;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.LineClientCompat;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.ScriptTime;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptHost;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptProxies;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import com.mojang.blaze3d.platform.InputConstants;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class ClientRdplApi {
    private static final String KEY_PREFIX = "key.keyboard.";
    private final Minecraft game;
    @Nullable public final ClientPlayerView player;
    @Nullable public final ClientLevelView level;

    ClientRdplApi(Minecraft game, @Nullable ClientPlayerView player) {
        this.game = game;
        this.player = player;
        this.level = game.level == null ? null : new ClientLevelView(game.level);
    }

    @Nullable public Object synced(String name) {
        SyncValue found = DataReader.client().get(name);
        return found == null ? null : found.raw();
    }

    public boolean stage(String tag) { return ClientStages.has(tag); }

    public String season() { return ClientFacts.season(); }

    public double weight() { return ClientFacts.weight(); }

    public ScriptMemory memory() { return ClientScripts.memory(); }

    public boolean keyDown(String key) {
        if (!key.startsWith(KEY_PREFIX)) { return false; }
        try { return LineClientCompat.keyDown(InputConstants.getKey(key).getValue()); }
        catch (IllegalArgumentException e) { return false; }
    }

    public void actionbar(String text) { if (game.player != null) { game.player.sendOverlayMessage(Component.literal(text)); } }

    public void chat(String text) { if (game.player != null) { game.player.sendSystemMessage(Component.literal(text)); } }

    public void toast(String title, String text) { ClientCompat.toast(game, Component.literal(title), Component.literal(text)); }

    public void sound(String id) { ClientActions.play("Script " + ScriptHost.CLIENT.current(), id, 1.0F, 1.0F); }

    public void send(String name, @Nullable Object values) { ClientSend.send(name, values); }

    public void schedule(Object delay, Function fn) { ClientScheduler.schedule(ScriptTime.ticks(delay), fn); }

    public Object implement(String interfaceName, Scriptable methods) { return ScriptProxies.create(interfaceName, methods, ScriptHost.CLIENT.current(), ScriptHost.CLIENT, game::isSameThread, "client"); }
}
