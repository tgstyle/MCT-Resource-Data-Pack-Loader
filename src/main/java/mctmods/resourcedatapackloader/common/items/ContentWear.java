package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.WearDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.entity.ItemPull;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = ResourceDataPackLoader.MOD_ID) public final class ContentWear {
    private ContentWear() {}

    @Nullable private static WearDef wear(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ItemDef def = ContentRegistry.itemDef(stack.getItem());
        return def == null ? null : def.wear;
    }

    @SubscribeEvent public static void onFall(LivingFallEvent event) {
        WearDef boots = wear(event.getEntityLiving().getItemStackFromSlot(EntityEquipmentSlot.FEET));
        if (boots != null && boots.fallImmune) { event.setCanceled(true); }
    }

    @SubscribeEvent public static void onHurt(LivingHurtEvent event) {
        if (!event.getSource().isExplosion()) { return; }
        float share = 0.0F;
        for (ItemStack stack : event.getEntityLiving().getArmorInventoryList()) {
            WearDef wear = wear(stack);
            if (wear != null) { share += wear.explosionResistance; }
        }
        if (share > 0.0F) { event.setAmount(event.getAmount() * (1.0F - Math.min(1.0F, share))); }
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player.world.isRemote || player.isSpectator()) { return; }
        for (ItemStack stack : player.getArmorInventoryList()) { pull(player, stack); }
        ItemStack held = player.getHeldItemMainhand();
        if (!(held.getItem() instanceof ItemArmor)) { pull(player, held); }
    }

    private static void pull(EntityPlayer player, ItemStack stack) {
        WearDef wear = wear(stack);
        if (wear != null && wear.attracts()) { ItemPull.pull(player, wear.attractRadius, wear.attractStrength); }
    }
}
