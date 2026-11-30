package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.core.util.LineCompat;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;

public final class ItemPull {
    private static final double STOP = 0.5D;
    private static final double MOST_SPEED = 0.4D;

    private ItemPull() {}

    public static void pull(LivingEntity holder, double radius, double pull) {
        if (pull <= 0.0D || radius <= 0.0D) { return; }
        Vec3 center = holder.position().add(0.0D, holder.getBbHeight() / 2.0D, 0.0D);
        for (ItemEntity item : holder.level().getEntitiesOfClass(ItemEntity.class, holder.getBoundingBox().inflate(radius), ItemPull::free)) {
            Vec3 toward = center.subtract(item.position());
            double distance = toward.length();
            if (distance > radius || distance < STOP) { continue; }
            Vec3 moved = item.getDeltaMovement().add(toward.scale(pull / distance));
            double speed = moved.length();
            item.setDeltaMovement(speed > MOST_SPEED ? moved.scale(MOST_SPEED / speed) : moved);
            LineCompat.markVelocity(item);
        }
    }

    private static boolean free(ItemEntity item) { return item.isAlive() && !item.hasPickUpDelay(); }
}
