package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedNames;
import mctmods.resourcedatapackloader.common.blocks.compress.CompressedSet;
import mctmods.resourcedatapackloader.common.blocks.compress.ContentCompressables;
import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

@SuppressWarnings("deprecation") public class ContentBlockItem extends ItemBlock {
    private final BlockDef def;

    public ContentBlockItem(Block block, BlockDef def) {
        super(block);
        this.def = def;
        setHasSubtypes(true);
        setMaxDamage(0);
    }

    @Override @Nonnull public String getTranslationKey(ItemStack stack) { return super.getTranslationKey() + "." + def.at(stack.getMetadata()).name; }

    @Override @Nonnull public String getItemStackDisplayName(@Nonnull ItemStack stack) {
        CompressedSet set = ContentCompressables.owner(def.registryName);
        return set == null ? super.getItemStackDisplayName(stack) : CompressedNames.of(set, set.layerOf(def.registryName, stack.getMetadata()), Lang.nameKey(getTranslationKey(stack)));
    }

    @Override @Nonnull public EnumRarity getRarity(@Nonnull ItemStack stack) { return def.at(stack.getMetadata()).rarity; }

    @Override public int getItemStackLimit(@Nonnull ItemStack stack) { return ContentContainerBlock.holdsKept(stack) ? 1 : def.at(stack.getMetadata()).maxSize; }

    @Override public boolean placeBlockAt(@Nonnull ItemStack stack, @Nonnull EntityPlayer player, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull EnumFacing side, float hitX, float hitY, float hitZ, @Nonnull IBlockState newState) {
        if (!super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) { return false; }
        if (block instanceof ContentContainerBlock) { ((ContentContainerBlock) block).placedOn(world, pos, side); }
        return true;
    }

    @Override public int getMetadata(int damage) { return damage; }
}
