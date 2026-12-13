package mctmods.resourcedatapackloader.client.keybinds;

import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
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
    private static final PackGeneration GENERATION = new PackGeneration();
    private static long ticks;

    private ClientKeybinds() {}

    public static void sync() {
        List<KeyBinding> added = new ArrayList<>();
        for (KeybindDef def : Keybinds.all()) {
            if (BOUND.containsKey(def.id)) { continue; }
            int code = KeyNames.code(def.key);
            if (code == Keyboard.KEY_NONE) {
                ContentLog.LOGGER.error("Keybind {} has the key '{}', which is not a keyboard key this version knows, so it is not registered", def.id, def.key);
                continue;
            }
            KeyBinding binding = new KeyBinding(def.name, code, def.category);
            ClientRegistry.registerKeyBinding(binding);
            BOUND.put(def.id, binding);
            added.add(binding);
        }
        if (!added.isEmpty()) { saved(added); }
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

    private static void send(String id) {
        KeybindDef def = Keybinds.find(id);
        Long last = SENT.get(id);
        if (def == null || last != null && ticks - last < def.cooldown) { return; }
        SENT.put(id, ticks);
        ClientScriptEvents.onKey(id);
        RDPLNetwork.pressKey(id);
    }
}
