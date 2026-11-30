package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.WearDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.entity.ItemPull;

import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ContentWear {
    private ContentWear() {}

    @Nullable private static WearDef wear(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ItemDef def = ContentRegistry.itemDef(BuiltInRegistries.ITEM.getKey(stack.getItem()));
        return def == null ? null : def.wear();
    }

    public static void onFall(LivingFallEvent event) {
        WearDef boots = wear(event.getEntity().getItemBySlot(EquipmentSlot.FEET));
        if (boots != null && boots.fallImmune()) { event.setCanceled(true); }
    }

    public static void onHurt(LivingIncomingDamageEvent event) {
        if (!event.getSource().is(DamageTypeTags.IS_EXPLOSION)) { return; }
        float share = 0.0F;
        for (EquipmentSlot slot : EquipmentSlot.VALUES) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) { continue; }
            WearDef wear = wear(event.getEntity().getItemBySlot(slot));
            if (wear != null) { share += wear.explosionResistance(); }
        }
        if (share > 0.0F) { event.setAmount(event.getAmount() * (1.0F - Math.min(1.0F, share))); }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.isSpectator()) { return; }
        for (EquipmentSlot slot : EquipmentSlot.VALUES) {
            if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) { pull(player, player.getItemBySlot(slot)); }
        }
        ItemStack held = player.getMainHandItem();
        if (!isArmor(held)) { pull(player, held); }
    }

    private static boolean isArmor(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.slot().getType() == EquipmentSlot.Type.HUMANOID_ARMOR;
    }

    private static void pull(Player player, ItemStack stack) {
        WearDef wear = wear(stack);
        if (wear != null && wear.attracts()) { ItemPull.pull(player, wear.attractRadius(), wear.attractStrength()); }
    }
}
