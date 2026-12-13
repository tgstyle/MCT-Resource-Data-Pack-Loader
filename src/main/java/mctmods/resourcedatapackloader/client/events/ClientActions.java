package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.gui.hud.PackHud;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public final class ClientActions {
    private static final Set<String> TOLD = new HashSet<>();

    private ClientActions() {}

    public static void run(ClientEventDef def) {
        for (String id : def.show) { PackHud.show(id); }
        for (String id : def.hide) { PackHud.hide(id); }
        if (!def.sound.isEmpty()) { play("Client event " + def.id, def.sound, def.volume, def.pitch); }
    }

    public static void play(String owner, String name, float volume, float pitch) {
        ResourceLocation id = ResourceLocation.tryParse(name);
        SoundEvent sound = id == null ? null : BuiltInRegistries.SOUND_EVENT.getOptional(id).orElse(null);
        if (sound == null) {
            ContentLog.LOGGER.errorOnce(TOLD, owner, "{} plays the sound '{}', which is not registered, so it plays nothing", owner, name);
            return;
        }
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch, volume));
    }
}
