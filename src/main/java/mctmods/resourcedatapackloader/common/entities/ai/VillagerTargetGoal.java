package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.passive.EntityVillager;

public final class VillagerTargetGoal extends EntityAINearestAttackableTarget<EntityVillager> {
    public VillagerTargetGoal(EntityCreature mob, boolean sight) { super(mob, EntityVillager.class, sight); }
}
