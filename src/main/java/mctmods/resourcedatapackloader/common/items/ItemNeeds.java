package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ItemNeeds {
    private ItemNeeds() {}

    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (refuses(event.getEntity(), event.getItemStack())) { event.setCanceled(true); }
    }

    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (refuses(event.getEntity(), event.getItemStack())) { event.setCanceled(true); }
    }

    public static void onAttack(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (refuses(player, player.getMainHandItem())) { event.setCanceled(true); }
    }

    private static boolean refuses(Player who, ItemStack held) {
        if (held.isEmpty() || !(who instanceof ServerPlayer player)) { return false; }
        ItemDef def = ContentRegistry.itemDef(BuiltInRegistries.ITEM.getKey(held.getItem()));
        if (def == null || def.needs() == null || def.needs().met(player)) { return false; }
        player.displayClientMessage(Says.marked(Lang.tr(player, "rdpl.item.needs", held.getHoverName().getString()), ChatFormatting.RED), true);
        return true;
    }
}
