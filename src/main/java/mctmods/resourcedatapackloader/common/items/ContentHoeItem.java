package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import javax.annotation.Nonnull;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class ContentHoeItem extends HoeItem {
    @SuppressWarnings("unused") public ContentHoeItem(ItemDef def, Tier tier, Properties properties) { super(tier, properties.attributes(DiggerItem.createAttributes(tier, -Math.round(tier.getAttackDamageBonus()), tier.getAttackDamageBonus() - 3.0F))); }

    @Override @Nonnull public InteractionResultHolder<ItemStack> use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) { return ChargeLeap.start(this, player, hand, super.use(level, player, hand)); }

    @Override public int getUseDuration(@Nonnull ItemStack stack, @Nonnull LivingEntity entity) { return ChargeLeap.duration(stack, super.getUseDuration(stack, entity)); }

    @Override @Nonnull public UseAnim getUseAnimation(@Nonnull ItemStack stack) { return ChargeLeap.action(stack, super.getUseAnimation(stack)); }

    @Override public void releaseUsing(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity, int timeLeft) { ChargeLeap.release(stack, level, entity, timeLeft); }
}
