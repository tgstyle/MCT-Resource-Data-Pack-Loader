package mctmods.resourcedatapackloader.client.keybinds;

import mctmods.resourcedatapackloader.client.events.ClientWhen;
import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.keybinds.KeybindDef;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT) public final class ClientKeybinds {
    private static final Map<String, KeyBinding> BOUND = new LinkedHashMap<>();
    private static final Map<String, Long> SENT = new HashMap<>();
    private static final Set<String> REMOVED = new HashSet<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static long ticks;

    private ClientKeybinds() {}

    public static void sync() {
        List<KeyBinding> added = new ArrayList<>();
        Set<String> live = new HashSet<>();
        boolean swapped = false;
        for (KeybindDef def : Keybinds.all()) {
            live.add(def.id);
            REMOVED.remove(def.id);
            KeyBinding old = BOUND.get(def.id);
            int code = KeyNames.code(def.key);
            if (code == Keyboard.KEY_NONE) {
                if (old == null) { ContentLog.LOGGER.error("Keybind {} has the key '{}', which is not a keyboard key this version knows, so it is not registered", def.id, def.key); }
                continue;
            }
            if (old != null && old.getKeyDescription().equals(def.name) && old.getKeyCodeDefault() == code && old.getKeyCategory().equals(def.category)) { continue; }
            KeyBinding binding = new KeyBinding(def.name, code, def.category);
            if (old != null && old.getKeyDescription().equals(def.name)) {
                if (!old.isSetToDefaultValue()) { binding.setKeyModifierAndCode(old.getKeyModifier(), old.getKeyCode()); }
                swap(old, binding);
                swapped = true;
            }
            else {
                if (old != null) { ContentLog.LOGGER.warn("Keybind {} changed its name, so the key bound as '{}' stays listed until the game restarts and does nothing", def.id, old.getKeyDescription()); }
                ClientRegistry.registerKeyBinding(binding);
                added.add(binding);
            }
            BOUND.put(def.id, binding);
        }
        for (String id : BOUND.keySet()) {
            if (!live.contains(id) && REMOVED.add(id)) { ContentLog.LOGGER.warn("Keybind {} is no longer in the packs; a key binding cannot be unregistered, so it stays listed until the game restarts and does nothing", id); }
        }
        if (!added.isEmpty()) { saved(added); }
        else if (swapped) { KeyBinding.resetKeyBindingArrayAndHash(); }
    }

    private static void swap(KeyBinding old, KeyBinding binding) {
        KeyBinding[] all = Minecraft.getMinecraft().gameSettings.keyBindings;
        for (int i = 0; i < all.length; i++) {
            if (all[i] == old) { all[i] = binding; }
        }
        String category = old.getKeyCategory();
        for (KeyBinding each : all) {
            if (each.getKeyCategory().equals(category)) { return; }
        }
        KeyBinding.getKeybinds().remove(category);
    }

    private static void saved(List<KeyBinding> added) {
        File options = new File(Minecraft.getMinecraft().gameDir, "options.txt");
        if (!options.isFile()) { return; }
        try {
            for (String line : Files.readAllLines(options.toPath(), StandardCharsets.UTF_8)) {
                for (KeyBinding binding : added) {
                    String prefix = "key_" + binding.getKeyDescription() + ":";
                    if (!line.startsWith(prefix)) { continue; }
                    String[] parts = line.substring(prefix.length()).split(":");
                    binding.setKeyModifierAndCode(parts.length > 1 ? KeyModifier.valueFromString(parts[1]) : KeyModifier.NONE, Integer.parseInt(parts[0]));
                }
            }
        }
        catch (IOException | NumberFormatException ex) { ContentLog.LOGGER.error("Could not read the saved keys of the new keybinds from {}", options, ex); }
        KeyBinding.resetKeyBindingArrayAndHash();
    }

    @SubscribeEvent public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        if (GENERATION.stale()) { sync(); }
        ticks++;
        Minecraft game = Minecraft.getMinecraft();
        if (game.player == null || game.currentScreen != null) { return; }
        for (Map.Entry<String, KeyBinding> each : BOUND.entrySet()) {
            while (each.getValue().isPressed()) { send(each.getKey()); }
        }
    }

    private static boolean allowed(KeybindDef def) {
        CardWhen when = def.when;
        if (when == null) { return true; }
        EntityPlayer player = Minecraft.getMinecraft().player;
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
