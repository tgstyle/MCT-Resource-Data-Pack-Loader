package mctmods.resourcedatapackloader.common.pack.definitions.entities;

public record DownDef(int seconds, int reviveSeconds, String says, String revivedSays, boolean bleedAsCause) {
    public static final String OUT_OF_WORLD = "outOfWorld";
    public static final String CAUSE = "cause";
}
