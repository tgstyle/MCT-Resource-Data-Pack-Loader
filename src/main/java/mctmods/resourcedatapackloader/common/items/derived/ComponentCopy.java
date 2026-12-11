package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.pack.definitions.items.DerivedDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.types.ContentItemTypes;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.Objects;
import net.minecraft.core.component.DataComponentInitializers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.TooltipDisplay;

final class ComponentCopy {
    private static final String ITEM_NAME = "minecraft:item_name";

    private ComponentCopy() {}

    static void carryBlock(ResourceKey<Item> from, ResourceKey<Item> own, Identifier key, String name) {
        DataComponentInitializers all = inherit(from, own);
        Component title = name.isEmpty() ? Component.translatable(Util.makeDescriptionId("block", key)) : Component.literal(name);
        all.add(own, (builder, _, _) -> builder.set(DataComponents.ITEM_NAME, title).set(DataComponents.ITEM_MODEL, key));
    }

    @SuppressWarnings("unchecked")
    private static DataComponentInitializers inherit(ResourceKey<Item> from, ResourceKey<Item> own) {
        DataComponentInitializers all = BuiltInRegistries.DATA_COMPONENT_INITIALIZERS;
        int found = 0;
        for (DataComponentInitializers.InitializerEntry<?> entry : List.copyOf(all.initializers)) {
            if (entry.key().equals(from)) {
                all.add(own, (DataComponentInitializers.Initializer<Item>) entry.initializer());
                found++;
            }
        }
        if (found == 0) { throw new IllegalStateException("Item " + from.identifier() + " has no component initializer to copy"); }
        return all;
    }

    static void carry(ResourceKey<Item> from, ResourceKey<Item> own, Identifier key, ItemDef def) {
        DataComponentInitializers all = inherit(from, own);
        DerivedDef derived = Objects.requireNonNull(def.derived());
        boolean named = !derived.name().isEmpty();
        if (named && derived.components().has(ITEM_NAME)) { ContentLog.LOGGER.warn("Derived item {} gives both a name and an item_name component, the component wins", key); }
        boolean lasting = ContentItemTypes.unbreakable(def);
        Component title = named ? Component.literal(derived.name()) : Component.translatable(Util.makeDescriptionId("item", key));
        all.add(own, (builder, context, _) -> {
            builder.set(DataComponents.ITEM_NAME, title).set(DataComponents.ITEM_MODEL, key);
            if (lasting) { builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE).set(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT.withHidden(DataComponents.UNBREAKABLE, true)); }
            ComponentPatch.apply(builder, context, derived.components(), key);
        });
    }
}
