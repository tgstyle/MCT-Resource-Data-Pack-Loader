package mctmods.resourcedatapackloader.common.enchantments;

import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class EnchantmentEvents {
    private EnchantmentEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGHEST) public static void attack(AttackEntityEvent event) { EnchantmentWorld.set(event.getEntityPlayer().world); }

    @SubscribeEvent(priority = EventPriority.HIGHEST) public static void hurt(LivingHurtEvent event) {
        EntityLivingBase wearer = event.getEntityLiving();
        EnchantmentWorld.set(wearer.world);
        float share = ContentEnchantment.armorShare(wearer, event.getSource());
        if (share > 0.0F) { event.setAmount(event.getAmount() * (1.0F - share)); }
    }

    @SubscribeEvent public static void serverTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { EnchantmentWorld.clear(); }
    }

    @SubscribeEvent public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { EnchantmentWorld.clear(); }
    }

    @SubscribeEvent public static void playerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.player.world.isRemote) { ContentEnchantment.pullFor(event.player); }
    }
}
