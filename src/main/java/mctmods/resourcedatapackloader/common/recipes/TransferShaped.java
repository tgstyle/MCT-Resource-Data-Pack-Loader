package mctmods.resourcedatapackloader.common.recipes;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;

final class TransferShaped extends ShapedRecipe {
    private final List<RecipeTransfer.Transfer> transfers;
    private final List<CraftRule> rules = new ArrayList<>();

    TransferShaped(ShapedRecipe inner, HolderLookup.Provider registries, List<RecipeTransfer.Transfer> transfers) {
        super(inner.getGroup(), inner.category(), inner.pattern, inner.getResultItem(registries), inner.showNotification());
        this.transfers = transfers;
    }

    void rule(List<CraftRule> added) { rules.addAll(added); }

    @Override public boolean matches(@Nonnull CraftingInput input, @Nonnull Level level) { return super.matches(input, level) && CraftRule.allAccept(rules, input); }

    @Override @Nonnull public NonNullList<ItemStack> getRemainingItems(@Nonnull CraftingInput input) {
        CraftRule.takeAll(rules, input);
        return super.getRemainingItems(input);
    }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingInput input, @Nonnull HolderLookup.Provider registries) {
        ItemStack result = super.assemble(input, registries);
        for (RecipeTransfer.Transfer transfer : transfers) { transfer.carry(input, result); }
        for (CraftRule rule : rules) { rule.shape(input, result); }
        return result;
    }
}
