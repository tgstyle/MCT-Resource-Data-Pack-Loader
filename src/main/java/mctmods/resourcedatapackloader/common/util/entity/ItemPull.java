package mctmods.resourcedatapackloader.common.util.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;

public final class ItemPull {
    private static final double STOP = 0.5D;
    private static final double MOST_SPEED = 0.4D;

    private ItemPull() {}

    public static void pull(EntityLivingBase holder, double radius, double pull) {
        if (pull <= 0.0D || radius <= 0.0D) { return; }
        double x = holder.posX;
        double y = holder.posY + holder.height / 2.0D;
        double z = holder.posZ;
        AxisAlignedBB box = holder.getEntityBoundingBox().grow(radius);
        for (EntityItem item : holder.world.getEntitiesWithinAABB(EntityItem.class, box, ItemPull::free)) {
            double dx = x - item.posX;
            double dy = y - item.posY;
            double dz = z - item.posZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > radius || distance < STOP) { continue; }
            item.motionX += dx / distance * pull;
            item.motionY += dy / distance * pull;
            item.motionZ += dz / distance * pull;
            double speed = Math.sqrt(item.motionX * item.motionX + item.motionY * item.motionY + item.motionZ * item.motionZ);
            if (speed > MOST_SPEED) {
                double scale = MOST_SPEED / speed;
                item.motionX *= scale;
                item.motionY *= scale;
                item.motionZ *= scale;
            }
            item.velocityChanged = true;
        }
    }

    private static boolean free(EntityItem item) { return !item.isDead && !item.cannotPickup(); }
}
