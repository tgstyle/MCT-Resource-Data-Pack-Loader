package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.containers.ContentContainerItemUpgrades;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerUpgradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentEffects;

import javax.annotation.Nonnull;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class ContentContainerUpgradeItem extends Item {
    private final ContainerUpgradeDef upgrade;
    private final int cooldown;

    public ContentContainerUpgradeItem(ItemDef def, Item.Properties properties) {
        super(properties);
        this.upgrade = def.upgrade() == null ? ContainerUpgradeDef.PLAIN : def.upgrade();
        this.cooldown = def.cooldown();
    }

    @Override @Nonnull public InteractionResult onItemUseFirst(@Nonnull ItemStack stack, @Nonnull UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) { return InteractionResult.PASS; }
        InteractionResult result = ContentContainerUpgrades.use(upgrade, this, player, context.getHand(), context.getLevel(), context.getClickedPos(), context.getClickedFace());
        finish(player, context.getHand(), result);
        return result;
    }

    @Override @Nonnull public InteractionResultHolder<ItemStack> use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) {
        InteractionResult result = ContentContainerItemUpgrades.use(upgrade, this, player, hand);
        if (result == InteractionResult.PASS) { return super.use(level, player, hand); }
        finish(player, hand, result);
        return new InteractionResultHolder<>(result, player.getItemInHand(hand));
    }

    private void finish(Player player, InteractionHand hand, InteractionResult result) {
        if (result != InteractionResult.SUCCESS || player.level().isClientSide()) { return; }
        if (upgrade.consume() && !player.getAbilities().instabuild) { player.getItemInHand(hand).shrink(1); }
        ContentEffects.cooldown(player, this, cooldown);
    }
}
