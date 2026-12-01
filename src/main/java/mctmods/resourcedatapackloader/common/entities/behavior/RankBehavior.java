package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ai.ItemUseGoal;
import mctmods.resourcedatapackloader.common.entities.ai.UseKind;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankUseDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;

final class RankBehavior {
    private static final String HOSTILE = "rdplRankHostile";
    private static final int USE_PRIORITY = 4;
    private static final int HOSTILE_PRIORITY = 3;

    private RankBehavior() {}

    static boolean unusable(RankDef def) {
        boolean bad = false;
        for (RankUseDef use : def.behavior.uses) {
            ItemStack stack = ContentStacks.parse(def.key, use.item, 1);
            if (stack.isEmpty()) { bad = true; }
            else if (UseKind.of(stack) == null) {
                ContentLog.LOGGER.error("Rank {} lists use item '{}', which is no splash or lingering potion, TNT, ender pearl, lava bucket, snowball, bow, flint and steel or enchanted book, ignoring the rank", def.key, use.item);
                bad = true;
            }
        }
        return bad;
    }

    static void roll(EntityLiving mob, RankDef def) {
        float chance = def.behavior.hostileChance;
        if (chance > 0.0F && mob.world.rand.nextFloat() < chance) { mob.getEntityData().setBoolean(HOSTILE, true); }
    }

    static void arm(EntityLiving mob, RankDef def) {
        if (def.behavior == RankBehaviorDef.NONE) { return; }
        if (mob.getEntityData().getBoolean(HOSTILE) && mob instanceof EntityCreature) {
            MobAbilities.target((EntityCreature) mob, EntityPlayer.class, HOSTILE_PRIORITY, true);
            if (def.behavior.hostileVillagers) { MobAbilities.target((EntityCreature) mob, EntityVillager.class, HOSTILE_PRIORITY, true); }
        }
        if (!def.behavior.uses.isEmpty()) { mob.tasks.addTask(USE_PRIORITY, new ItemUseGoal(mob, def.behavior.uses)); }
        ContentTasks.apply(mob, "Rank " + def.key, def.behavior.tasks);
    }

    static void give(EntityLiving mob, RankDef def) {
        RankUseDef use = WeightedPicks.pick(def.behavior.uses, each -> each.weight, mob.world.rand);
        if (use == null) { return; }
        ItemStack stack = ContentStacks.parse(def.key, use.item, use.count);
        if (stack.isEmpty()) { return; }
        if (use.tag != null) { stack.setTagCompound(use.tag.copy()); }
        EntityEquipmentSlot slot = stack.getItem() instanceof ItemBow && mob.getHeldItemMainhand().isEmpty() ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND;
        MobGear.place(mob, slot, stack, def.dropChance);
    }
}
