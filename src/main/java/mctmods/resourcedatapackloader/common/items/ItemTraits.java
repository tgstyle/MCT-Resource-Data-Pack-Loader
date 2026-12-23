package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public final class ItemTraits {
    private static final Map<Item, ItemTraitsDef> PACK = new IdentityHashMap<>();
    private static final Map<Item, ItemTraitsDef> OVERRIDES = new IdentityHashMap<>();
    private static final Set<Item> PLAIN = Collections.newSetFromMap(new IdentityHashMap<>());

    private ItemTraits() {}

    public static void index(Item item, @Nullable ItemTraitsDef def) {
        if (def != null) { PACK.put(item, def); }
    }

    public static void keep(Item item) { PLAIN.add(item); }

    public static void override(Item item, ItemTraitsDef def) { OVERRIDES.merge(item, def, ItemTraits::layer); }

    private static ItemTraitsDef layer(ItemTraitsDef before, ItemTraitsDef after) {
        List<ItemTraitsDef.RarityRule> rules = new ArrayList<>(after.rarityWhen());
        rules.addAll(before.rarityWhen());
        return new ItemTraitsDef(after.fireResistant() != null ? after.fireResistant() : before.fireResistant(), after.rarity() != null ? after.rarity() : before.rarity(), List.copyOf(rules),
                after.glint() != null ? after.glint() : before.glint(), after.enchantability() != null ? after.enchantability() : before.enchantability(), after.full3d() != null ? after.full3d() : before.full3d());
    }

    public static void clearOverrides() { OVERRIDES.clear(); }

    @Nullable public static Rarity rarity(ItemStack stack) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty() && PLAIN.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(stack.getItem());
        ItemTraitsDef pack = PACK.get(stack.getItem());
        Rarity matched = whenMatched(over, stack);
        if (matched == null) { matched = whenMatched(pack, stack); }
        if (matched != null) { return matched; }
        if (over != null && over.rarity() != null) { return over.rarity(); }
        if (pack != null && pack.rarity() != null) { return pack.rarity(); }
        return PLAIN.contains(stack.getItem()) ? stack.getItem().rarity : null;
    }

    @Nullable private static Rarity whenMatched(@Nullable ItemTraitsDef def, ItemStack stack) {
        if (def == null) { return null; }
        for (ItemTraitsDef.RarityRule rule : def.rarityWhen()) {
            if (rule.matches(stack)) { return rule.rarity(); }
        }
        return null;
    }

    @Nullable public static Boolean glint(Item item) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(item);
        if (over != null && over.glint() != null) { return over.glint(); }
        ItemTraitsDef pack = PACK.get(item);
        return pack == null ? null : pack.glint();
    }

    @Nullable public static Integer enchantability(Item item) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(item);
        if (over != null && over.enchantability() != null) { return over.enchantability(); }
        ItemTraitsDef pack = PACK.get(item);
        return pack == null ? null : pack.enchantability();
    }
}
