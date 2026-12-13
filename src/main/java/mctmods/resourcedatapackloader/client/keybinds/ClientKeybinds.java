package mctmods.resourcedatapackloader.client.keybinds;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.PouchKey;
import mctmods.resourcedatapackloader.common.keybinds.KeybindDef;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.pack.loading.PackFinder;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

public final class ClientKeybinds {
    private static final String MAIN = "main";
    private static final Map<String, KeyMapping> BOUND = new LinkedHashMap<>();
    private static final Map<String, Long> SENT = new HashMap<>();
    private static final Map<Identifier, KeyMapping.Category> CATEGORIES = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static long ticks;

    private ClientKeybinds() {}

    public static void onRegister(RegisterKeyMappingsEvent event) {
        PackFinder.ensureScanned();
        GENERATION.stale();
        CATEGORIES.clear();
        for (KeybindDef def : Keybinds.all()) {
            try {
                KeyMapping mapping = new KeyMapping(def.name, KeyConflictContext.IN_GAME, InputConstants.getKey(def.key), categoryOf(def.category, event));
                event.register(mapping);
                BOUND.put(def.id, mapping);
            }
            catch (IllegalArgumentException ex) { ContentLog.LOGGER.error("Keybind {} has the key '{}', which this version does not know, so it is not registered", def.id, def.key); }
        }
    }

    private static KeyMapping.Category categoryOf(String text, RegisterKeyMappingsEvent event) {
        String path = Keybinds.categoryPath(text);
        if (MAIN.equals(path) && !ContentCurios.missing()) { return PouchKey.CATEGORY; }
        return CATEGORIES.computeIfAbsent(ResourceDataPackLoader.id(path), key -> {
            KeyMapping.Category made = new KeyMapping.Category(key);
            event.registerCategory(made);
            return made;
        });
    }

    public static void onTick(ClientTickEvent.Post ignoredEvent) {
        if (GENERATION.stale()) { warnLate(); }
        ticks++;
        Minecraft game = Minecraft.getInstance();
        if (game.player == null || ClientCompat.screen(game) != null) { return; }
        for (Map.Entry<String, KeyMapping> each : BOUND.entrySet()) {
            while (each.getValue().consumeClick()) { send(each.getKey()); }
        }
    }

    private static void warnLate() {
        for (KeybindDef def : Keybinds.all()) {
            if (!BOUND.containsKey(def.id)) { ContentLog.LOGGER.onceWarn("Keybind {} was added after the game started; restart the game to bind it", def.id); }
        }
    }

    private static void send(String id) {
        KeybindDef def = Keybinds.find(id);
        Long last = SENT.get(id);
        if (def == null || last != null && ticks - last < def.cooldown) { return; }
        SENT.put(id, ticks);
        ClientScriptEvents.onKey(id);
        RDPLNetwork.pressKey(id);
    }
}
