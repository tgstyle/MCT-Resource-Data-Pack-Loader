package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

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
        SoundEvent event = ContentSounds.find(name);
        if (event == null) { ContentLog.LOGGER.error("Entity type {} names sound {}, which nothing registers", owner, name); }
        CACHE.put(name, event);
        return event;
    }

    @Nullable private static SoundEvent own(Entity entity, int slot) {
        EntityVariantDef def = ContentEntities.def(entity);
        if (def == null || def.type() == null) { return null; }
        String name = name(def.type(), slot);
        return name.isEmpty() ? null : find(name, def.key());
    }

    private static String name(EntityTypeDef type, int slot) {
        return switch (slot) {
            case STEP -> type.stepSound;
            case SWIM -> type.swimSound;
            case SPLASH -> type.splashSound;
            case FALL -> type.fallSound;
            default -> type.bigFallSound;
        };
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

    public static LivingEntity.Fallsounds fall(Entity entity, LivingEntity.Fallsounds vanilla) {
        SoundEvent small = own(entity, FALL);
        SoundEvent big = own(entity, BIG_FALL);
        if (big == null) { big = small; }
        if (small == null && big == null) { return vanilla; }
        return new LivingEntity.Fallsounds(small == null ? vanilla.small() : small, big);
    }
}
