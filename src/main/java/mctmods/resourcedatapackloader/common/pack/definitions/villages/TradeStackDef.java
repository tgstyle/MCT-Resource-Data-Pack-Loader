package mctmods.resourcedatapackloader.common.pack.definitions.villages;

public final class TradeStackDef {
    public final String item;
    public final int min;
    public final int max;
    public final String nbt;

    public TradeStackDef(String item, int min, int max, String nbt) {
        this.item = item;
        this.min = min;
        this.max = max;
        this.nbt = nbt;
    }

    public boolean isEmpty() { return item.isEmpty(); }
}
