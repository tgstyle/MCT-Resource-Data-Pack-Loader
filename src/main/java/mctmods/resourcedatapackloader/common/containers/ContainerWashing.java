package mctmods.resourcedatapackloader.common.containers;

import mctmods.resourcedatapackloader.common.items.ContentContainerItem;

import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ContainerWashing {
    private ContainerWashing() {}

    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        ItemStack held = event.getItemStack();
        if (player.isShiftKeyDown() || !(held.getItem() instanceof ContentContainerItem)) { return; }
        Level level = event.getLevel();
        BlockState state = level.getBlockState(event.getPos());
        if (!state.is(Blocks.WATER_CAULDRON)) { return; }
        ItemStack washed = ContainerLinks.washed(held);
        if (washed.isEmpty()) { return; }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (level.isClientSide()) { return; }
        player.setItemInHand(event.getHand(), washed);
        LayeredCauldronBlock.lowerFillLevel(state, level, event.getPos());
        player.awardStat(Stats.CLEAN_ARMOR);
    }
}
