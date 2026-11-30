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
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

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
            if (effect(player, potion) != null) { return true; }
        }
        return false;
    }

    @Nullable private static MobEffectInstance effect(LivingEntity living, ContentPotion potion) {
        for (MobEffectInstance each : living.getActiveEffects()) {
            if (each.getEffect().value() == potion) { return each; }
        }
        return null;
    }

    static void freeze(LivingEntity living) {
        if (!(living instanceof Mob mob) || living.level().isClientSide()) { return; }
        if (!mob.entityTags().contains(FROZEN) && (mob.isNoAi() || !mob.addTag(FROZEN))) { return; }
        mob.setNoAi(true);
    }

    static void thaw(LivingEntity living, @Nullable ContentPotion ending) {
        if (!(living instanceof Mob mob) || living.level().isClientSide() || !living.entityTags().contains(FROZEN) || frozenBesides(living, ending)) { return; }
        living.removeTag(FROZEN);
        mob.setNoAi(false);
    }

    private static boolean frozenBesides(LivingEntity living, @Nullable ContentPotion ending) {
        for (MobEffectInstance effect : living.getActiveEffects()) {
            if (effect.getEffect().value() != ending && effect.getEffect().value() instanceof ContentPotion potion && potion.def().noAI()) { return true; }
        }
        return false;
    }

    private static float scale(LivingEntity living, List<ContentPotion> potions, ToDoubleFunction<PotionDef> factor) {
        float scale = 1.0F;
        for (ContentPotion potion : potions) {
            MobEffectInstance effect = effect(living, potion);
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

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (SPRINTING.isEmpty() || !player.isSprinting()) { return; }
        if (blocksSprint(player)) { player.setSprinting(false); }
    }

    public static void onEffectRemove(MobEffectEvent.Remove event) {
        if (event.getEffect().value() instanceof ContentPotion potion && potion.def().noAI()) { thaw(event.getEntity(), potion); }
    }

    public static void onEffectExpired(MobEffectEvent.Expired event) {
        MobEffectInstance instance = event.getEffectInstance();
        if (instance != null && instance.getEffect().value() instanceof ContentPotion potion && potion.def().noAI()) { thaw(event.getEntity(), potion); }
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof LivingEntity living && entity.entityTags().contains(FROZEN)) { thaw(living, null); }
    }
}
