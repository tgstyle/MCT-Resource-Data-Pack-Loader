package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.BowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;

import java.util.function.Predicate;
import javax.annotation.Nonnull;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.registries.ForgeRegistries;

public class ContentBowItem extends BowItem {
    private final BowDef bow;

    @SuppressWarnings("unused") public ContentBowItem(ItemDef def, BowDef bow, Properties properties) {
        super(properties);
        this.bow = bow;
    }

    public float pulled(int heldTicks) { return heldTicks / (20.0F * bow.drawTime); }

    @Override @Nonnull public Predicate<ItemStack> getAllSupportedProjectiles() {
        if (bow.ammo.isEmpty()) { return super.getAllSupportedProjectiles(); }
        return stack -> !stack.isEmpty() && bow.ammo.contains(String.valueOf(ForgeRegistries.ITEMS.getKey(stack.getItem())));
    }

    @Override public boolean isValidRepairItem(@Nonnull ItemStack toRepair, @Nonnull ItemStack repairStack) {
        ItemStack mended = bow.getRepair();
        return !mended.isEmpty() && repairStack.is(mended.getItem()) || ContentMaterials.hasOre(bow.repairOre, repairStack) || super.isValidRepairItem(toRepair, repairStack);
    }

    @Override public void releaseUsing(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity holder, int timeLeft) {
        if (!(holder instanceof Player player)) { return; }
        boolean unlimited = player.getAbilities().instabuild || EnchantmentHelper.getTagEnchantmentLevel(Enchantments.INFINITY_ARROWS, stack) > 0;
        ItemStack ammo = player.getProjectile(stack);
        int held = ForgeEventFactory.onArrowLoose(stack, level, player, getUseDuration(stack) - timeLeft, !ammo.isEmpty() || unlimited);
        if (held < 0 || ammo.isEmpty() && !unlimited) { return; }
        if (ammo.isEmpty()) { ammo = new ItemStack(Items.ARROW); }
        float power = getPowerForTime(Math.round(held / bow.drawTime));
        if (power < 0.1F) { return; }
        boolean spared = player.getAbilities().instabuild || ammo.getItem() instanceof ArrowItem arrow && arrow.isInfinite(ammo, stack, player);
        if (!level.isClientSide) { loose(stack, level, player, ammo, power, spared); }
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F);
        if (!spared) {
            ammo.shrink(1);
            if (ammo.isEmpty()) { player.getInventory().removeItem(ammo); }
        }
        player.awardStat(Stats.ITEM_USED.get(this));
    }

    private void loose(ItemStack stack, Level level, Player player, ItemStack ammo, float power, boolean spared) {
        ArrowItem type = ammo.getItem() instanceof ArrowItem arrowItem ? arrowItem : (ArrowItem) Items.ARROW;
        AbstractArrow arrow = customArrow(type.createArrow(level, ammo, player));
        arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, power * 3.0F * bow.velocity, bow.inaccuracy);
        if (power == 1.0F) { arrow.setCritArrow(true); }
        arrow.setBaseDamage(arrow.getBaseDamage() * bow.damage);
        int strength = EnchantmentHelper.getTagEnchantmentLevel(Enchantments.POWER_ARROWS, stack);
        if (strength > 0) { arrow.setBaseDamage(arrow.getBaseDamage() + strength * 0.5D + 0.5D); }
        int punch = EnchantmentHelper.getTagEnchantmentLevel(Enchantments.PUNCH_ARROWS, stack);
        if (punch > 0) { arrow.setKnockback(punch); }
        if (EnchantmentHelper.getTagEnchantmentLevel(Enchantments.FLAMING_ARROWS, stack) > 0) { arrow.setSecondsOnFire(100); }
        stack.hurtAndBreak(1, player, broken -> broken.broadcastBreakEvent(player.getUsedItemHand()));
        if (spared) { arrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY; }
        level.addFreshEntity(arrow);
    }
}
