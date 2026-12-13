package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.gui.hud.PackHud;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ClientActions {
    private static final Set<String> TOLD = new HashSet<>();

    private ClientActions() {}

    public static void run(ClientEventDef def) {
        for (String id : def.show) { PackHud.show(id); }
        for (String id : def.hide) { PackHud.hide(id); }
        if (!def.sound.isEmpty()) { play("Client event " + def.id, def.sound, def.volume, def.pitch); }
    }

    public static void play(String owner, String name, float volume, float pitch) {
        SoundEvent sound = Registered.find(ForgeRegistries.SOUND_EVENTS, ResourceLocation.tryParse(name));
        if (sound == null) {
            ContentLog.LOGGER.errorOnce(TOLD, owner, "{} plays the sound '{}', which is not registered, so it plays nothing", owner, name);
            return;
        }
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch, volume));
    }
}
