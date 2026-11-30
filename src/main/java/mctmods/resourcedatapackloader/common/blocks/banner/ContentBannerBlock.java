package mctmods.resourcedatapackloader.common.blocks.banner;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.items.ContentBannerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SuppressWarnings("deprecation") public class ContentBannerBlock extends BlockBanner.BlockBannerStanding implements IContentBlock {
    public static final int MAX_VARIANTS = 1;
    private final BlockDef def;
    @Nullable private ContentWallBannerBlock wall;
    @Nullable private Item banner;

    public ContentBannerBlock(BlockDef def) {
        this.def = def;
        ContentSetup.material(this, def);
        setRegistryName(def.registryName);
        setTranslationKey(ContentSetup.singleKey(def));
        ContentSetup.harvest(this, def);
        ContentSetup.properties(this, def);
    }

    public void pair(ContentWallBannerBlock other) { this.wall = other; }

    @Nullable public ContentWallBannerBlock getWall() { return wall; }

    @Nullable public Item getBannerItem() { return banner; }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Override @Nullable public Item createItem() {
        ContentBannerItem item = new ContentBannerItem(this);
        item.setTranslationKey(ContentSetup.singleKey(def));
        ContentSetup.apply(item, def.creativeTab);
        this.banner = item;
        return item;
    }

    @Override @Nonnull public String getLocalizedName() { return BannerParts.name(this); }

    @Override public boolean hasTileEntity(@Nonnull IBlockState state) { return false; }

    @Override @Nonnull public EnumBlockRenderType getRenderType(@Nonnull IBlockState state) { return EnumBlockRenderType.MODEL; }

    @Override @Nonnull public Item getItemDropped(@Nonnull IBlockState state, @Nonnull Random rand, int fortune) { return BannerParts.dropped(this, banner); }

    @Override @Nonnull public ItemStack getItem(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) { return BannerParts.stack(banner); }

    @Override public void getDrops(@Nonnull NonNullList<ItemStack> drops, @Nonnull IBlockAccess world, @Nonnull BlockPos pos, @Nonnull IBlockState state, int fortune) { BannerParts.drops(drops, banner); }

    @Override public float getExplosionResistance(@Nonnull World world, @Nonnull BlockPos pos, Entity exploder, @Nonnull Explosion explosion) { return BannerParts.resistance(def); }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def.renderLayer; }
}
