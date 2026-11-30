package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.entity.DamageSources;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import javax.annotation.Nonnull;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public final class ContentPotion extends MobEffect {
    private final PotionDef def;

    public ContentPotion(PotionDef def) {
        super(category(def), def.liquidColor());
        this.def = def;
        for (AttributeDef modifier : def.attributes()) {
            Attribute attribute = ContentAttributes.find(modifier.attribute(), def.key());
            if (attribute == null) { continue; }
            try { addAttributeModifier(attribute, modifier.uuid(), modifier.amount(), AttributeModifier.Operation.fromValue(modifier.operation())); }
            catch (IllegalArgumentException | ArrayIndexOutOfBoundsException ex) { ContentLog.LOGGER.error("Attribute modifier for {} has an unusable uuid '{}' or operation {}, skipping it", def.key(), modifier.uuid(), modifier.operation()); }
        }
    }

    private static MobEffectCategory category(PotionDef def) {
        if (def.badEffect()) { return MobEffectCategory.HARMFUL; }
        return def.beneficial() ? MobEffectCategory.BENEFICIAL : MobEffectCategory.NEUTRAL;
    }

    @Override public boolean isInstantenous() { return def.instant(); }

    @Override public boolean isDurationEffectTick(int duration, int amplifier) {
        PotionDef.TickDamage tick = def.tickDamage();
        if (tick == null) { return false; }
        int every = tick.halvesPerAmplifier() ? tick.every() >> Math.min(amplifier, 31) : tick.every();
        return every <= 0 || duration % every == 0;
    }

    @Override public void applyEffectTick(@Nonnull LivingEntity living, int amplifier) {
        PotionDef.TickDamage tick = def.tickDamage();
        if (tick == null || living.level().isClientSide) { return; }
        float amount = (tick.amount() + tick.perAmplifier() * amplifier) * (living.fireImmune() ? tick.fireImmuneMultiplier() : 1.0F);
        if (amount <= 0.0F) { return; }
        if (tick.ignoresHurtTime()) { living.invulnerableTime = 0; }
        living.hurt(DamageSources.source(living.level(), tick.damageType(), def.key().toString()), amount);
    }

    @Override public void addAttributeModifiers(@Nonnull LivingEntity living, @Nonnull AttributeMap attributes, int amplifier) {
        super.addAttributeModifiers(living, attributes, amplifier);
        if (def.noAI()) { PotionBehaviors.freeze(living); }
    }

    @Override public void removeAttributeModifiers(@Nonnull LivingEntity living, @Nonnull AttributeMap attributes, int amplifier) {
        super.removeAttributeModifiers(living, attributes, amplifier);
        if (def.noAI()) { PotionBehaviors.thaw(living, this); }
    }

    PotionDef def() { return def; }

    @Override @Nonnull public String getDescriptionId() { return def.name(); }
}
