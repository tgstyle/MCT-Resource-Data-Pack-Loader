package mctmods.resourcedatapackloader.common.pack.definitions.effects;

public record CostPart(int amount, int perBlocks, int dimension, int max, boolean fromEnder) {
    public static final String INVENTORY = "inventory";
    public static final String ENDER = "ender";
    public static final CostPart NONE = new CostPart(0, 0, 0, 0, false);

    public int of(double distance, boolean crossDimension) {
        int total = amount + (perBlocks > 0 ? (int) Math.ceil(distance / perBlocks) : 0) + (crossDimension ? dimension : 0);
        return max > 0 ? Math.min(total, max) : total;
    }
}
