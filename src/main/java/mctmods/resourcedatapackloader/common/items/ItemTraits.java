package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import java.util.IdentityHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ItemTraits {
    private static final Map<Item, ItemTraitsDef> PACK = new IdentityHashMap<>();
    private static final Map<Item, ItemTraitsDef> OVERRIDES = new IdentityHashMap<>();

    private ItemTraits() {}

    public static void index(Item item, @Nullable ItemTraitsDef def) {
        if (def != null) { PACK.put(item, def); }
    }

    public static void override(Item item, ItemTraitsDef def) { OVERRIDES.merge(item, def, ItemTraits::layer); }

    private static ItemTraitsDef layer(ItemTraitsDef before, ItemTraitsDef after) { return new ItemTraitsDef(after.fireResistant != null ? after.fireResistant : before.fireResistant, after.rarity != null ? after.rarity : before.rarity); }

    public static void clearOverrides() { OVERRIDES.clear(); }

    @Nullable public static EnumRarity rarity(Item item) {
        if (PACK.isEmpty() && OVERRIDES.isEmpty()) { return null; }
        ItemTraitsDef over = OVERRIDES.get(item);
        if (over != null && over.rarity != null) { return over.rarity; }
        ItemTraitsDef pack = PACK.get(item);
        return pack == null ? null : pack.rarity;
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
