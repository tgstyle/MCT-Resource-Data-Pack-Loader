package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.util.IdNames;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public final class ClientScriptEvents {
    private ClientScriptEvents() {}

    public static void onTooltip(ItemTooltipEvent event) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.TOOLTIP);
        Player player = event.getEntity();
        if (defs.isEmpty() || player == null) { return; }
        ItemStack stack = event.getItemStack();
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("item", stack.copy());
        bindings.put("lines", new TooltipLines(event.getToolTip()));
        bindings.put("advanced", event.getFlags().isAdvanced());
        for (ClientEventDef def : defs) {
            if (def.script != null && ClientEventRunner.passes(def, player, player.blockPosition(), null, stack)) { ClientScripts.run(def, player, bindings); }
        }
    }

    public static void onOpen(ScreenEvent.Opening event) {
        Screen screen = event.getNewScreen();
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.SCREEN_OPEN);
        if (screen == null || defs.isEmpty()) { return; }
        Player player = Minecraft.getInstance().player;
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("screen", screen.getClass().getSimpleName());
        bindings.put("title", screen.getTitle().getString());
        for (ClientEventDef def : defs) {
            if (!ready(def, player)) { continue; }
            if (ScriptEngine.CANCEL.equals(ClientScripts.run(def, player, bindings))) {
                event.setCanceled(true);
                return;
            }
            ClientActions.run(def);
        }
    }

    public static void onKey(String id) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.KEY_PRESS);
        if (defs.isEmpty()) { return; }
        Player player = Minecraft.getInstance().player;
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("key", id);
        for (ClientEventDef def : defs) {
            if ((def.key.equals(id) || def.key.equals(IdNames.path(id))) && ready(def, player) && !ScriptEngine.CANCEL.equals(ClientScripts.run(def, player, bindings))) { ClientActions.run(def); }
        }
    }

    private static boolean ready(ClientEventDef def, @Nullable Player player) { return player == null ? def.when == null : ClientEventRunner.passes(def, player, player.blockPosition(), null, player.getMainHandItem()); }
}
