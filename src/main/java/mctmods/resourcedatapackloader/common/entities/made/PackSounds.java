package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class PackSounds {
    public static final int STEP = 0;
    public static final int SWIM = 1;
    public static final int SPLASH = 2;
    public static final int FALL = 3;
    public static final int BIG_FALL = 4;
    private static final Map<String, SoundEvent> CACHE = Collections.synchronizedMap(new HashMap<>());

    private PackSounds() {}

    @Nullable public static SoundEvent find(String name, Object owner) {
        if (CACHE.containsKey(name)) { return CACHE.get(name); }
        SoundEvent event = Registries.find(ForgeRegistries.SOUND_EVENTS, name);
        if (event == null) { ContentLog.LOGGER.error("Entity type {} names sound {}, which nothing registers", owner, name); }
        CACHE.put(name, event);
        return event;
    }

    @Nullable private static SoundEvent own(Entity entity, int slot) {
        EntityVariantDef def = ContentEntities.BY_CLASS.get(entity.getClass());
        if (def == null || def.type == null) { return null; }
        String name = name(def.type, slot);
        return name.isEmpty() ? null : find(name, def.registryName);
    }

    private static String name(EntityTypeDef type, int slot) {
        switch (slot) {
            case STEP: return type.stepSound;
            case SWIM: return type.swimSound;
            case SPLASH: return type.splashSound;
            case FALL: return type.fallSound;
            default: return type.bigFallSound;
        }
    }

    public static SoundEvent of(Entity entity, int slot, SoundEvent vanilla) {
        SoundEvent own = own(entity, slot);
        return own == null ? vanilla : own;
    }

    public static void step(Entity entity, Runnable vanilla) {
        SoundEvent own = own(entity, STEP);
        if (own == null) { vanilla.run(); return; }
        entity.playSound(own, 0.15F, 1.0F);
    }

    public static SoundEvent fall(Entity entity, int height, SoundEvent vanilla) {
        SoundEvent own = height > 4 ? own(entity, BIG_FALL) : null;
        if (own == null) { own = own(entity, FALL); }
        return own == null ? vanilla : own;
    }
}
