package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.keybinds.KeyNames;
import mctmods.resourcedatapackloader.client.util.ClientFacts;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.ScriptTime;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptHost;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptProxies;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.toasts.SystemToast;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT) public final class ClientRdplApi {
    private final Minecraft game;
    @Nullable public final ClientPlayerView player;
    @Nullable public final ClientLevelView level;

    ClientRdplApi(Minecraft game, @Nullable ClientPlayerView player) {
        this.game = game;
        this.player = player;
        this.level = game.world == null ? null : new ClientLevelView(game.world);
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
        int code = KeyNames.code(key);
        return code != Keyboard.KEY_NONE && Keyboard.isKeyDown(code);
    }

    public void actionbar(String text) { game.ingameGUI.setOverlayMessage(text, false); }

    public void chat(String text) { game.ingameGUI.getChatGUI().printChatMessage(new TextComponentString(text)); }

    public void toast(String title, String text) { SystemToast.addOrUpdate(game.getToastGui(), SystemToast.Type.TUTORIAL_HINT, new TextComponentString(title), new TextComponentString(text)); }

    public void sound(String id) { ClientActions.play("Script " + ScriptHost.CLIENT.current(), id, 1.0F, 1.0F); }

    public void send(String name, @Nullable Object values) { ClientSend.send(name, values); }

    public void schedule(Object delay, Function fn) { ClientScheduler.schedule(ScriptTime.ticks(delay), fn); }

    public Object implement(String interfaceName, Scriptable methods) { return ScriptProxies.create(interfaceName, methods, ScriptHost.CLIENT.current(), ScriptHost.CLIENT, game::isCallingFromMinecraftThread, "client"); }
}
