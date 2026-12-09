package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.anvils.AnvilMath;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ItemMatch;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

public final class ItemModifiers {
    private static final double VANILLA_UNIT = 0.25D;
    private static final Map<Item, ItemModifiersDef> OVERRIDES = new IdentityHashMap<>();
    private static final Map<Item, Optional<AnvilMath.Rule>> RULES = new ConcurrentHashMap<>();

    private ItemModifiers() {}

    public static void override(Item item, ItemModifiersDef def) {
        OVERRIDES.merge(item, def, ItemModifiers::layer);
        RULES.remove(item);
    }

    private static ItemModifiersDef layer(ItemModifiersDef before, ItemModifiersDef after) {
        ItemModifiersDef repair = after.repairable() != null ? after : before;
        return new ItemModifiersDef(repair.source(), after.attributes() != null ? after.attributes() : before.attributes(), repair.repairable(), repair.repairWith());
    }

    public static void clearOverrides() {
        OVERRIDES.clear();
        RULES.clear();
    }

    public static void onModifiers(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty() || event.getDefaultModifiers() != stack.getItem().components().getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY)) { return; }
        ItemModifiersDef def = attributeDef(stack.getItem());
        if (def == null || def.attributes() == null) { return; }
        Equipable equipable = Equipable.get(stack);
        EquipmentSlotGroup natural = equipable == null ? EquipmentSlotGroup.MAINHAND : EquipmentSlotGroup.bySlot(equipable.getEquipmentSlot());
        for (ItemModifiersDef.Bonus bonus : def.attributes()) {
            EquipmentSlotGroup at = bonus.slot() != null ? bonus.slot() : natural;
            event.addModifier(bonus.attribute(), new AttributeModifier(bonus.id(at), bonus.amount(), bonus.operation()), at);
        }
    }

    @Nullable private static ItemModifiersDef attributeDef(Item item) {
        ItemModifiersDef over = OVERRIDES.get(item);
        if (over != null && over.attributes() != null) { return over; }
        ItemModifiersDef pack = pack(item);
        return pack != null && pack.attributes() != null ? pack : null;
    }

    @Nullable private static ItemModifiersDef pack(Item item) {
        ItemDef def = ContentRegistry.itemDef(BuiltInRegistries.ITEM.getKey(item));
        return def == null ? null : def.modifiers();
    }

    @Nullable public static AnvilMath.Rule repairRule(Item item) { return RULES.computeIfAbsent(item, each -> Optional.ofNullable(rule(repairDef(each)))).orElse(null); }

    @Nullable private static ItemModifiersDef repairDef(Item item) {
        ItemModifiersDef over = OVERRIDES.get(item);
        if (over != null && over.repairable() != null) { return over; }
        ItemModifiersDef pack = pack(item);
        return pack != null && pack.repairable() != null ? pack : null;
    }

    @Nullable private static AnvilMath.Rule rule(@Nullable ItemModifiersDef def) {
        if (def == null || def.repairable() == null) { return null; }
        if (Boolean.FALSE.equals(def.repairable())) { return rule(null, false); }
        ItemMatch with = ItemMatch.parse(def.source(), def.repairWith());
        return with == null ? null : rule(with, true);
    }

    private static AnvilMath.Rule rule(@Nullable ItemMatch with, boolean repair) { return new AnvilMath.Rule(with, VANILLA_UNIT, AnvilMath.VANILLA_COST, AnvilMath.VANILLA_COST, AnvilMath.VANILLA_COST, AnvilMath.VANILLA_GROWTH, repair, true); }
}
