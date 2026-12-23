package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IRarity;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ItemTraits {
    private static final Map<Item, ItemTraitsDef> PACK = new IdentityHashMap<>();
    private static final Map<Item, ItemTraitsDef> OVERRIDES = new IdentityHashMap<>();

    private ItemTraits() {}

    public static void index(Item item, @Nullable ItemTraitsDef def) {
        if (def == null) { return; }
        PACK.put(item, def);
        if (def.full3d != null) { item.bFull3D = def.full3d; }
    }

    public static void override(Item item, ItemTraitsDef def) {
        OVERRIDES.merge(item, def, ItemTraits::layer);
        if (def.full3d != null) { item.bFull3D = def.full3d; }
    }

    private static ItemTraitsDef layer(ItemTraitsDef before, ItemTraitsDef after) {
        List<ItemTraitsDef.RarityRule> rules = new ArrayList<>(after.rarityWhen);
        rules.addAll(before.rarityWhen);
        return new ItemTraitsDef(after.fireResistant != null ? after.fireResistant : before.fireResistant, after.rarity != null ? after.rarity : before.rarity, rules,
                after.glint != null ? after.glint : before.glint, after.enchantability != null ? after.enchantability : before.enchantability, after.full3d != null ? after.full3d : before.full3d);
    }

    public static void clearOverrides() { OVERRIDES.clear(); }

    @Nullable public static IRarity rarity(Item item, ItemStack stack) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(item);
        ItemTraitsDef pack = PACK.get(item);
        IRarity matched = over == null ? null : whenMatched(over, stack);
        if (matched == null && pack != null) { matched = whenMatched(pack, stack); }
        if (matched != null) { return matched; }
        if (over != null && over.rarity != null) { return over.rarity; }
        return pack == null ? null : pack.rarity;
    }

    @Nullable private static IRarity whenMatched(ItemTraitsDef def, ItemStack stack) {
        for (ItemTraitsDef.RarityRule rule : def.rarityWhen) {
            if (rule.matches(stack)) { return rule.rarity; }
        }
        return null;
    }

    @Nullable public static Boolean glint(Item item) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(item);
        if (over != null && over.glint != null) { return over.glint; }
        ItemTraitsDef pack = PACK.get(item);
        return pack == null ? null : pack.glint;
    }

    @Nullable public static Integer enchantability(Item item) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(item);
        if (over != null && over.enchantability != null) { return over.enchantability; }
        ItemTraitsDef pack = PACK.get(item);
        return pack == null ? null : pack.enchantability;
    }

    private static boolean fireResistant(Item item) {
        ItemTraitsDef over = OVERRIDES.get(item);
        if (over != null && over.fireResistant != null) { return over.fireResistant; }
        ItemTraitsDef pack = PACK.get(item);
        return pack != null && Boolean.TRUE.equals(pack.fireResistant);
    }

    @SubscribeEvent public static void onJoin(EntityJoinWorldEvent event) {
        Entity entity = event.getEntity();
        if (!(entity instanceof EntityItem) || (PACK.isEmpty() && OVERRIDES.isEmpty())) { return; }
        ItemStack stack = ((EntityItem) entity).getItem();
        if (!stack.isEmpty() && fireResistant(stack.getItem())) { entity.isImmuneToFire = true; }
    }
}
