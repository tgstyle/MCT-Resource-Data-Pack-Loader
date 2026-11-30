package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.BowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;

import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;

public class ContentBowItem extends BowItem {
    private final BowDef bow;

    @SuppressWarnings("unused") public ContentBowItem(ItemDef def, BowDef bow, Properties properties) {
        super(properties);
        this.bow = bow;
    }

    public float pulled(int heldTicks) { return heldTicks / (20.0F * bow.drawTime); }

    @Override @Nonnull public Predicate<ItemStack> getAllSupportedProjectiles() {
        if (bow.ammo.isEmpty()) { return super.getAllSupportedProjectiles(); }
        return stack -> !stack.isEmpty() && bow.ammo.contains(String.valueOf(BuiltInRegistries.ITEM.getKey(stack.getItem())));
    }

    @Override public boolean isValidRepairItem(@Nonnull ItemStack toRepair, @Nonnull ItemStack repairStack) {
        ItemStack mended = bow.getRepair();
        return !mended.isEmpty() && repairStack.is(mended.getItem()) || ContentMaterials.hasOre(bow.repairOre, repairStack) || super.isValidRepairItem(toRepair, repairStack);
    }

    @Override public void releaseUsing(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity holder, int timeLeft) {
        if (!(holder instanceof Player player)) { return; }
        ItemStack ammo = player.getProjectile(stack);
        if (ammo.isEmpty()) { return; }
        int held = EventHooks.onArrowLoose(stack, level, player, getUseDuration(stack, holder) - timeLeft, true);
        if (held < 0) { return; }
        float power = getPowerForTime(Math.round(held / bow.drawTime));
        if (power < 0.1F) { return; }
        List<ItemStack> drawn = draw(stack, ammo, player);
        if (level instanceof ServerLevel server && !drawn.isEmpty()) { shoot(server, player, player.getUsedItemHand(), stack, drawn, power * 3.0F * bow.velocity, bow.inaccuracy, power == 1.0F, null); }
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F);
        player.awardStat(Stats.ITEM_USED.get(this));
    }

    @Override @Nonnull public AbstractArrow customArrow(@Nonnull AbstractArrow arrow, @Nonnull ItemStack projectileStack, @Nonnull ItemStack weaponStack) {
        arrow.setBaseDamage(arrow.getBaseDamage() * bow.damage);
        return arrow;
    }
}
