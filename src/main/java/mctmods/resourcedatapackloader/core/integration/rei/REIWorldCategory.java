package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.common.viewer.ViewerWorld;

import java.util.ArrayList;
import java.util.List;
import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.network.chat.Component;

record REIWorldCategory(ViewerWorld.Category category) implements DisplayCategory<REIWorldDisplay> {
    private static final int PADDING = 4;

    @Override public CategoryIdentifier<REIWorldDisplay> getCategoryIdentifier() { return CategoryIdentifier.of(category.uid()); }

    @Override public Component getTitle() { return category.title(); }

    @Override public Renderer getIcon() { return EntryStacks.of(category.icon()); }

    @Override public int getDisplayWidth(REIWorldDisplay display) { return ViewerRecipe.WIDTH + PADDING * 2; }

    @Override public int getDisplayHeight() { return ViewerRecipe.HEIGHT + PADDING * 2; }

    @Override public List<Widget> setupDisplay(REIWorldDisplay display, Rectangle bounds) {
        ViewerRecipe recipe = display.recipe();
        int left = bounds.x + PADDING;
        int top = bounds.y + PADDING;
        List<Widget> widgets = new ArrayList<>();
        widgets.add(Widgets.createRecipeBase(bounds));
        widgets.add(Widgets.createArrow(new Point(left + ViewerRecipe.ARROW_X, top + ViewerRecipe.ARROW_Y)));
        for (int i = 0; i < recipe.inputs.size(); i++) { widgets.add(input(left + ViewerRecipe.inputX(i), top + ViewerRecipe.slotY(i), EntryIngredients.ofItemStacks(recipe.inputs.get(i)))); }
        for (int i = 0; i < recipe.outputs.size(); i++) { widgets.add(output(left + ViewerRecipe.outputX(i), top + ViewerRecipe.slotY(i), EntryIngredients.of(recipe.outputs.get(i)))); }
        if (recipe.catalystFluid != null) { widgets.add(input(left + ViewerRecipe.CATALYST_X, top + ViewerRecipe.CATALYST_Y, EntryIngredients.of(recipe.catalystFluid))); }
        if (recipe.outputFluid != null) { widgets.add(output(left + ViewerRecipe.outputX(recipe.outputFluidSlot()), top + ViewerRecipe.slotY(recipe.outputFluidSlot()), EntryIngredients.of(recipe.outputFluid))); }
        widgets.add(Widgets.createLabel(new Point(left, top + ViewerRecipe.TEXT_TOP), recipe.line()).leftAligned().noShadow().color(ViewerRecipe.TEXT_COLOR));
        return widgets;
    }

    private static Widget input(int x, int y, EntryIngredient entries) { return Widgets.createSlot(new Point(x, y)).entries(entries).markInput(); }

    private static Widget output(int x, int y, EntryIngredient entries) { return Widgets.createSlot(new Point(x, y)).entries(entries).markOutput(); }
}
