package mctmods.resourcedatapackloader.core.integration.emi;

import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

record EMIWorldRecipe(EmiRecipeCategory category, ResourceLocation id, ViewerRecipe recipe) implements EmiRecipe {
    @Override public EmiRecipeCategory getCategory() { return category; }

    @Override public ResourceLocation getId() { return id; }

    @Override public List<EmiIngredient> getInputs() {
        List<EmiIngredient> entries = new ArrayList<>(recipe.inputs.stream().map(EMIWorldRecipe::choice).toList());
        if (recipe.catalystFluid != null) { entries.add(EmiStack.of(recipe.catalystFluid, ViewerRecipe.BUCKET)); }
        return entries;
    }

    @Override public List<EmiStack> getOutputs() {
        List<EmiStack> entries = new ArrayList<>(recipe.outputs.stream().map(EmiStack::of).toList());
        if (recipe.outputFluid != null) { entries.add(EmiStack.of(recipe.outputFluid, ViewerRecipe.BUCKET)); }
        return entries;
    }

    @Override public int getDisplayWidth() { return ViewerRecipe.WIDTH; }

    @Override public int getDisplayHeight() { return ViewerRecipe.HEIGHT; }

    @Override public void addWidgets(WidgetHolder widgets) {
        widgets.addTexture(EmiTexture.EMPTY_ARROW, ViewerRecipe.ARROW_X, ViewerRecipe.ARROW_Y);
        for (int i = 0; i < recipe.inputs.size(); i++) { input(widgets, choice(recipe.inputs.get(i)), ViewerRecipe.inputX(i), ViewerRecipe.slotY(i)); }
        for (int i = 0; i < recipe.outputs.size(); i++) { output(widgets, EmiStack.of(recipe.outputs.get(i)), ViewerRecipe.outputX(i), ViewerRecipe.slotY(i)); }
        if (recipe.catalystFluid != null) { input(widgets, EmiStack.of(recipe.catalystFluid, ViewerRecipe.BUCKET), ViewerRecipe.CATALYST_X, ViewerRecipe.CATALYST_Y); }
        if (recipe.outputFluid != null) { output(widgets, EmiStack.of(recipe.outputFluid, ViewerRecipe.BUCKET), ViewerRecipe.outputX(recipe.outputFluidSlot()), ViewerRecipe.slotY(recipe.outputFluidSlot())); }
        widgets.addText(recipe.line(), 0, ViewerRecipe.TEXT_TOP, ViewerRecipe.TEXT_COLOR, false);
    }

    private static EmiIngredient choice(List<ItemStack> stacks) { return EmiIngredient.of(stacks.stream().map(EmiStack::of).toList(), stacks.getFirst().getCount()); }

    private static void input(WidgetHolder widgets, EmiIngredient entry, int x, int y) { widgets.addSlot(entry, x - 1, y - 1); }

    private void output(WidgetHolder widgets, EmiIngredient entry, int x, int y) { widgets.addSlot(entry, x - 1, y - 1).recipeContext(this); }
}
