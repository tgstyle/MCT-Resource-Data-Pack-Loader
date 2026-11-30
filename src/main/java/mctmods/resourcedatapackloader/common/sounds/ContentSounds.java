package mctmods.resourcedatapackloader.common.sounds;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentSounds {
    private static final Set<ResourceLocation> NAMES = new LinkedHashSet<>();
    private static final Map<ResourceLocation, SoundEvent> MADE = new HashMap<>();
    private static boolean loaded;

    private ContentSounds() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (!Config.loads(Config.content.sounds)) { return; }
        PackManager.get().forEach(PackManager.SOUNDS, PackManager.JSON, (namespace, path, contents) ->
                NAMES.add(new ResourceLocation(namespace, path)));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        load();
        int count = 0;
        for (ResourceLocation name : NAMES) {
            if (ForgeRegistries.SOUND_EVENTS.containsKey(name)) {
                ContentLog.LOGGER.warn("A sound named {} is already registered, skipping the pack entry", name);
                continue;
            }
            Registries.register(event.getRegistry(), name.getNamespace(), () -> made(name));
            count++;
        }
        if (count > 0) { Summary.info("sounds", "Registered " + count + " sound event(s) from packs"); }
    }

    @Nullable public static SoundEvent requested(ResourceLocation name) {
        load();
        return NAMES.contains(name) && !ForgeRegistries.SOUND_EVENTS.containsKey(name) ? made(name) : null;
    }

    private static SoundEvent made(ResourceLocation name) {
        return MADE.computeIfAbsent(name, held -> {
            SoundEvent sound = new SoundEvent(held);
            sound.setRegistryName(held);
            return sound;
        });
    }
}
