package mctmods.resourcedatapackloader.common.recipes;

import javax.annotation.Nullable;

public interface IGridPlaced {
    void rdpl$place(Grid grid);

    @Nullable Grid rdpl$grid();

    record Grid(int left, int top, int width, int size) {
        int slot(int index, int across) { return (index / across + top) * width + index % across + left; }
    }
}
