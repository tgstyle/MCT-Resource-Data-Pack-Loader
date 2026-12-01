package mctmods.resourcedatapackloader.common.pack.definitions.sky;

public record VisitedChanceDef(String dimension, float dayChance, float nightChance) {
    public float chance(boolean day) { return day ? dayChance : nightChance; }
}
