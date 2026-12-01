package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ai.ItemUseGoal;
import mctmods.resourcedatapackloader.common.entities.ai.UseKind;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankUseDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

final class RankBehavior {
    private static final String HOSTILE = "rdplRankHostile";
    private static final int USE_PRIORITY = 4;
    private static final int HOSTILE_PRIORITY = 3;

    private RankBehavior() {}

    static boolean unusable(RankDef def) {
        boolean bad = false;
        for (RankUseDef use : def.behavior().uses()) {
            String value = use.item() == null ? "" : use.item();
            int brace = value.indexOf('{');
            Item item = ContentStacks.find(def.key(), brace < 0 ? value : value.substring(0, brace).trim());
            if (item == null) { bad = true; }
            else if (UseKind.of(item) == null) {
                ContentLog.LOGGER.error("Rank {} lists use item '{}', which is no splash or lingering potion, TNT, ender pearl, lava bucket, snowball, bow, flint and steel or enchanted book, ignoring the rank", def.key(), use.item());
                bad = true;
            }
        }
        return bad;
    }

    static void roll(Mob mob, RankDef def) {
        float chance = def.behavior().hostileChance();
        if (chance > 0.0F && mob.getRandom().nextFloat() < chance) { mob.getPersistentData().putBoolean(HOSTILE, true); }
    }

    static void arm(Mob mob, RankDef def) {
        if (def.behavior() == RankBehaviorDef.NONE) { return; }
        if (mob.getPersistentData().getBooleanOr(HOSTILE, false) && mob instanceof PathfinderMob creature) {
            mob.targetSelector.addGoal(HOSTILE_PRIORITY, new NearestAttackableTargetGoal<>(creature, Player.class, true));
            if (def.behavior().hostileVillagers()) { mob.targetSelector.addGoal(HOSTILE_PRIORITY, new NearestAttackableTargetGoal<>(creature, Villager.class, true)); }
        }
        if (!def.behavior().uses().isEmpty()) { mob.goalSelector.addGoal(USE_PRIORITY, new ItemUseGoal(mob, def.behavior().uses())); }
        ContentTasks.apply(mob, "Rank " + def.key(), def.behavior().tasks());
    }

    static void give(Mob mob, RankDef def) {
        RankUseDef use = WeightedPicks.pick(def.behavior().uses(), RankUseDef::weight, mob.getRandom());
        if (use == null) { return; }
        ItemStack parsed = ContentStacks.parse(def.key(), use.item(), use.count());
        if (parsed.isEmpty()) { return; }
        ItemStack stack = use.tag() != null ? ContentStacks.tagged(parsed, use.tag().copy()) : parsed;
        EquipmentSlot slot = stack.getItem() instanceof BowItem && mob.getMainHandItem().isEmpty() ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
        MobGear.place(mob, slot, stack, def.dropChance());
    }
}
