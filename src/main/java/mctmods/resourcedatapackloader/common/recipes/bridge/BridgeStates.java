package mctmods.resourcedatapackloader.common.recipes.bridge;

import com.google.common.base.Optional;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class BridgeStates {
    private BridgeStates() {}

    static IBlockState parse(String text) {
        String trimmed = text.trim();
        int open = trimmed.indexOf('[');
        if (open >= 0 && !trimmed.endsWith("]")) { throw new IllegalArgumentException("unclosed property list"); }
        String name = (open < 0 ? trimmed : trimmed.substring(0, open)).trim();
        ResourceLocation id = new ResourceLocation(name);
        Block block = ForgeRegistries.BLOCKS.getValue(id);
        if (block == null || !ForgeRegistries.BLOCKS.containsKey(id)) { throw new IllegalArgumentException("unknown block " + name); }
        IBlockState state = block.getDefaultState();
        if (open < 0) { return state; }
        String list = trimmed.substring(open + 1, trimmed.length() - 1).trim();
        if (list.isEmpty()) { return state; }
        for (String pair : list.split(",")) {
            int equals = pair.indexOf('=');
            if (equals <= 0) { throw new IllegalArgumentException("property '" + pair.trim() + "' is not name=value"); }
            state = apply(state, pair.substring(0, equals).trim(), pair.substring(equals + 1).trim(), name);
        }
        return state;
    }

    private static IBlockState apply(IBlockState state, String property, String value, String block) {
        for (IProperty<?> candidate : state.getPropertyKeys()) {
            if (candidate.getName().equals(property)) { return withValue(state, candidate, value, block); }
        }
        throw new IllegalArgumentException(block + " has no property " + property);
    }

    private static <T extends Comparable<T>> IBlockState withValue(IBlockState state, IProperty<T> property, String value, String block) {
        Optional<T> parsed = property.parseValue(value);
        if (!parsed.isPresent()) { throw new IllegalArgumentException(block + " property " + property.getName() + " has no value " + value); }
        return state.withProperty(property, parsed.get());
    }
}
