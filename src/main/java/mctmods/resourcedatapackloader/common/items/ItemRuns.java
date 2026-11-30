package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentEffects;

import javax.annotation.Nonnull;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class ItemRuns {
    private ItemRuns() {}

    @Nonnull public static InteractionResult use(Level level, Player player, InteractionHand hand, ItemDef def) {
        if (ContentItemRuns.allowed(level, player, player.getItemInHand(hand), hand, def, player.blockPosition(), player.getDirection())) { ContentEffects.cooldown(player, player.getItemInHand(hand), def.cooldown()); }
        return InteractionResult.SUCCESS;
    }
}
