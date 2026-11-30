package mctmods.resourcedatapackloader.common.enchantments;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;

public final class EnchantmentEvents {
    private EnchantmentEvents() {}

    public static void attack(AttackEntityEvent event) { EnchantmentWorld.set(event.getEntity().level()); }

    public static void hurt(LivingHurtEvent event) {
        LivingEntity wearer = event.getEntity();
        EnchantmentWorld.set(wearer.level());
        float share = ContentEnchantment.armorShare(wearer, event.getSource());
        if (share > 0.0F) { event.setAmount(event.getAmount() * (1.0F - share)); }
    }

    public static void serverTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { EnchantmentWorld.clear(); }
    }

    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { EnchantmentWorld.clear(); }
    }

    public static void playerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.player.level().isClientSide) { ContentEnchantment.pullFor(event.player); }
    }
}
