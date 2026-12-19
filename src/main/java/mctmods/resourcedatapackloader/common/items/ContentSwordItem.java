package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.core.util.LineEquipment;

import javax.annotation.Nonnull;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class ContentSwordItem extends Item {
    private static final TagKey<Block> SWORD_MINEABLE = TagKey.create(Registries.BLOCK, Identifier.parse(ContentFormats.MINEABLE_SWORD));

    private final ToolMaterial tool;

    @SuppressWarnings("unused") public ContentSwordItem(ItemDef def, ToolMaterial tool, float speed, Properties properties) {
        super(LineEquipment.sword(properties, tool, 3.0F, speed));
        this.tool = tool;
    }

    @Override public float getDestroySpeed(@Nonnull ItemStack stack, @Nonnull BlockState state) { return state.is(SWORD_MINEABLE) ? tool.speed() : super.getDestroySpeed(stack, state); }

    @Override public boolean isCorrectToolForDrops(@Nonnull ItemStack stack, @Nonnull BlockState state) { return state.is(SWORD_MINEABLE) && !state.is(tool.incorrectBlocksForDrops()) || super.isCorrectToolForDrops(stack, state); }

    @Override @Nonnull public InteractionResult use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) { return ChargeLeap.start(this, player, hand, super.use(level, player, hand)); }

    @Override public int getUseDuration(@Nonnull ItemStack stack, @Nonnull LivingEntity entity) { return ChargeLeap.duration(stack, super.getUseDuration(stack, entity)); }

    @Override @Nonnull public ItemUseAnimation getUseAnimation(@Nonnull ItemStack stack) { return ChargeLeap.action(stack, super.getUseAnimation(stack)); }

    @Override public boolean releaseUsing(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity, int timeLeft) { return ChargeLeap.release(stack, level, entity, timeLeft); }
}
