package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ai.DigGoal;
import mctmods.resourcedatapackloader.common.entities.ai.RankBreakDoorGoal;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public final class MobAbilities {
    private MobAbilities() {}

    public static void dig(PathfinderMob mob, boolean sightlessPlayer) { dig(mob, sightlessPlayer, DigRules.ANY); }

    public static void dig(PathfinderMob mob, boolean sightlessPlayer, DigRules rules) {
        mob.goalSelector.addGoal(1, new DigGoal(mob, rules));
        if (sightlessPlayer) { mob.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(mob, Player.class, false)); }
    }

    @Nullable public static Goal breakDoor(Mob mob) {
        if (!mob.getNavigation().canNavigateGround()) {
            if (ContentLog.LOGGER.debugEnabled()) { ContentLog.LOGGER.debug("{} has no ground navigation, skipping breakDoor", BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType())); }
            return null;
        }
        return new RankBreakDoorGoal(mob);
    }

    public static void armPick(Mob mob, String digItem, float dropChance, String owner, boolean offhand) {
        EquipmentSlot slot = offhand ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND;
        if (mob.getItemBySlot(slot).isEmpty() && !digItem.isEmpty()) { MobGear.fixed(mob, Map.of(slot.getName(), digItem), dropChance, owner); }
    }
}
