package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.Unsafes;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public final class BlockCopier {
    private BlockCopier() {}

    public static Block copy(Block base, Class<?> type, ResourceLocation key) {
        Block copy = (Block) Unsafes.allocate(type);
        ResourceLocation baseKey = Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(base));
        boolean ownLoot = base.getLootTable().equals(lootTable(baseKey));
        FieldCopy.all(base, copy);
        try {
            field("descriptionId").set(copy, null);
            field("item").set(copy, null);
            if (ownLoot) {
                ResourceLocation table = lootTable(key);
                field("drops").set(copy, table);
                field("lootTableSupplier").set(copy, (Supplier<ResourceLocation>) () -> table);
            }
            StateDefinition<Block, BlockState> states = states(base, copy);
            field("stateDefinition").set(copy, states);
            field("defaultBlockState").set(copy, remap(base.defaultBlockState(), states.any()));
        }
        catch (ReflectiveOperationException e) { throw new IllegalStateException("Could not copy block " + key + ": " + e, e); }
        return copy;
    }

    public static ResourceLocation lootTable(ResourceLocation key) { return ResourceLocation.fromNamespaceAndPath(key.getNamespace(), "blocks/" + key.getPath()); }

    public static void attach(Block copy) {
        try { field("builtInRegistryHolder").set(copy, IntrusiveHolders.create(Registries.BLOCK, copy)); }
        catch (ReflectiveOperationException e) { throw new IllegalStateException("Could not attach block " + copy + ": " + e, e); }
    }

    public static void release(Block copy) { IntrusiveHolders.release(Registries.BLOCK, copy); }

    private static StateDefinition<Block, BlockState> states(Block base, Block copy) {
        StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(copy);
        builder.add(base.getStateDefinition().getProperties().toArray(new Property<?>[0]));
        return builder.create(Block::defaultBlockState, BlockState::new);
    }

    private static BlockState remap(BlockState from, BlockState onto) {
        BlockState state = onto;
        for (Map.Entry<Property<?>, Comparable<?>> entry : from.getValues().entrySet()) {
            if (state.hasProperty(entry.getKey())) { state = with(state, entry.getKey(), entry.getValue()); }
        }
        return state;
    }

    private static <T extends Comparable<T>> BlockState with(BlockState state, Property<T> property, Comparable<?> value) { return state.setValue(property, property.getValueClass().cast(value)); }

    private static Field field(String name) { return FieldCopy.field(Block.class, name); }
}
