package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.Unsafes;

import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootTable;

public final class BlockCopier {
    private BlockCopier() {}

    static Block copy(Block base, Class<?> type, ResourceLocation key) {
        Block copy = (Block) Unsafes.allocate(type);
        FieldCopy.all(base, copy);
        FieldCopy.write(Block.class, copy, "descriptionId", null);
        FieldCopy.write(Block.class, copy, "item", null);
        if (base.getLootTable().location().equals(BuiltInRegistries.BLOCK.getKey(base).withPrefix("blocks/"))) {
            ResourceKey<LootTable> own = ResourceKey.create(Registries.LOOT_TABLE, key.withPrefix("blocks/"));
            FieldCopy.write(Block.class, copy, "drops", null);
            FieldCopy.write(Block.class, copy, "lootTableSupplier", (Supplier<ResourceKey<LootTable>>) () -> own);
        }
        return copy;
    }

    static void holder(Block copy) { FieldCopy.write(Block.class, copy, "builtInRegistryHolder", BuiltInRegistries.BLOCK.createIntrusiveHolder(copy)); }

    static void states(Block base, Block copy) {
        StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(copy);
        builder.add(base.getStateDefinition().getProperties().toArray(new Property<?>[0]));
        StateDefinition<Block, BlockState> definition = builder.create(Block::defaultBlockState, BlockState::new);
        BlockState from = base.defaultBlockState();
        BlockState state = definition.any();
        for (Property<?> property : from.getProperties()) { state = with(state, property, from); }
        FieldCopy.write(Block.class, copy, "stateDefinition", definition);
        FieldCopy.write(Block.class, copy, "defaultBlockState", state);
    }

    private static <T extends Comparable<T>> BlockState with(BlockState state, Property<T> property, BlockState from) { return state.setValue(property, from.getValue(property)); }
}
