package mctmods.resourcedatapackloader.common.recipes;

import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;

final class TransferShapeless extends ShapelessRecipe implements RuledRecipe {
    private final List<RecipeTransfer.Transfer> transfers;
    private List<CraftRule> rules = List.of();
    @Nullable private Identifier id;

    TransferShapeless(ShapelessRecipe inner, List<RecipeTransfer.Transfer> transfers) {
        super(new Recipe.CommonInfo(inner.showNotification()), new CraftingRecipe.CraftingBookInfo(inner.category(), inner.group()), inner.result, inner.ingredients);
        this.transfers = transfers;
    }

    @Override public void rule(Identifier recipe, List<CraftRule> given) {
        id = recipe;
        rules = List.copyOf(given);
    }

    @Override public boolean matches(@Nonnull CraftingInput input, @Nonnull Level level) { return super.matches(input, level) && CraftRule.allAccept(rules, input); }

    @Override @Nonnull public NonNullList<ItemStack> getRemainingItems(@Nonnull CraftingInput input) {
        NonNullList<ItemStack> left = super.getRemainingItems(input);
        CraftRule.takeAll(id, rules, input, left);
        return left;
    }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingInput input) {
        ItemStack result = super.assemble(input);
        for (RecipeTransfer.Transfer transfer : transfers) { transfer.carry(input, result); }
        for (CraftRule rule : rules) { rule.shape(input, result); }
        return result;
    }
}
