package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.entity.DamageSources;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.Locale;
import javax.annotation.Nonnull;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public final class ContentPotion extends MobEffect {
    private final PotionDef def;

    public ContentPotion(PotionDef def) {
        super(category(def), def.liquidColor());
        this.def = def;
        for (AttributeDef modifier : def.attributes()) {
            Holder<Attribute> attribute = ContentAttributes.find(modifier.attribute(), def.key());
            if (attribute == null) { continue; }
            if (modifier.operation() < 0 || modifier.operation() >= AttributeModifier.Operation.values().length) {
                ContentLog.LOGGER.error("Attribute modifier for {} has an unusable operation {}, skipping it", def.key(), modifier.operation());
                continue;
            }
            Identifier id = modifierId(def, modifier);
            if (id == null) { continue; }
            addAttributeModifier(attribute, id, modifier.amount(), AttributeModifier.Operation.BY_ID.apply(modifier.operation()));
        }
    }

    private static Identifier modifierId(PotionDef def, AttributeDef modifier) {
        String path = def.key().getPath() + "/" + modifier.attribute().toLowerCase(Locale.ROOT).replace(':', '.');
        Identifier id = Identifier.tryBuild(def.key().getNamespace(), path);
        if (id == null) { ContentLog.LOGGER.error("Attribute modifier for {} on '{}' cannot be named, skipping it", def.key(), modifier.attribute()); }
        return id;
    }

    private static MobEffectCategory category(PotionDef def) {
        if (def.badEffect()) { return MobEffectCategory.HARMFUL; }
        return def.beneficial() ? MobEffectCategory.BENEFICIAL : MobEffectCategory.NEUTRAL;
    }

    @Override public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        PotionDef.TickDamage tick = def.tickDamage();
        if (tick == null) { return false; }
        int every = tick.halvesPerAmplifier() ? tick.every() >> Math.min(amplifier, 31) : tick.every();
        return every <= 0 || duration % every == 0;
    }

    @Override public boolean applyEffectTick(@Nonnull ServerLevel level, @Nonnull LivingEntity living, int amplifier) {
        PotionDef.TickDamage tick = def.tickDamage();
        if (tick == null) { return true; }
        float amount = (tick.amount() + tick.perAmplifier() * amplifier) * (living.fireImmune() ? tick.fireImmuneMultiplier() : 1.0F);
        if (amount <= 0.0F) { return true; }
        if (tick.ignoresHurtTime()) { LineCompat.clearDamageCooldown(living); }
        living.hurtServer(level, DamageSources.source(level, tick.damageType(), def.key().toString()), amount);
        return true;
    }

    @Override public void onEffectAdded(@Nonnull LivingEntity living, int amplifier) {
        super.onEffectAdded(living, amplifier);
        if (def.noAI()) { PotionBehaviors.freeze(living); }
    }

    PotionDef def() { return def; }

    @Override public boolean isInstantaneous() { return def.instant(); }

    @Override @Nonnull public String getDescriptionId() { return def.name(); }
}
