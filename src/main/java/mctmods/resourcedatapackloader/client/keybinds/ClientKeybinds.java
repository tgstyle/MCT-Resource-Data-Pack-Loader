package mctmods.resourcedatapackloader.client.keybinds;

import mctmods.resourcedatapackloader.client.events.ClientWhen;
import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.keybinds.KeybindDef;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.pack.loading.PackFinder;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;

public final class ClientKeybinds {
    private static final Map<String, KeyMapping> BOUND = new LinkedHashMap<>();
    private static final Map<String, Long> SENT = new HashMap<>();
    private static final Set<String> REMOVED = new HashSet<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static long ticks;

    private ClientKeybinds() {}

    public static void onRegister(RegisterKeyMappingsEvent event) {
        PackFinder.ensureScanned();
        GENERATION.stale();
        for (KeybindDef def : Keybinds.all()) {
            try {
                KeyMapping mapping = mapping(def, InputConstants.getKey(def.key));
                event.register(mapping);
                BOUND.put(def.id, mapping);
            }
            catch (IllegalArgumentException ex) { ContentLog.LOGGER.error("Keybind {} has the key '{}', which this version does not know, so it is not registered", def.id, def.key); }
        }
    }

    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        if (GENERATION.stale()) { sync(); }
        ticks++;
        Minecraft game = Minecraft.getInstance();
        if (game.player == null || game.screen != null) { return; }
        for (Map.Entry<String, KeyMapping> each : BOUND.entrySet()) {
            while (each.getValue().consumeClick()) { send(each.getKey()); }
        }
    }

    private static KeyMapping mapping(KeybindDef def, InputConstants.Key key) { return new KeyMapping(def.name, KeyConflictContext.IN_GAME, key, def.category); }

    private static void sync() {
        Set<String> live = new HashSet<>();
        boolean swapped = false;
        for (KeybindDef def : Keybinds.all()) {
            live.add(def.id);
            REMOVED.remove(def.id);
            KeyMapping old = BOUND.get(def.id);
            if (old != null && !old.getName().equals(def.name)) {
                ContentLog.LOGGER.warn("Keybind {} changed its name, so the key bound as '{}' stays listed until the game restarts and does nothing", def.id, old.getName());
                BOUND.remove(def.id);
                old = null;
            }
            if (old == null) {
                ContentLog.LOGGER.onceWarn("Keybind {} was added after the game started; restart the game to bind it", def.id);
                continue;
            }
            InputConstants.Key key;
            try { key = InputConstants.getKey(def.key); }
            catch (IllegalArgumentException ex) { continue; }
            if (old.getDefaultKey().equals(key) && old.getCategory().equals(def.category)) { continue; }
            KeyMapping mapping = mapping(def, key);
            if (!old.isDefault()) { mapping.setKeyModifierAndCode(old.getKeyModifier(), old.getKey()); }
            swap(old, mapping);
            BOUND.put(def.id, mapping);
            swapped = true;
        }
        for (String id : BOUND.keySet()) {
            if (!live.contains(id) && REMOVED.add(id)) { ContentLog.LOGGER.warn("Keybind {} is no longer in the packs; a key binding cannot be unregistered, so it stays listed until the game restarts and does nothing", id); }
        }
        if (swapped) {
            KeyMapping.resetMapping();
            Minecraft.getInstance().options.save();
        }
    }

    private static void swap(KeyMapping old, KeyMapping mapping) {
        KeyMapping[] all = Minecraft.getInstance().options.keyMappings;
        for (int i = 0; i < all.length; i++) {
            if (all[i] == old) { all[i] = mapping; }
        }
    }

    private static boolean allowed(KeybindDef def) {
        CardWhen when = def.when;
        if (when == null) { return true; }
        Player player = Minecraft.getInstance().player;
        if (player == null || !ClientWhen.met(when, player)) { return false; }
        return when.script == null || ClientScripts.allows(when.script, def.id, player);
    }

    private static void send(String id) {
        KeybindDef def = Keybinds.find(id);
        Long last = SENT.get(id);
        if (def == null || last != null && ticks - last < def.cooldown || !allowed(def)) { return; }
        SENT.put(id, ticks);
        RDPLNetwork.pressKey(id);
        ClientScriptEvents.onKey(id);
    }
}
