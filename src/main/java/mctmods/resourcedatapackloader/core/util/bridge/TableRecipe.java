package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.List;
import net.minecraft.item.ItemStack;

public final class TableRecipe {
    public final boolean shaped;
    public final int width;
    public final int height;
    public final boolean mirrored;
    public final int tier;
    public final ItemStack output;
    public final List<Object> cells;
    public final int time;

    public TableRecipe(boolean shaped, int width, int height, boolean mirrored, int tier, ItemStack output, List<Object> cells, int time) {
        this.time = time;
        this.shaped = shaped;
        this.width = width;
        this.height = height;
        this.mirrored = mirrored;
        this.tier = tier;
        this.output = output;
        this.cells = cells;
    }

    public TableRecipe withMirrored(boolean value) { return new TableRecipe(shaped, width, height, value, tier, output, cells, time); }
}
