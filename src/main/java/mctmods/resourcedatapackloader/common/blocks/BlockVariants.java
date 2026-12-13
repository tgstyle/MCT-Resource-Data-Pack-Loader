package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.types.PropertyVariant;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IPlantable;

public final class BlockVariants {
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    private static final ThreadLocal<BlockDef> CONSTRUCTING = new ThreadLocal<>();
    private static final ThreadLocal<PropertyVariant> PROPERTY = new ThreadLocal<>();

    private BlockVariants() {}

    public static void breakDrops(World world, BlockPos pos, BlockVariant value) {
        if (!world.isRemote) { VariantDrops.spawnEntities(world, pos, value); }
    }

    public static void gatedBreakDrops(World world, BlockPos pos, BlockDef def, BlockVariant value) {
        if (!world.isRemote && def.opensWith == null && ContentContainerUpgrades.dropsAllowed()) { VariantDrops.spawnEntities(world, pos, value); }
    }

    public static <T extends Block> T construct(BlockDef def, Function<BlockDef, T> factory) {
        CONSTRUCTING.set(def);
        PROPERTY.set(new PropertyVariant(ContentSetup.names(def)));
        try { return factory.apply(def); }
        finally {
            CONSTRUCTING.remove();
            PROPERTY.remove();
        }
    }

    public static BlockDef def() { return CONSTRUCTING.get(); }

    public static PropertyVariant property() { return PROPERTY.get(); }

    public static BlockStateContainer container(Block block, IProperty<?>... extra) {
        List<IProperty<?>> properties = new ArrayList<>();
        properties.add(property());
        Collections.addAll(properties, extra);
        BlockDef during = def();
        if (during != null && during.detector != null) { properties.add(POWERED); }
        return new BlockStateContainer(block, properties.toArray(new IProperty<?>[0]));
    }

    public static boolean sustains(BlockDef def, IBlockAccess world, BlockPos pos, EnumFacing direction, IPlantable plantable) { return def.sustains(plantable.getPlantType(world, pos.offset(direction))); }

    public static AxisAlignedBB bounds(BlockDef def, AxisAlignedBB fallback) { return def.bounds == null ? fallback : def.bounds; }

    public static void subBlocks(Block block, BlockDef def, NonNullList<ItemStack> list) { for (BlockVariant value : def.visible) { list.add(new ItemStack(block, 1, value.meta)); } }
}
