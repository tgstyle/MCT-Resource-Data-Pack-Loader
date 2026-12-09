package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.util.ItemSelection;

import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public final class ContentTradeFilter implements EntityVillager.ITradeList {
    private final EntityVillager.ITradeList inner;
    @Nullable private final ItemSelection sells;
    @Nullable private final ItemSelection buys;

    public ContentTradeFilter(EntityVillager.ITradeList inner, @Nullable ItemSelection sells, @Nullable ItemSelection buys) {
        this.inner = inner;
        this.sells = sells;
        this.buys = buys;
    }

    @Override public void addMerchantRecipe(@Nonnull IMerchant merchant, @Nonnull MerchantRecipeList list, @Nonnull Random rand) {
        int before = list.size();
        inner.addMerchantRecipe(merchant, list, rand);
        for (int index = list.size() - 1; index >= before; index--) {
            if (removed(list.get(index))) { list.remove(index); }
        }
    }

    private boolean removed(MerchantRecipe recipe) {
        if (sells != null && !sells.matches(recipe.getItemToSell())) { return false; }
        return buys == null || buys.matches(recipe.getItemToBuy()) || buys.matches(recipe.getSecondItemToBuy());
    }
}
