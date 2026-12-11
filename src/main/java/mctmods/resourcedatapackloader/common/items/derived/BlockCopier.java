package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.Unsafes;

import java.util.Optional;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;

final class BlockCopier {
    private BlockCopier() {}

    static Block copy(Block base, Class<?> type, Identifier key) {
        Block copy = (Block) Unsafes.allocate(type);
        FieldCopy.all(base, copy);
        copy.descriptionId = Util.makeDescriptionId("block", key);
        copy.item = null;
        return copy;
    }

    static void attach(Block base, Block copy) {
        StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(copy);
        for (Property<?> property : base.getStateDefinition().getProperties()) { builder.add(property); }
        copy.stateDefinition = builder.create(Block::defaultBlockState, BlockState::new);
        BlockState state = copy.stateDefinition.any();
        for (Property.Value<?> value : base.defaultBlockState().getValues().toList()) { state = with(state, value); }
        copy.defaultBlockState = state;
        copy.builtInRegistryHolder = BuiltInRegistries.BLOCK.createIntrusiveHolder(copy);
    }

    static void ownLoot(Block base, Block copy, Identifier key) {
        if (base.getLootTable().equals(Optional.of(DerivedBlocks.lootTable(BuiltInRegistries.BLOCK.getKey(base))))) { copy.drops = Optional.of(DerivedBlocks.lootTable(key)); }
    }

    static Item item(Item base, Identifier key, String name) {
        Item copy = Unsafes.allocate(base.getClass());
        FieldCopy.all(base, copy);
        ResourceKey<Item> from = BuiltInRegistries.ITEM.getResourceKey(base).orElseThrow();
        copy.builtInRegistryHolder = BuiltInRegistries.ITEM.createIntrusiveHolder(copy);
        copy.descriptionId = Util.makeDescriptionId("block", key);
        copy.defaultResource = null;
        ComponentCopy.carryBlock(from, ResourceKey.create(Registries.ITEM, key), key, name);
        return copy;
    }

    private static <T extends Comparable<T>> BlockState with(BlockState state, Property.Value<T> value) { return state.setValue(value.property(), value.value()); }
}
