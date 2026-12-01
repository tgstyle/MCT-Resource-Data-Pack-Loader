package mctmods.resourcedatapackloader.common.pack.definitions.sky;

public final class VisitedChanceDef {
    public final String dimension;
    private final float dayChance;
    private final float nightChance;

    public VisitedChanceDef(String dimension, float dayChance, float nightChance) {
        this.dimension = dimension;
        this.dayChance = dayChance;
        this.nightChance = nightChance;
    }

    public float chance(boolean day) { return day ? dayChance : nightChance; }
}
