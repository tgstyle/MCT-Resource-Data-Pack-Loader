package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class RarityRules {
    private static final Map<Item, List<ItemTraitsDef.RarityRule>> PACK = new IdentityHashMap<>();
    private static final Map<Item, List<ItemTraitsDef.RarityRule>> OVERRIDES = new IdentityHashMap<>();
    private static volatile Map<Item, List<ItemTraitsDef.RarityRule>> active = Collections.emptyMap();
    private static final Set<Item> PLAIN = Collections.newSetFromMap(new IdentityHashMap<>());
    private static volatile Set<Item> fixed = Collections.emptySet();
    private static final Map<Item, TextColor> TINTS = new IdentityHashMap<>();
    private static volatile Map<Item, TextColor> tinted = Collections.emptyMap();

    private RarityRules() {}

    public static void clear() {
        PACK.clear();
        OVERRIDES.clear();
        PLAIN.clear();
        TINTS.clear();
    }

    public static void pack(Item item, @Nullable ItemTraitsDef def) {
        if (def == null) { return; }
        if (def.rarity() != null) { PLAIN.add(item); }
        if (def.color() != null) { TINTS.put(item, def.color()); }
        if (!def.rarityWhen().isEmpty()) { PACK.put(item, def.rarityWhen()); }
    }

    public static void override(Item item, @Nullable ItemTraitsDef def) {
        if (def == null) { return; }
        if (def.rarity() != null) {
            PLAIN.add(item);
            if (def.color() == null) { TINTS.remove(item); }
            else { TINTS.put(item, def.color()); }
        }
        if (!def.rarityWhen().isEmpty()) { OVERRIDES.merge(item, def.rarityWhen(), (before, after) -> joined(after, before)); }
    }

    public static void keep(Item item) { PLAIN.add(item); }

    public static void publish() {
        Map<Item, List<ItemTraitsDef.RarityRule>> next = new IdentityHashMap<>(OVERRIDES);
        PACK.forEach((item, rules) -> next.merge(item, rules, RarityRules::joined));
        active = next.isEmpty() ? Collections.emptyMap() : next;
        tinted = TINTS.isEmpty() ? Collections.emptyMap() : new IdentityHashMap<>(TINTS);
        if (PLAIN.isEmpty()) {
            fixed = Collections.emptySet();
            return;
        }
        Set<Item> plain = Collections.newSetFromMap(new IdentityHashMap<>());
        plain.addAll(PLAIN);
        fixed = plain;
    }

    public static boolean plain(Item item) {
        Set<Item> held = fixed;
        return !held.isEmpty() && held.contains(item);
    }

    @Nullable public static TextColor color(ItemStack stack) {
        ItemTraitsDef.RarityRule rule = matched(stack);
        if (rule != null) { return rule.color(); }
        Map<Item, TextColor> held = tinted;
        return held.isEmpty() || Objects.nonNull(stack.getComponentsPatch().get(DataComponents.RARITY)) ? null : held.get(stack.getItem());
    }

    @Nullable public static ItemTraitsDef.RarityRule matched(ItemStack stack) {
        Map<Item, List<ItemTraitsDef.RarityRule>> held = active;
        if (held.isEmpty()) { return null; }
        List<ItemTraitsDef.RarityRule> rules = held.get(stack.getItem());
        if (rules == null || Objects.nonNull(stack.getComponentsPatch().get(DataComponents.RARITY))) { return null; }
        for (ItemTraitsDef.RarityRule rule : rules) {
            if (rule.matches(stack)) { return rule; }
        }
        return null;
    }

    private static List<ItemTraitsDef.RarityRule> joined(List<ItemTraitsDef.RarityRule> first, List<ItemTraitsDef.RarityRule> then) {
        List<ItemTraitsDef.RarityRule> all = new ArrayList<>(first);
        all.addAll(then);
        return all;
    }
}
