package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class PotionBehaviors {
    private static final String FROZEN = "rdpl_potion_noai";
    private static final List<ContentPotion> BREAKING = new ArrayList<>();
    private static final List<ContentPotion> JUMPING = new ArrayList<>();
    private static final List<ContentPotion> SPRINTING = new ArrayList<>();

    private PotionBehaviors() {}

    static void add(ContentPotion potion) {
        PotionDef def = potion.def();
        if (def.breakSpeed != 1.0F) { BREAKING.add(potion); }
        if (def.jump != 1.0F) { JUMPING.add(potion); }
        if (def.blocksSprint) { SPRINTING.add(potion); }
    }

    public static boolean blocksSprint(EntityPlayer player) {
        for (ContentPotion potion : SPRINTING) {
            if (player.isPotionActive(potion)) { return true; }
        }
        return false;
    }

    static void freeze(EntityLivingBase living) {
        if (!(living instanceof EntityLiving) || living.world.isRemote) { return; }
        EntityLiving mob = (EntityLiving) living;
        if (!mob.getTags().contains(FROZEN) && (mob.isAIDisabled() || !mob.addTag(FROZEN))) { return; }
        mob.setNoAI(true);
    }

    static void thaw(EntityLivingBase living, @Nullable ContentPotion ending) {
        if (!(living instanceof EntityLiving) || living.world.isRemote || !living.getTags().contains(FROZEN) || frozenBesides(living, ending)) { return; }
        living.removeTag(FROZEN);
        ((EntityLiving) living).setNoAI(false);
    }

    private static boolean frozenBesides(EntityLivingBase living, @Nullable ContentPotion ending) {
        for (PotionEffect effect : living.getActivePotionEffects()) {
            if (effect.getPotion() != ending && effect.getPotion() instanceof ContentPotion && ((ContentPotion) effect.getPotion()).def().noAI) { return true; }
        }
        return false;
    }

    private static float scale(EntityLivingBase living, List<ContentPotion> potions, ToDoubleFunction<PotionDef> factor) {
        float scale = 1.0F;
        for (ContentPotion potion : potions) {
            PotionEffect effect = living.getActivePotionEffect(potion);
            if (effect != null) { scale *= (float) Math.pow(factor.applyAsDouble(potion.def()), effect.getAmplifier() + 1); }
        }
        return scale;
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (BREAKING.isEmpty()) { return; }
        float scale = scale(event.getEntityPlayer(), BREAKING, def -> def.breakSpeed);
        if (scale != 1.0F) { event.setNewSpeed(event.getNewSpeed() * scale); }
    }

    @SubscribeEvent public static void onJump(LivingEvent.LivingJumpEvent event) {
        if (JUMPING.isEmpty()) { return; }
        float scale = scale(event.getEntityLiving(), JUMPING, def -> def.jump);
        if (scale != 1.0F) { event.getEntityLiving().motionY *= scale; }
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (SPRINTING.isEmpty() || event.phase != TickEvent.Phase.END || !event.player.isSprinting()) { return; }
        if (blocksSprint(event.player)) { event.player.setSprinting(false); }
    }

    @SubscribeEvent public static void onJoin(EntityJoinWorldEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof EntityLivingBase && entity.getTags().contains(FROZEN)) { thaw((EntityLivingBase) entity, null); }
    }
}
