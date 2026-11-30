package mctmods.resourcedatapackloader.common.pack.definitions.effects;

import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class PotionDef {
    public final ResourceLocation registryName;
    public final String name;
    public final boolean badEffect;
    public final boolean beneficial;
    public final int liquidColor;
    public final int iconX;
    public final int iconY;
    public final String iconTexture;
    public final boolean instant;
    public final double effectiveness;
    public final List<AttributeDef> attributes;
    public final List<String> requires;
    @Nullable public final TickDamage tickDamage;
    public final float breakSpeed;
    public final float jump;
    public final boolean blocksSprint;
    public final boolean noAI;

    public PotionDef(ResourceLocation registryName, String name, boolean badEffect, boolean beneficial, int liquidColor, int iconX, int iconY, String iconTexture, boolean instant, double effectiveness, List<AttributeDef> attributes, List<String> requires, @Nullable TickDamage tickDamage, float breakSpeed, float jump, boolean blocksSprint, boolean noAI) {
        this.registryName = registryName;
        this.name = name;
        this.badEffect = badEffect;
        this.beneficial = beneficial;
        this.liquidColor = liquidColor;
        this.iconX = iconX;
        this.iconY = iconY;
        this.iconTexture = iconTexture;
        this.instant = instant;
        this.effectiveness = effectiveness;
        this.attributes = attributes;
        this.requires = requires;
        this.tickDamage = tickDamage;
        this.breakSpeed = breakSpeed;
        this.jump = jump;
        this.blocksSprint = blocksSprint;
        this.noAI = noAI;
    }

    public static final class TickDamage {
        public final float amount;
        public final float perAmplifier;
        public final int every;
        public final boolean halvesPerAmplifier;
        public final String damageType;
        public final float fireImmuneMultiplier;
        public final boolean ignoresHurtTime;

        public TickDamage(float amount, float perAmplifier, int every, boolean halvesPerAmplifier, String damageType, float fireImmuneMultiplier, boolean ignoresHurtTime) {
            this.amount = amount;
            this.perAmplifier = perAmplifier;
            this.every = every;
            this.halvesPerAmplifier = halvesPerAmplifier;
            this.damageType = damageType;
            this.fireImmuneMultiplier = fireImmuneMultiplier;
            this.ignoresHurtTime = ignoresHurtTime;
        }
    }
}
