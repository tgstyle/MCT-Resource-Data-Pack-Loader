package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.npc.villager.Villager;

public final class VillagerTargetGoal extends NearestAttackableTargetGoal<Villager> {
    public VillagerTargetGoal(PathfinderMob mob, boolean sight) { super(mob, Villager.class, sight); }
}
