package mctmods.resourcedatapackloader.common.pack.definitions.entities;

public final class DownDef {
    public static final String OUT_OF_WORLD = "outOfWorld";
    public static final String CAUSE = "cause";

    public final int seconds;
    public final int reviveSeconds;
    public final String says;
    public final String revivedSays;
    public final boolean bleedAsCause;

    public DownDef(int seconds, int reviveSeconds, String says, String revivedSays, boolean bleedAsCause) {
        this.bleedAsCause = bleedAsCause;
        this.seconds = seconds;
        this.reviveSeconds = reviveSeconds;
        this.says = says;
        this.revivedSays = revivedSays;
    }
}
