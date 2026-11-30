package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.common.entities.behavior.MobGear;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.neoforged.neoforge.event.EventHooks;

public final class EntitySwap {
    private static final ThreadLocal<Boolean> SWAPPING = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private EntitySwap() {}

    public static boolean active() { return SWAPPING.get() == Boolean.TRUE; }

    public static boolean place(ServerLevel level, EntityType<?> wanted, Entity at, boolean needsRoom, @Nullable Map<String, String> gear) {
        SWAPPING.set(Boolean.TRUE);
        try {
            Entity becomes = wanted.create(level, EntitySpawnReason.EVENT);
            if (becomes == null) { return false; }
            becomes.snapTo(at.getX(), at.getY(), at.getZ(), at.getYRot(), at.getXRot());
            if (needsRoom && !level.noCollision(becomes)) { return false; }
            if (becomes instanceof Mob mob) {
                EventHooks.finalizeMobSpawn(mob, level, level.getCurrentDifficultyAt(becomes.blockPosition()), EntitySpawnReason.EVENT, null);
                if (gear != null) { MobGear.replace(mob, gear, "A spawn swap to " + EntityType.getKey(wanted)); }
            }
            return level.addFreshEntity(becomes);
        }
        finally { SWAPPING.set(Boolean.FALSE); }
    }
}
