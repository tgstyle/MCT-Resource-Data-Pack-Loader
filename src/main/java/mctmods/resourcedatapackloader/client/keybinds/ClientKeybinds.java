package mctmods.resourcedatapackloader.client.keybinds;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.events.ClientWhen;
import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.PouchKey;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.keybinds.KeybindDef;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.pack.loading.PackFinder;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

public final class ClientKeybinds {
    private static final String MAIN = "main";
    private static final Map<String, KeyMapping> BOUND = new LinkedHashMap<>();
    private static final Map<String, Long> SENT = new HashMap<>();
    private static final Map<Identifier, KeyMapping.Category> CATEGORIES = new HashMap<>();
    private static final Set<String> REMOVED = new HashSet<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static long ticks;

    private ClientKeybinds() {}

    public static void onRegister(RegisterKeyMappingsEvent event) {
        PackFinder.ensureScanned();
        GENERATION.stale();
        CATEGORIES.clear();
        for (KeybindDef def : Keybinds.all()) {
            try {
                KeyMapping mapping = mapping(def, InputConstants.getKey(def.key), categoryOf(def.category, id -> {
                    KeyMapping.Category made = new KeyMapping.Category(id);
                    event.registerCategory(made);
                    return made;
                }));
                event.register(mapping);
                BOUND.put(def.id, mapping);
            }
            catch (IllegalArgumentException ex) { ContentLog.LOGGER.error("Keybind {} has the key '{}', which this version does not know, so it is not registered", def.id, def.key); }
        }
    }

    private static KeyMapping.Category categoryOf(String text, Function<Identifier, KeyMapping.Category> make) {
        String path = Keybinds.categoryPath(text);
        if (MAIN.equals(path) && !ContentCurios.missing()) { return PouchKey.CATEGORY; }
        return CATEGORIES.computeIfAbsent(ResourceDataPackLoader.id(path), make);
    }

    private static KeyMapping mapping(KeybindDef def, InputConstants.Key key, KeyMapping.Category category) { return new KeyMapping(def.name, KeyConflictContext.IN_GAME, key, category); }

    public static void onTick(ClientTickEvent.Post ignoredEvent) {
        if (GENERATION.stale()) { sync(); }
        ticks++;
        Minecraft game = Minecraft.getInstance();
        if (game.player == null || ClientCompat.screen(game) != null) { return; }
        for (Map.Entry<String, KeyMapping> each : BOUND.entrySet()) {
            while (each.getValue().consumeClick()) { send(each.getKey()); }
        }
    }

    private static void sync() {
        Set<String> live = new HashSet<>();
        boolean swapped = false;
        int known = CATEGORIES.size();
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
            KeyMapping.Category category = categoryOf(def.category, KeyMapping.Category::register);
            if (old.getDefaultKey().equals(key) && old.getCategory().equals(category)) { continue; }
            KeyMapping mapping = mapping(def, key, category);
            if (!old.isDefault()) { mapping.setKeyModifierAndCode(old.getKeyModifier(), old.getKey()); }
            swap(old, mapping);
            BOUND.put(def.id, mapping);
            swapped = true;
        }
        for (String id : BOUND.keySet()) {
            if (!live.contains(id) && REMOVED.add(id)) { ContentLog.LOGGER.warn("Keybind {} is no longer in the packs; a key binding cannot be unregistered, so it stays listed until the game restarts and does nothing", id); }
        }
        if (swapped) { KeyMapping.resetMapping(); }
        if (CATEGORIES.size() > known) {
            Keybinds.generateLang();
            Minecraft game = Minecraft.getInstance();
            game.getLanguageManager().onResourceManagerReload(game.getResourceManager());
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
        ClientScriptEvents.onKey(id);
        RDPLNetwork.pressKey(id);
    }
}
