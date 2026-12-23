package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.common.viewer.ViewerWorld;

import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

final class JEIWorldCategory implements IRecipeCategory<ViewerRecipe> {
    private static final long BUCKET = 1000;
    private final ViewerWorld.Category category;
    private final IRecipeType<ViewerRecipe> type;
    private final IDrawable slot;
    private final IDrawable arrow;
    @Nullable private final IDrawable icon;

    JEIWorldCategory(IGuiHelper guiHelper, ViewerWorld.Category category) {
        this.category = category;
        type = IRecipeType.create(category.uid(), ViewerRecipe.class);
        slot = guiHelper.getSlotDrawable();
        arrow = guiHelper.getRecipeArrow();
        icon = category.icon().isEmpty() ? null : guiHelper.createDrawableItemStack(category.icon());
    }

    ViewerWorld.Category category() { return category; }

    @Nonnull @Override public IRecipeType<ViewerRecipe> getRecipeType() { return type; }

    @Nonnull @Override public Component getTitle() { return category.title(); }

    @Override public int getWidth() { return ViewerRecipe.WIDTH; }

    @Override public int getHeight() { return ViewerRecipe.HEIGHT; }

    @Nullable @Override public IDrawable getIcon() { return icon; }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull ViewerRecipe recipe, @Nonnull IFocusGroup focuses) {
        for (int i = 0; i < recipe.inputs.size(); i++) { builder.addSlot(RecipeIngredientRole.INPUT, ViewerRecipe.inputX(i), ViewerRecipe.slotY(i)).setBackground(slot, -1, -1).addItemStacks(recipe.inputs.get(i)); }
        for (int i = 0; i < recipe.outputs.size(); i++) { builder.addSlot(RecipeIngredientRole.OUTPUT, ViewerRecipe.outputX(i), ViewerRecipe.slotY(i)).setBackground(slot, -1, -1).addItemStacks(List.of(recipe.outputs.get(i))); }
        if (recipe.catalystFluid != null) { builder.addSlot(RecipeIngredientRole.INPUT, ViewerRecipe.CATALYST_X, ViewerRecipe.CATALYST_Y).setBackground(slot, -1, -1).add(recipe.catalystFluid, BUCKET); }
        if (recipe.outputFluid != null) { builder.addSlot(RecipeIngredientRole.OUTPUT, ViewerRecipe.outputX(recipe.outputFluidSlot()), ViewerRecipe.slotY(recipe.outputFluidSlot())).setBackground(slot, -1, -1).add(recipe.outputFluid, BUCKET); }
    }

    @Override public void draw(@Nonnull ViewerRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {
        arrow.draw(guiGraphics, ViewerRecipe.ARROW_X, ViewerRecipe.ARROW_Y);
        guiGraphics.text(Minecraft.getInstance().font, recipe.line(), 0, ViewerRecipe.TEXT_TOP, ViewerRecipe.TEXT_COLOR, false);
    }
}
