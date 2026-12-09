package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ItemHolders;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Repairable;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

public final class ItemModifiers {
    private static final Map<Item, ItemModifiersDef> OVERRIDES = new IdentityHashMap<>();

    private ItemModifiers() {}

    public static void override(Item item, ItemModifiersDef def) { OVERRIDES.merge(item, def, ItemModifiers::layer); }

    private static ItemModifiersDef layer(ItemModifiersDef before, ItemModifiersDef after) { return after.attributes() != null ? after : before; }

    public static void clearOverrides() { OVERRIDES.clear(); }

    public static void onModifiers(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty() || event.getDefaultModifiers() != stack.getItem().components().getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY)) { return; }
        ItemModifiersDef def = attributeDef(stack.getItem());
        if (def == null || def.attributes() == null) { return; }
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        EquipmentSlotGroup natural = equippable == null ? EquipmentSlotGroup.MAINHAND : EquipmentSlotGroup.bySlot(equippable.slot());
        for (ItemModifiersDef.Bonus bonus : def.attributes()) {
            EquipmentSlotGroup at = bonus.slot() != null ? bonus.slot() : natural;
            event.addModifier(bonus.attribute(), new AttributeModifier(bonus.id(at), bonus.amount(), bonus.operation()), at);
        }
    }

    @Nullable private static ItemModifiersDef attributeDef(Item item) {
        ItemModifiersDef over = OVERRIDES.get(item);
        if (over != null && over.attributes() != null) { return over; }
        ItemDef def = ContentRegistry.itemDef(BuiltInRegistries.ITEM.getKey(item));
        ItemModifiersDef pack = def == null ? null : def.modifiers();
        return pack != null && pack.attributes() != null ? pack : null;
    }

    public static void repair(DataComponentMap.Builder builder, ItemModifiersDef def) {
        if (def.repairable() == null) { return; }
        if (!def.repairable()) {
            builder.set(DataComponents.REPAIRABLE, null);
            return;
        }
        ItemMatch with = ItemMatch.parse(def.source(), def.repairWith());
        HolderSet<Item> items = with == null ? null : items(def, with);
        if (items != null) { builder.set(DataComponents.REPAIRABLE, new Repairable(items)); }
    }

    @Nullable private static HolderSet<Item> items(ItemModifiersDef def, ItemMatch with) {
        if (with.tag() != null) {
            Optional<HolderSet.Named<Item>> named = BuiltInRegistries.ITEM.get(with.tag());
            if (named.isEmpty()) { ContentLog.LOGGER.error("{} repairs with the item tag {}, which does not exist, so repair is left as it is", def.source(), with.tag().location()); }
            return named.orElse(null);
        }
        if (with.item() != null) { return HolderSet.direct(ItemHolders.of(with.item())); }
        List<Holder<Item>> all = BuiltInRegistries.ITEM.listElements().map(each -> (Holder<Item>) each).toList();
        return HolderSet.direct(all);
    }
}
