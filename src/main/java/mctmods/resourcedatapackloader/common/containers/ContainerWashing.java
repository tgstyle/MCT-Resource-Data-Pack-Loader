package mctmods.resourcedatapackloader.common.containers;

import mctmods.resourcedatapackloader.common.items.ContentContainerItem;

import net.minecraft.block.BlockCauldron;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumActionResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public final class ContainerWashing {
    private ContainerWashing() {}

    @SubscribeEvent public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        ItemStack held = event.getItemStack();
        if (player.isSneaking() || !(held.getItem() instanceof ContentContainerItem)) { return; }
        World world = event.getWorld();
        IBlockState state = world.getBlockState(event.getPos());
        if (!(state.getBlock() instanceof BlockCauldron) || state.getValue(BlockCauldron.LEVEL) <= 0) { return; }
        ItemStack washed = ContainerLinks.washed(held);
        if (washed.isEmpty()) { return; }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (world.isRemote) { return; }
        player.setHeldItem(event.getHand(), washed);
        ((BlockCauldron) state.getBlock()).setWaterLevel(world, event.getPos(), state, state.getValue(BlockCauldron.LEVEL) - 1);
        player.addStat(StatList.ARMOR_CLEANED);
    }
}
