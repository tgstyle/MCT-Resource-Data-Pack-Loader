package mctmods.resourcedatapackloader.common.pack.definitions.items;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class WearDef {
    public final boolean fallImmune;
    public final float explosionResistance;
    public final float knockbackResistance;
    public final double attractRadius;
    public final double attractStrength;
    @Nullable public final ResourceLocation heldSound;

    public WearDef(boolean fallImmune, float explosionResistance, float knockbackResistance, double attractRadius, double attractStrength, @Nullable ResourceLocation heldSound) {
        this.heldSound = heldSound;
        this.fallImmune = fallImmune;
        this.explosionResistance = explosionResistance;
        this.knockbackResistance = knockbackResistance;
        this.attractRadius = attractRadius;
        this.attractStrength = attractStrength;
    }

    public boolean attracts() { return attractStrength > 0.0D; }
}
