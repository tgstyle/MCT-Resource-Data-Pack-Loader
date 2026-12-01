package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankUseDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;

public final class ItemUseGoal extends EntityAIBase {
    private static final int FALLBACK_COOLDOWN = 60;
    private static final int FALLBACK_LIFETIME = 200;
    private final EntityLiving mob;
    private final List<RankUseDef> pool;
    private long readyAt;

    public ItemUseGoal(EntityLiving mob, List<RankUseDef> pool) {
        this.mob = mob;
        this.pool = pool;
    }

    @Override public boolean shouldExecute() {
        EntityLivingBase aim = mob.getAttackTarget();
        if (aim == null || !aim.isEntityAlive() || mob.world.getTotalWorldTime() < readyAt) { return false; }
        EntityEquipmentSlot slot = slot();
        if (slot == null) { return false; }
        UseKind kind = UseKind.of(mob.getItemStackFromSlot(slot));
        return kind != null && kind.ready(mob, aim);
    }

    @Override public boolean shouldContinueExecuting() { return false; }

    @Override public void startExecuting() {
        EntityLivingBase aim = mob.getAttackTarget();
        EntityEquipmentSlot slot = slot();
        if (aim == null || slot == null) { return; }
        ItemStack stack = mob.getItemStackFromSlot(slot);
        UseKind kind = UseKind.of(stack);
        RankUseDef entry = entry(stack);
        if (kind == null || !kind.use(mob, aim, stack, entry == null ? FALLBACK_LIFETIME : entry.lifetime)) { return; }
        mob.swingArm(slot == EntityEquipmentSlot.OFFHAND ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
        readyAt = mob.world.getTotalWorldTime() + (entry == null ? FALLBACK_COOLDOWN : entry.cooldown);
        if (kind == UseKind.LAVA) { mob.setItemStackToSlot(slot, new ItemStack(Items.BUCKET)); }
        else if (kind.consumes()) { stack.shrink(1); }
        else if (kind.wears()) { stack.damageItem(1, mob); }
    }

    @Nullable private EntityEquipmentSlot slot() {
        if (UseKind.of(mob.getHeldItemOffhand()) != null) { return EntityEquipmentSlot.OFFHAND; }
        return UseKind.of(mob.getHeldItemMainhand()) != null ? EntityEquipmentSlot.MAINHAND : null;
    }

    @Nullable private RankUseDef entry(ItemStack stack) {
        String id = String.valueOf(stack.getItem().getRegistryName());
        for (RankUseDef each : pool) {
            if (each.item.equals(id) || each.item.startsWith(id + ":")) { return each; }
        }
        return null;
    }
}
