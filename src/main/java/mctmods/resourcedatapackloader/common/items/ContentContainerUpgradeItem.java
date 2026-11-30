package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.containers.ContentContainerItemUpgrades;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerUpgradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentEffects;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public final class ContentContainerUpgradeItem extends Item {
    private final ItemDef def;
    private final ContainerUpgradeDef upgrade;

    public ContentContainerUpgradeItem(ItemDef def, Properties properties) {
        super(properties);
        this.def = def;
        this.upgrade = def.upgrade() == null ? ContainerUpgradeDef.PLAIN : def.upgrade();
    }

    @Override @Nonnull public InteractionResult onItemUseFirst(@Nonnull ItemStack stack, @Nonnull UseOnContext context) {
        InteractionResult result = ContentContainerUpgrades.use(upgrade, this, context);
        finish(context.getPlayer(), stack, result);
        return result;
    }

    @Override @Nonnull public InteractionResult use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) {
        InteractionResult result = ContentContainerItemUpgrades.use(upgrade, this, player, hand);
        if (result == InteractionResult.PASS) { return super.use(level, player, hand); }
        finish(player, player.getItemInHand(hand), result);
        return result;
    }

    private void finish(@Nullable Player player, ItemStack stack, InteractionResult result) {
        if (player == null || result != InteractionResult.SUCCESS || player.level().isClientSide()) { return; }
        ContentEffects.cooldown(player, stack, def.cooldown());
        if (upgrade.consume() && !player.getAbilities().instabuild) { stack.shrink(1); }
    }
}
