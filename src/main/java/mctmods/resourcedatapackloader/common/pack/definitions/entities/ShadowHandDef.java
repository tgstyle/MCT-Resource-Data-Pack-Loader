package mctmods.resourcedatapackloader.common.pack.definitions.entities;

public final class ShadowHandDef {
    public final float chance;
    public final int reload;
    public final int reloadSpread;
    public final float search;
    public final int light;
    public final float minRange;
    public final float maxRange;
    public final float gravity;
    public final float inaccuracy;
    public final float inaccuracyPerDifficulty;
    public final float leash;
    public final float pull;
    public final float lift;
    public final String overlay;
    public final int overlayTicks;

    public ShadowHandDef(float chance, int reload, int reloadSpread, float search, int light, float minRange, float maxRange, float gravity, float inaccuracy, float inaccuracyPerDifficulty, float leash, float pull, float lift, String overlay, int overlayTicks) {
        this.chance = chance;
        this.reload = reload;
        this.reloadSpread = reloadSpread;
        this.search = search;
        this.light = light;
        this.minRange = minRange;
        this.maxRange = maxRange;
        this.gravity = gravity;
        this.inaccuracy = inaccuracy;
        this.inaccuracyPerDifficulty = inaccuracyPerDifficulty;
        this.leash = leash;
        this.pull = pull;
        this.lift = lift;
        this.overlay = overlay;
        this.overlayTicks = overlayTicks;
    }
}
