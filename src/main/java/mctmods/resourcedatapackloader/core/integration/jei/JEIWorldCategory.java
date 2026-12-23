package mctmods.resourcedatapackloader.core.integration.jei;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
final class JEIWorldCategory implements IRecipeCategory<JEIWorldView> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("jei", "textures/gui/gui_vanilla.png");
    private static final int SLOT = 18;
    private static final int COLUMNS = 3;
    private static final int CATALYST_X = 63;
    private static final int ARROW_X = 60;
    private static final int ARROW_Y = 28;
    private static final int OUT_X = 90;
    private static final int OUT_ITEM_BASE = 10;
    private static final int WIDTH = 144;
    private static final int HEIGHT = 74;
    private final String uid;
    private final String title;
    private final IDrawable background;
    private final IDrawable arrow;
    private final IDrawable slot;
    @Nullable private final IDrawable icon;

    JEIWorldCategory(IGuiHelper guiHelper, String uid, String title, ItemStack iconStack) {
        this.uid = uid;
        this.title = title;
        background = guiHelper.createBlankDrawable(WIDTH, HEIGHT);
        arrow = guiHelper.createDrawable(TEXTURE, 82, 128, 24, 17);
        IDrawable base = guiHelper.getSlotDrawable();
        slot = new Offset(base);
        icon = iconStack.isEmpty() ? null : guiHelper.createDrawableIngredient(iconStack);
    }

    private static final class Offset implements IDrawable {
        private final IDrawable base;

        Offset(IDrawable base) { this.base = base; }

        @Override public int getWidth() { return base.getWidth(); }

        @Override public int getHeight() { return base.getHeight(); }

        @Override public void draw(@Nonnull Minecraft minecraft, int xOffset, int yOffset) { base.draw(minecraft, xOffset - 1, yOffset - 1); }
    }

    @Nonnull @Override public String getUid() { return uid; }

    @Nonnull @Override public String getTitle() { return I18n.format(title); }

    @Nonnull @Override public String getModName() { return I18n.format("rdpl.jei.mod"); }

    @Nonnull @Override public IDrawable getBackground() { return background; }

    @Nullable @Override public IDrawable getIcon() { return icon; }

    @Override public void drawExtras(@Nonnull Minecraft minecraft) { arrow.draw(minecraft, ARROW_X, ARROW_Y); }

    @Override public void setRecipe(@Nonnull IRecipeLayout layout, @Nonnull JEIWorldView view, @Nonnull IIngredients ingredients) {
        IGuiItemStackGroup stacks = layout.getItemStacks();
        IGuiFluidStackGroup fluids = layout.getFluidStacks();
        for (int i = 0; i < view.inputs(); i++) {
            stacks.init(i, true, x(0, i), y(i));
            stacks.setBackground(i, slot);
        }
        for (int i = 0; i < view.outputs(); i++) {
            stacks.init(OUT_ITEM_BASE + i, false, x(OUT_X, i), y(i));
            stacks.setBackground(OUT_ITEM_BASE + i, slot);
        }
        if (view.catalystFluid()) {
            fluids.init(0, true, CATALYST_X + 1, 1, 16, 16, 1000, false, null);
            fluids.setBackground(0, slot);
        }
        if (view.outputFluid()) {
            fluids.init(1, false, x(OUT_X, Math.min(view.outputs(), 8)), y(Math.min(view.outputs(), 8)), 16, 16, 1000, false, null);
            fluids.setBackground(1, slot);
        }
        stacks.set(ingredients);
        fluids.set(ingredients);
    }

    private static int x(int base, int index) { return base + 1 + index % COLUMNS * SLOT; }

    private static int y(int index) { return 1 + index / COLUMNS * SLOT; }
}
