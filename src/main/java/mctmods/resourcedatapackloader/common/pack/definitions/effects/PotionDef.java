package mctmods.resourcedatapackloader.common.pack.definitions.effects;

import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public record PotionDef(Identifier key, String name, boolean badEffect, boolean beneficial, int liquidColor, int iconX, int iconY, String iconTexture, boolean instant, List<AttributeDef> attributes, List<String> requires, @Nullable TickDamage tickDamage, float breakSpeed, float jump, boolean blocksSprint, boolean noAI) {
    public record TickDamage(float amount, float perAmplifier, int every, boolean halvesPerAmplifier, String damageType, float fireImmuneMultiplier, boolean ignoresHurtTime) {}
}
