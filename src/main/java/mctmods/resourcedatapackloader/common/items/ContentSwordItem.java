package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import javax.annotation.Nonnull;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class ContentSwordItem extends SwordItem {
    private static final TagKey<Block> SWORD_MINEABLE = TagKey.create(Registries.BLOCK, ResourceLocation.parse(ContentFormats.MINEABLE_SWORD));

    @SuppressWarnings("unused") public ContentSwordItem(ItemDef def, Tier tier, float speed, Properties properties) { super(tier, properties.attributes(SwordItem.createAttributes(tier, 3, speed))); }

    @Override public float getDestroySpeed(@Nonnull ItemStack stack, @Nonnull BlockState state) { return state.is(SWORD_MINEABLE) ? getTier().getSpeed() : super.getDestroySpeed(stack, state); }

    @Override public boolean isCorrectToolForDrops(@Nonnull ItemStack stack, @Nonnull BlockState state) { return state.is(SWORD_MINEABLE) && !state.is(getTier().getIncorrectBlocksForDrops()) || super.isCorrectToolForDrops(stack, state); }

    @Override @Nonnull public InteractionResultHolder<ItemStack> use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) { return ChargeLeap.start(this, player, hand, super.use(level, player, hand)); }

    @Override public int getUseDuration(@Nonnull ItemStack stack, @Nonnull LivingEntity entity) { return ChargeLeap.duration(stack, super.getUseDuration(stack, entity)); }

    @Override @Nonnull public UseAnim getUseAnimation(@Nonnull ItemStack stack) { return ChargeLeap.action(stack, super.getUseAnimation(stack)); }

    @Override public void releaseUsing(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity, int timeLeft) { ChargeLeap.release(stack, level, entity, timeLeft); }
}
