package mctmods.resourcedatapackloader.common.pack.definitions.items;

public final class WearDef {
    public final boolean fallImmune;
    public final float explosionResistance;
    public final double attractRadius;
    public final double attractStrength;

    public WearDef(boolean fallImmune, float explosionResistance, double attractRadius, double attractStrength) {
        this.fallImmune = fallImmune;
        this.explosionResistance = explosionResistance;
        this.attractRadius = attractRadius;
        this.attractStrength = attractStrength;
    }

    public boolean attracts() { return attractStrength > 0.0D; }
}
