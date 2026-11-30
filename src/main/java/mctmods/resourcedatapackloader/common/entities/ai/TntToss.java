package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.phys.Vec3;

final class TntToss {
    private TntToss() {}

    static void prime(LivingEntity mob, double x, double y, double z, int fuse, Vec3 push) {
        PrimedTnt primed = new PrimedTnt(mob.level(), x, y, z, mob);
        primed.setFuse(fuse);
        primed.setDeltaMovement(push);
        mob.level().addFreshEntity(primed);
    }
}
