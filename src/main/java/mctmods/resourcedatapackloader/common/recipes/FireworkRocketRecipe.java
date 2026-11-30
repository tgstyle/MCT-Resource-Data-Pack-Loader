package mctmods.resourcedatapackloader.common.recipes;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public final class FireworkRocketRecipe extends CustomRecipe {
    final Ingredient paper;
    final Ingredient powder;
    final Ingredient star;
    final ItemStack result;
    final int maxPowder;

    public FireworkRocketRecipe(CraftingBookCategory category, Ingredient paper, Ingredient powder, Ingredient star, ItemStack result, int maxPowder) {
        super(category);
        this.paper = paper;
        this.powder = powder;
        this.star = star;
        this.result = result;
        this.maxPowder = maxPowder;
    }

    @Override public boolean matches(@Nonnull CraftingInput input, @Nonnull Level level) { return craft(input) != null; }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingInput input, @Nonnull HolderLookup.Provider registries) {
        ItemStack stack = craft(input);
        return stack == null ? ItemStack.EMPTY : stack;
    }

    @Override @Nonnull public ItemStack getResultItem(@Nonnull HolderLookup.Provider registries) { return result; }

    @Override public boolean canCraftInDimensions(int width, int height) { return width * height >= 1; }

    @Override @Nonnull public RecipeSerializer<?> getSerializer() { return FireworkRecipeFactories.ROCKET; }

    @Nullable private ItemStack craft(CraftingInput input) {
        int papers = 0;
        int powders = 0;
        List<FireworkExplosion> explosions = new ArrayList<>();
        for (int i = 0; i < input.size(); i++) {
            ItemStack slot = input.getItem(i);
            if (slot.isEmpty()) { continue; }
            if (paper.test(slot)) {
                papers++;
            } else if (powder.test(slot)) {
                powders++;
            } else if (star.test(slot)) {
                FireworkExplosion found = slot.get(DataComponents.FIREWORK_EXPLOSION);
                if (found != null) { explosions.add(found); }
            } else {
                return null;
            }
        }
        if (papers != 1 || powders < 1 || powders > maxPowder) { return null; }
        ItemStack out = result.copy();
        out.set(DataComponents.FIREWORKS, new Fireworks(powders, explosions));
        return out;
    }
}
