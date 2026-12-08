package mctmods.resourcedatapackloader.common.recipes;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.ShapelessRecipe;

final class TransferShapeless extends ShapelessRecipe {
    private final List<RecipeTransfer.Transfer> transfers;
    private final List<CraftRule> rules = new ArrayList<>();

    TransferShapeless(ShapelessRecipe inner, HolderLookup.Provider registries, List<RecipeTransfer.Transfer> transfers) {
        super(inner.getGroup(), inner.category(), inner.getResultItem(registries), inner.getIngredients());
        this.transfers = transfers;
    }

    void rule(List<CraftRule> added) { rules.addAll(added); }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingInput input, @Nonnull HolderLookup.Provider registries) {
        ItemStack result = super.assemble(input, registries);
        for (RecipeTransfer.Transfer transfer : transfers) { transfer.carry(input, result); }
        for (CraftRule rule : rules) { rule.shape(input, result); }
        return result;
    }
}
