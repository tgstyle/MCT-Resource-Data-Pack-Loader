package mctmods.resourcedatapackloader.common.pack.definitions.entities;

public final class LauncherDef {
    public final String item;
    public final float velocity;
    public final float inaccuracy;
    public final int cooldown;
    public final boolean consume;
    public final String sound;

    public LauncherDef(String item, float velocity, float inaccuracy, int cooldown, boolean consume, String sound) {
        this.item = item;
        this.velocity = velocity;
        this.inaccuracy = inaccuracy;
        this.cooldown = cooldown;
        this.consume = consume;
        this.sound = sound;
    }
}
