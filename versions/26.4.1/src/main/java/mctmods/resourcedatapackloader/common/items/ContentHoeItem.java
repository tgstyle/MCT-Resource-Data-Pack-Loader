package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.core.util.LineEquipment;

import javax.annotation.Nonnull;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;

public class ContentHoeItem extends Item {
    @SuppressWarnings("unused") public ContentHoeItem(ItemDef def, ToolMaterial tool, Properties properties) { super(LineEquipment.hoe(properties, tool, -Math.round(tool.attackDamageBonus()), tool.attackDamageBonus() - 3.0F)); }

    @Override @Nonnull public InteractionResult use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) { return ChargeLeap.start(this, player, hand, super.use(level, player, hand)); }

    @Override public int getUseDuration(@Nonnull ItemStack stack, @Nonnull LivingEntity entity) { return ChargeLeap.duration(stack, super.getUseDuration(stack, entity)); }

    @Override @Nonnull public ItemUseAnimation getUseAnimation(@Nonnull ItemStack stack) { return ChargeLeap.action(stack, super.getUseAnimation(stack)); }

    @Override public boolean releaseUsing(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity, int timeLeft) { return ChargeLeap.release(stack, level, entity, timeLeft); }
}
