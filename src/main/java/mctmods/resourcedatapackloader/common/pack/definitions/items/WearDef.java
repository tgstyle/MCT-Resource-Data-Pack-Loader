package mctmods.resourcedatapackloader.common.pack.definitions.items;

public record WearDef(boolean fallImmune, float explosionResistance, double attractRadius, double attractStrength) {
    public boolean attracts() { return attractStrength > 0.0D; }
}
