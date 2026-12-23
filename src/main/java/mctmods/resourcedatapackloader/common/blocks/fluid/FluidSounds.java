package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

final class FluidSounds {
    private final FluidDef def;
    @Nullable private SoundEvent fill;
    @Nullable private SoundEvent empty;
    private boolean fillLooked;
    private boolean emptyLooked;

    FluidSounds(FluidDef def) { this.def = def; }

    @Nullable SoundEvent fill() {
        if (!fillLooked) {
            fillLooked = true;
            fill = find(def.fillSound());
        }
        return fill;
    }

    @Nullable SoundEvent empty() {
        if (!emptyLooked) {
            emptyLooked = true;
            empty = find(def.emptySound());
        }
        return empty;
    }

    @Nullable private SoundEvent find(String name) {
        if (name.isEmpty()) { return null; }
        ResourceLocation id = ResourceLocation.tryParse(name);
        SoundEvent found = id == null ? null : Registered.find(BuiltInRegistries.SOUND_EVENT, id);
        if (found == null) { ContentLog.LOGGER.error("Fluid {} names sound {}, which does not exist, using the default bucket sound", def.name(), name); }
        return found;
    }
}
