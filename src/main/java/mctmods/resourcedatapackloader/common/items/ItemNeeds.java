package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ResourceDataPackLoader.MOD_ID) public final class ItemNeeds {
    private ItemNeeds() {}

    @SubscribeEvent public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (refuses(event.getEntityPlayer(), event.getItemStack())) { event.setCanceled(true); }
    }

    @SubscribeEvent public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (refuses(event.getEntityPlayer(), event.getItemStack())) { event.setCanceled(true); }
    }

    @SubscribeEvent public static void onAttack(AttackEntityEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (refuses(player, player.getHeldItemMainhand())) { event.setCanceled(true); }
    }

    private static boolean refuses(EntityPlayer player, ItemStack held) {
        ResourceLocation name = held.getItem().getRegistryName();
        if (held.isEmpty() || name == null || player.world.isRemote) { return false; }
        ItemDef def = ContentRegistry.itemDef(name);
        if (def == null || def.needs == null || def.needs.met(player)) { return false; }
        player.sendStatusMessage(Says.marked(Lang.tr(player, "rdpl.item.needs", held.getDisplayName()), TextFormatting.RED), true);
        return true;
    }
}
