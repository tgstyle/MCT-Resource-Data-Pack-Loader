package mctmods.resourcedatapackloader.common.util.world;

import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

public final class WorldFx {
    private WorldFx() {}

    public static void play(Level level, double x, double y, double z, String sound, SoundSource category) {
        SoundEvent event = sound.isEmpty() ? null : Registered.find(BuiltInRegistries.SOUND_EVENT, ResourceLocation.tryParse(sound));
        if (event != null) { level.playSound(null, x, y, z, event, category, 1.0F, 1.0F); }
    }

    public static void particles(ServerLevel level, double x, double y, double z, ParticleOptions type, int count, double spreadXZ, double spreadY) { level.sendParticles(type, x, y, z, count, spreadXZ, spreadY, spreadXZ, 0.0D); }
}
