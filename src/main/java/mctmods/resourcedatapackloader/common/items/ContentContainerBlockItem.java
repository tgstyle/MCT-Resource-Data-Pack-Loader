package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.containers.IContentContainer;

import javax.annotation.Nonnull;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentContainerBlockItem extends BlockItem {
    public ContentContainerBlockItem(Block block, Properties properties) { super(block, properties); }

    public static boolean holdsKept(ItemStack stack) { return stack.getItem() instanceof ContentContainerBlockItem item && item.getBlock() instanceof IContentContainer held && held.container().keepContents() && (stack.has(DataComponents.CONTAINER) || stack.has(DataComponents.BLOCK_ENTITY_DATA)); }

    @Override protected boolean placeBlock(@Nonnull BlockPlaceContext context, @Nonnull BlockState state) {
        boolean placed = super.placeBlock(context, state);
        if (placed && getBlock() instanceof ContentContainerBlock held) { held.placedOn(context.getLevel(), context.getClickedPos(), context.getClickedFace()); }
        return placed;
    }

    @Override public int getMaxStackSize(@Nonnull ItemStack stack) { return holdsKept(stack) ? 1 : super.getMaxStackSize(stack); }
}
