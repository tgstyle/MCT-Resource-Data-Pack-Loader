package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.anvils.AnvilMath;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.util.ItemMatch;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.Constants;

public final class ItemModifiers {
    private static final String STACK_MODIFIERS = "AttributeModifiers";
    private static final String MODIFIER_NAME = "rdpl item attribute";
    private static final double VANILLA_UNIT = 0.25D;
    private static final Map<Item, ItemModifiersDef> PACK = new IdentityHashMap<>();
    private static final Map<Item, ItemModifiersDef> OVERRIDES = new IdentityHashMap<>();
    private static final Map<Item, Optional<AnvilMath.Rule>> RULES = new ConcurrentHashMap<>();

    private ItemModifiers() {}

    public static void index(Item item, @Nullable ItemModifiersDef def) {
        if (def != null) { PACK.put(item, def); }
    }

    public static void override(Item item, ItemModifiersDef def) {
        OVERRIDES.merge(item, def, ItemModifiers::layer);
        RULES.remove(item);
    }

    private static ItemModifiersDef layer(ItemModifiersDef before, ItemModifiersDef after) {
        ItemModifiersDef repair = after.repairable != null ? after : before;
        return new ItemModifiersDef(repair.source, after.attributes != null ? after.attributes : before.attributes, repair.repairable, repair.repairWith);
    }

    public static void clearOverrides() {
        OVERRIDES.clear();
        RULES.clear();
    }

    public static boolean repairs() { return anyRepair(PACK.values()) || anyRepair(OVERRIDES.values()); }

    private static boolean anyRepair(Collection<ItemModifiersDef> defs) {
        for (ItemModifiersDef def : defs) {
            if (def.repairable != null) { return true; }
        }
        return false;
    }

    @Nullable public static Multimap<String, AttributeModifier> attributes(ItemStack stack, EntityEquipmentSlot slot, Multimap<String, AttributeModifier> base) {
        if (stack.isEmpty() || (PACK.isEmpty() && OVERRIDES.isEmpty())) { return null; }
        List<ItemModifiersDef.Bonus> bonuses = bonuses(stack.getItem());
        if (bonuses == null || bonuses.isEmpty()) { return null; }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.hasKey(STACK_MODIFIERS, Constants.NBT.TAG_LIST)) { return null; }
        Multimap<String, AttributeModifier> merged = null;
        for (ItemModifiersDef.Bonus bonus : bonuses) {
            EntityEquipmentSlot at = bonus.slot != null ? bonus.slot : EntityLiving.getSlotForItemStack(stack);
            if (at != slot) { continue; }
            if (merged == null) { merged = HashMultimap.create(base); }
            merged.put(bonus.attribute, new AttributeModifier(bonus.id(slot), MODIFIER_NAME, bonus.amount, bonus.operation).setSaved(false));
        }
        return merged;
    }

    @Nullable private static List<ItemModifiersDef.Bonus> bonuses(Item item) {
        ItemModifiersDef over = OVERRIDES.get(item);
        if (over != null && over.attributes != null) { return over.attributes; }
        ItemModifiersDef pack = PACK.get(item);
        return pack == null ? null : pack.attributes;
    }

    @Nullable public static AnvilMath.Rule repairRule(Item item) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        return RULES.computeIfAbsent(item, each -> Optional.ofNullable(rule(repairDef(each)))).orElse(null);
    }

    @Nullable private static ItemModifiersDef repairDef(Item item) {
        ItemModifiersDef over = OVERRIDES.get(item);
        if (over != null && over.repairable != null) { return over; }
        ItemModifiersDef pack = PACK.get(item);
        return pack != null && pack.repairable != null ? pack : null;
    }

    @Nullable private static AnvilMath.Rule rule(@Nullable ItemModifiersDef def) {
        if (def == null || def.repairable == null) { return null; }
        if (Boolean.FALSE.equals(def.repairable)) { return rule(null, false); }
        ItemMatch with = ItemMatch.parse(def.source, def.repairWith);
        return with == null ? null : rule(with, true);
    }

    private static AnvilMath.Rule rule(@Nullable ItemMatch with, boolean repair) { return new AnvilMath.Rule(with, VANILLA_UNIT, AnvilMath.VANILLA_COST, AnvilMath.VANILLA_COST, AnvilMath.VANILLA_COST, AnvilMath.VANILLA_GROWTH, repair, true); }
}
