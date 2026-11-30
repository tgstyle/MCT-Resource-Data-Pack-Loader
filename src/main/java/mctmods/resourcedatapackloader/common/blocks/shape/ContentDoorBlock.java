package mctmods.resourcedatapackloader.common.blocks.shape;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.IContentBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ContentDoorBlock extends BlockDoor implements IContentBlock {
    public static final int MAX_VARIANTS = 1;
    private final BlockDef def;
    @Nullable private Item door;

    public ContentDoorBlock(BlockDef def) {
        super(def.material);
        this.def = def;
        ContentSetup.named(this, def);
    }

    @Override public BlockDef getDef() { return def; }

    @Override public float getEnchantPowerBonus(@Nonnull World world, @Nonnull BlockPos pos) { return EnchantPower.of(getDef()); }

    @Override @SideOnly(Side.CLIENT) public void randomDisplayTick(@Nonnull IBlockState state, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);
        BlockEffects.display(state, world, pos, rand);
    }

    @Nullable public Item getDoorItem() { return door; }

    @Override @Nullable public Item createItem() {
        ItemDoor item = new ItemDoor(this);
        item.setTranslationKey(ContentSetup.singleKey(def));
        ContentSetup.apply(item, def.creativeTab);
        this.door = item;
        return item;
    }

    @Override @Nonnull public Item getItemDropped(@Nonnull IBlockState state, @Nonnull Random rand, int fortune) {
        if (door == null || state.getValue(HALF) == EnumDoorHalf.UPPER) { return Items.AIR; }
        return door;
    }

    @Override @Nonnull public ItemStack getItem(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) { return door == null ? ItemStack.EMPTY : new ItemStack(door); }

    @Override @SideOnly(Side.CLIENT) @Nonnull public BlockRenderLayer getRenderLayer() { return def.renderLayer; }
}
