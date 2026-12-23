package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.display.DisplaySerializer;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.minecraft.resources.Identifier;

record REIWorldDisplay(CategoryIdentifier<REIWorldDisplay> category, ViewerRecipe recipe) implements Display {
    @Override public List<EntryIngredient> getInputEntries() {
        List<EntryIngredient> entries = new ArrayList<>(recipe.inputs.stream().map(EntryIngredients::ofItemStacks).toList());
        if (recipe.catalystFluid != null) { entries.add(EntryIngredients.of(recipe.catalystFluid)); }
        return entries;
    }

    @Override public List<EntryIngredient> getOutputEntries() {
        List<EntryIngredient> entries = new ArrayList<>(recipe.outputs.stream().map(EntryIngredients::of).toList());
        if (recipe.outputFluid != null) { entries.add(EntryIngredients.of(recipe.outputFluid)); }
        return entries;
    }

    @Override public CategoryIdentifier<?> getCategoryIdentifier() { return category; }

    @Override public Optional<Identifier> getDisplayLocation() { return Optional.empty(); }

    @Override @Nullable public DisplaySerializer<? extends Display> getSerializer() { return null; }
}
