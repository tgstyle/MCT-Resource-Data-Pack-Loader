package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

public final class RandomBecomesDef {
    public final String block;
    public final float chance;
    public final String sound;

    public RandomBecomesDef(String block, float chance, String sound) {
        this.block = block;
        this.chance = chance;
        this.sound = sound;
    }
}
