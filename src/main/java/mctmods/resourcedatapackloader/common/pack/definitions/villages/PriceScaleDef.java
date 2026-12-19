package mctmods.resourcedatapackloader.common.pack.definitions.villages;


public record PriceScaleDef(String objective, float perPoint, float min, float max) {
    public int apply(int count, int score, int stackLimit) { return Math.clamp(Math.round(count * Math.clamp(1.0F + score * perPoint, min, max)), 1, stackLimit); }
}
