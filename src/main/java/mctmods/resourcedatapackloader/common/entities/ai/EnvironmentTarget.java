package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.passive.EntityTameable;

public final class EnvironmentTarget<T extends EntityLivingBase> extends EntityAINearestAttackableTarget<T> {
    public EnvironmentTarget(EntityCreature creature, Class<T> sought) { super(creature, sought, true); }

    @Override public boolean shouldExecute() { return !(taskOwner instanceof EntityTameable && ((EntityTameable) taskOwner).isTamed()) && super.shouldExecute(); }
}
