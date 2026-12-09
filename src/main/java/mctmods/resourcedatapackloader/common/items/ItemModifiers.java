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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ItemAttributeModifierEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ItemModifiers {
    private static final double VANILLA_UNIT = 0.25D;
    private static final String MODIFIER_NAME = "RDPL item attribute";
    private static final String STACK_MODIFIERS = "AttributeModifiers";
    private static final int LIST_TAG = 9;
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
        if (stack.isEmpty() || stack.getTag() != null && stack.getTag().contains(STACK_MODIFIERS, LIST_TAG)) { return; }
        ItemModifiersDef def = attributeDef(stack.getItem());
        if (def == null || def.attributes() == null) { return; }
        Equipable equipable = Equipable.get(stack);
        EquipmentSlot natural = equipable == null ? EquipmentSlot.MAINHAND : equipable.getEquipmentSlot();
        for (ItemModifiersDef.Bonus bonus : def.attributes()) {
            EquipmentSlot at = bonus.slot() != null ? bonus.slot() : natural;
            if (at == event.getSlotType()) { event.addModifier(bonus.attribute(), new AttributeModifier(bonus.id(at), MODIFIER_NAME, bonus.amount(), bonus.operation())); }
        }
    }

    @Nullable private static ItemModifiersDef attributeDef(Item item) {
        ItemModifiersDef over = OVERRIDES.get(item);
        if (over != null && over.attributes() != null) { return over; }
        ItemModifiersDef pack = pack(item);
        return pack != null && pack.attributes() != null ? pack : null;
    }

    @Nullable private static ItemModifiersDef pack(Item item) {
        ItemDef def = ContentRegistry.itemDef(ForgeRegistries.ITEMS.getKey(item));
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
