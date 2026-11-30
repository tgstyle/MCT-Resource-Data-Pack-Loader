package mctmods.resourcedatapackloader.common.pack.definitions.containers;

public record StorageDef(boolean hasItems, FilterDef items, int fluidCapacity, FilterDef fluids, int energyCapacity, int energyTransfer, boolean buckets, boolean dropsOnDeath, int fluidUse, int energyUse, Dry runsDry, boolean ownerOnly, boolean nesting) {
    public static final int PER_ROW = 9;
    public static final int BANDS = 3;
    public static final String ANYONE = "anyone";
    public static final String OWNER = "owner";

    public int slots() { return hasItems ? PER_ROW * slotRows() : 0; }

    public int slotRows() { return hasItems ? BANDS - gauges() : 0; }

    public int gauges() { return (fluidCapacity > 0 ? 1 : 0) + (energyCapacity > 0 ? 1 : 0); }

    public int bands() { return slotRows() + gauges(); }

    public enum Dry { STOPS, SLOWS, HURTS }
}
