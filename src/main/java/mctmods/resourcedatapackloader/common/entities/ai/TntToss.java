package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.util.math.Vec3d;

final class TntToss {
    private TntToss() {}

    static void prime(EntityLivingBase mob, double x, double y, double z, int fuse, Vec3d push) {
        EntityTNTPrimed primed = new EntityTNTPrimed(mob.world, x, y, z, mob);
        primed.setFuse(fuse);
        primed.motionX = push.x;
        primed.motionY = push.y;
        primed.motionZ = push.z;
        mob.world.spawnEntity(primed);
    }
}
