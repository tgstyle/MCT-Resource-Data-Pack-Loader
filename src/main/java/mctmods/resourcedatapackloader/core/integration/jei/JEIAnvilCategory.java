package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import javax.annotation.Nonnull;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class JEIAnvilCategory implements IRecipeCategory<JEIAnvilWork> {
    static final String UID = ResourceDataPackLoader.MOD_ID + ":anvil";
    private static final ResourceLocation TEXTURE = new ResourceLocation("jei", "textures/gui/gui_vanilla.png");
    private static final int BACKGROUND_V = 168;
    private static final int BACKGROUND_WIDTH = 125;
    private static final int SLOT = 18;
    private static final int TEXT_ROOM = 20;
    private static final int RIGHT_X = 49;
    private static final int OUTPUT_X = 107;
    private final IDrawable background;
    private final IDrawable icon;

    JEIAnvilCategory(IGuiHelper guiHelper) {
        background = guiHelper.drawableBuilder(TEXTURE, 0, BACKGROUND_V, BACKGROUND_WIDTH, SLOT).addPadding(0, TEXT_ROOM, 0, 0).build();
        icon = guiHelper.createDrawableIngredient(catalyst());
    }

    static ItemStack catalyst() { return new ItemStack(Blocks.ANVIL); }

    @Nonnull @Override public String getUid() { return UID; }

    @Nonnull @Override public String getTitle() { return I18n.format("rdpl.jei.anvil.title"); }

    @Nonnull @Override public String getModName() { return I18n.format("rdpl.jei.mod"); }

    @Nonnull @Override public IDrawable getBackground() { return background; }

    @Override public IDrawable getIcon() { return icon; }

    @Override public void setRecipe(@Nonnull IRecipeLayout recipeLayout, @Nonnull JEIAnvilWork recipeWrapper, @Nonnull IIngredients ingredients) {
        IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
        stacks.init(0, true, 0, 0);
        stacks.init(1, true, RIGHT_X, 0);
        stacks.init(2, false, OUTPUT_X, 0);
        stacks.set(ingredients);
    }
}
