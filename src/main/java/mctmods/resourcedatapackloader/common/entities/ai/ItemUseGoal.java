package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankUseDef;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ItemUseGoal extends Goal {
    private static final int FALLBACK_COOLDOWN = 60;
    private static final int FALLBACK_LIFETIME = 200;
    private final Mob mob;
    private final List<RankUseDef> pool;
    private long readyAt;

    public ItemUseGoal(Mob mob, List<RankUseDef> pool) {
        this.mob = mob;
        this.pool = pool;
    }

    @Override public boolean canUse() {
        LivingEntity aim = mob.getTarget();
        if (aim == null || !aim.isAlive() || mob.level().getGameTime() < readyAt) { return false; }
        EquipmentSlot slot = slot();
        if (slot == null) { return false; }
        UseKind kind = UseKind.of(mob.getItemBySlot(slot));
        return kind != null && kind.ready(mob, aim);
    }

    @Override public boolean canContinueToUse() { return false; }

    @Override public void start() {
        LivingEntity aim = mob.getTarget();
        EquipmentSlot slot = slot();
        if (aim == null || slot == null) { return; }
        ItemStack stack = mob.getItemBySlot(slot);
        UseKind kind = UseKind.of(stack);
        RankUseDef entry = entry(stack);
        if (kind == null || !kind.use(mob, aim, stack, entry == null ? FALLBACK_LIFETIME : entry.lifetime())) { return; }
        LineCompat.swing(mob, slot == EquipmentSlot.OFFHAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
        readyAt = mob.level().getGameTime() + (entry == null ? FALLBACK_COOLDOWN : entry.cooldown());
        if (kind == UseKind.LAVA) { mob.setItemSlot(slot, new ItemStack(Items.BUCKET)); }
        else if (kind.consumes()) { stack.shrink(1); }
        else if (kind.wears()) { stack.hurtAndBreak(1, mob, slot); }
    }

    @Nullable private EquipmentSlot slot() {
        if (UseKind.of(mob.getOffhandItem()) != null) { return EquipmentSlot.OFFHAND; }
        return UseKind.of(mob.getMainHandItem()) != null ? EquipmentSlot.MAINHAND : null;
    }

    @Nullable private RankUseDef entry(ItemStack stack) {
        String id = String.valueOf(BuiltInRegistries.ITEM.getKey(stack.getItem()));
        for (RankUseDef each : pool) {
            if (each.item().equals(id) || each.item().startsWith(id + ":")) { return each; }
        }
        return null;
    }
}
