package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;
import javax.annotation.Nullable;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;

public final class PotionBehaviors {
    private static final String FROZEN = "rdpl_potion_noai";
    private static final List<ContentPotion> BREAKING = new ArrayList<>();
    private static final List<ContentPotion> JUMPING = new ArrayList<>();
    private static final List<ContentPotion> SPRINTING = new ArrayList<>();

    private PotionBehaviors() {}

    static void add(ContentPotion potion) {
        PotionDef def = potion.def();
        if (def.breakSpeed() != 1.0F) { BREAKING.add(potion); }
        if (def.jump() != 1.0F) { JUMPING.add(potion); }
        if (def.blocksSprint()) { SPRINTING.add(potion); }
    }

    public static boolean blocksSprint(Player player) {
        for (ContentPotion potion : SPRINTING) {
            if (player.hasEffect(potion)) { return true; }
        }
        return false;
    }

    static void freeze(LivingEntity living) {
        if (!(living instanceof Mob mob) || living.level().isClientSide) { return; }
        if (!mob.getTags().contains(FROZEN) && (mob.isNoAi() || !mob.addTag(FROZEN))) { return; }
        mob.setNoAi(true);
    }

    static void thaw(LivingEntity living, @Nullable ContentPotion ending) {
        if (!(living instanceof Mob mob) || living.level().isClientSide || !living.getTags().contains(FROZEN) || frozenBesides(living, ending)) { return; }
        living.removeTag(FROZEN);
        mob.setNoAi(false);
    }

    private static boolean frozenBesides(LivingEntity living, @Nullable ContentPotion ending) {
        for (MobEffectInstance effect : living.getActiveEffects()) {
            if (effect.getEffect() != ending && effect.getEffect() instanceof ContentPotion potion && potion.def().noAI()) { return true; }
        }
        return false;
    }

    private static float scale(LivingEntity living, List<ContentPotion> potions, ToDoubleFunction<PotionDef> factor) {
        float scale = 1.0F;
        for (ContentPotion potion : potions) {
            MobEffectInstance effect = living.getEffect(potion);
            if (effect != null) { scale *= (float) Math.pow(factor.applyAsDouble(potion.def()), effect.getAmplifier() + 1); }
        }
        return scale;
    }

    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (BREAKING.isEmpty()) { return; }
        float scale = scale(event.getEntity(), BREAKING, PotionDef::breakSpeed);
        if (scale != 1.0F) { event.setNewSpeed(event.getNewSpeed() * scale); }
    }

    public static void onJump(LivingEvent.LivingJumpEvent event) {
        if (JUMPING.isEmpty()) { return; }
        LivingEntity living = event.getEntity();
        float scale = scale(living, JUMPING, PotionDef::jump);
        if (scale == 1.0F) { return; }
        Vec3 motion = living.getDeltaMovement();
        living.setDeltaMovement(motion.x, motion.y * scale, motion.z);
    }

    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (SPRINTING.isEmpty() || event.phase != TickEvent.Phase.END || !event.player.isSprinting()) { return; }
        if (blocksSprint(event.player)) { event.player.setSprinting(false); }
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof LivingEntity living && entity.getTags().contains(FROZEN)) { thaw(living, null); }
    }
}
