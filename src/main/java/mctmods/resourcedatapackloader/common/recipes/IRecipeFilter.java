package mctmods.resourcedatapackloader.common.recipes;

public interface IRecipeFilter {
    void rdpl$filterLate();

    void rdpl$filterSkipped();

    void rdpl$swapScripted();
}
