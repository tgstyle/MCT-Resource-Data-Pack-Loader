package mctmods.resourcedatapackloader.common.pack.definitions.sky;

public final class SkyHazeDef {
    public final int auraColor;
    public final float auraSize;
    public final float auraHorizon;
    public final int lineCount;
    public final float lineStart;
    public final float lineLength;
    public final float lineWidth;
    public final int lineColor;

    public SkyHazeDef(int auraColor, float auraSize, float auraHorizon, int lineCount, float lineStart, float lineLength, float lineWidth, int lineColor) {
        this.auraColor = auraColor;
        this.auraSize = auraSize;
        this.auraHorizon = auraHorizon;
        this.lineCount = lineCount;
        this.lineStart = lineStart;
        this.lineLength = lineLength;
        this.lineWidth = lineWidth;
        this.lineColor = lineColor;
    }
}
