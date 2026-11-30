package mctmods.resourcedatapackloader.common.pack.definitions.effects;

public final class CostPart {
    public static final String INVENTORY = "inventory";
    public static final String ENDER = "ender";
    public static final CostPart FREE = new CostPart("", 0, 0, 0, 0, false, false);
    public final String id;
    public final int amount;
    public final int perBlocks;
    public final int dimension;
    public final int max;
    public final boolean points;
    public final boolean fromEnder;

    public CostPart(String id, int amount, int perBlocks, int dimension, int max, boolean points, boolean fromEnder) {
        this.fromEnder = fromEnder;
        this.id = id;
        this.amount = amount;
        this.perBlocks = perBlocks;
        this.dimension = dimension;
        this.max = max;
        this.points = points;
    }
}
