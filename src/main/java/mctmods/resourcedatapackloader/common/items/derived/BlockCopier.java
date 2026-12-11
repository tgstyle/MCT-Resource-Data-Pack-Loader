package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;

public final class BlockCopier {
    private BlockCopier() {}

    public static Block copy(Block base, Class<?> type, ResourceLocation key) {
        Block copy = (Block) FieldCopy.copy(base, type);
        try {
            FieldCopy.rename(copy, Block.class, key);
            copy.setTranslationKey(key.toString());
            BlockStateContainer states = container(base, copy);
            field("blockState").set(copy, states);
            field("defaultBlockState").set(copy, remap(base.getDefaultState(), states.getBaseState()));
            field("harvestTool").set(copy, ((String[]) field("harvestTool").get(base)).clone());
            field("harvestLevel").set(copy, ((int[]) field("harvestLevel").get(base)).clone());
            field("harvesters").set(copy, new ThreadLocal<>());
            field("silk_check_state").set(copy, new ThreadLocal<>());
        }
        catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not copy block " + key + ": " + e, e);
        }
        return copy;
    }

    private static BlockStateContainer container(Block base, Block copy) {
        BlockStateContainer from = base.getBlockState();
        IProperty<?>[] properties = from.getProperties().toArray(new IProperty<?>[0]);
        if (from instanceof ExtendedBlockState) {
            IUnlistedProperty<?>[] unlisted = ((ExtendedBlockState) from).getUnlistedProperties().toArray(new IUnlistedProperty<?>[0]);
            return new ExtendedBlockState(copy, properties, unlisted);
        }
        return new BlockStateContainer(copy, properties);
    }

    private static IBlockState remap(IBlockState from, IBlockState onto) {
        IBlockState state = onto;
        for (Map.Entry<IProperty<?>, Comparable<?>> entry : from.getProperties().entrySet()) {
            if (state.getPropertyKeys().contains(entry.getKey())) { state = with(state, entry.getKey(), entry.getValue()); }
        }
        return state;
    }

    @SuppressWarnings({"unchecked", "rawtypes"}) private static IBlockState with(IBlockState state, IProperty property, Comparable value) { return state.withProperty(property, value); }

    private static Field field(String name) { return MemberNames.accessibleField(Block.class, name); }
}
