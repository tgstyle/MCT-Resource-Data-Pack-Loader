package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
final class JEIWorldView implements IRecipeWrapper {
    private static final int TEXT_COLOR = 0xFF808080;
    private static final int TEXT_TOP = 58;
    private final ViewerRecipe recipe;

    JEIWorldView(ViewerRecipe recipe) { this.recipe = recipe; }

    static JEIWorldView row(ResourceLocation key, ViewerDef.Row row) {
        ViewerRecipe recipe = new ViewerRecipe();
        for (String input : row.inputs) { recipe.input(JEIViewer.stacks(key, Collections.singletonList(input))); }
        for (String output : row.outputs) { JEIViewer.stacks(key, Collections.singletonList(output)).stream().findFirst().ifPresent(recipe::output); }
        recipe.text = row.text;
        return new JEIWorldView(recipe);
    }

    int inputs() { return recipe.inputs.size(); }

    int outputs() { return recipe.outputs.size(); }

    boolean catalystFluid() { return recipe.catalystFluid != null; }

    boolean outputFluid() { return recipe.outputFluid != null; }

    boolean usable() { return !recipe.empty(); }

    @Override public void getIngredients(@Nonnull IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, recipe.inputs);
        ingredients.setOutputs(VanillaTypes.ITEM, recipe.outputs);
        if (recipe.catalystFluid != null) { ingredients.setInput(VanillaTypes.FLUID, new FluidStack(recipe.catalystFluid, 1000)); }
        if (recipe.outputFluid != null) { ingredients.setOutput(VanillaTypes.FLUID, new FluidStack(recipe.outputFluid, 1000)); }
    }

    @Override public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) {
        String line = line();
        if (!line.isEmpty()) { minecraft.fontRenderer.drawString(line, 0, TEXT_TOP, TEXT_COLOR); }
    }

    private String line() {
        List<String> parts = new ArrayList<>();
        if (!recipe.text.isEmpty()) { parts.add(I18n.format(recipe.text)); }
        if (recipe.chance < 1.0F) { parts.add(I18n.format("rdpl.jei.world.chance", Math.round(recipe.chance * 100.0F))); }
        if (recipe.ticks > 0) { parts.add(I18n.format("rdpl.jei.world.ticks", recipe.ticks)); }
        if (recipe.maxPerPush > 0) { parts.add(I18n.format("rdpl.jei.world.max_per_push", recipe.maxPerPush)); }
        if (recipe.minHarvest != Integer.MIN_VALUE) { parts.add(I18n.format("rdpl.jei.world.harvest", recipe.minHarvest)); }
        if (recipe.conditional) { parts.add(I18n.format("rdpl.jei.world.conditional")); }
        return String.join(", ", parts);
    }

    static List<JEIWorldView> of(List<ViewerRecipe> recipes) {
        List<JEIWorldView> views = new ArrayList<>();
        for (ViewerRecipe each : recipes) { views.add(new JEIWorldView(each)); }
        return views;
    }
}
