package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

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
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

final class JEIAnvilCategory implements IRecipeCategory<JEIAnvilWork> {
    static final IRecipeType<JEIAnvilWork> TYPE = IRecipeType.create(ResourceDataPackLoader.id("anvil"), JEIAnvilWork.class);
    private static final int GREEN = 0xFF80FF20;
    private static final int RED = 0xFFFF6060;
    private static final int WIDTH = 125;
    private static final int TEXT_TOP = 27;
    private static final int TEXT_GAP = 2;
    private static final int HEIGHT = 40;
    private static final int RIGHT_X = 49;
    private static final int OUTPUT_X = 107;
    private final IDrawable slot;
    private final IDrawable icon;

    JEIAnvilCategory(IGuiHelper guiHelper) {
        slot = guiHelper.getSlotDrawable();
        icon = guiHelper.createDrawableItemStack(catalyst());
    }

    static ItemStack catalyst() { return new ItemStack(Blocks.ANVIL); }

    @Nonnull @Override public IRecipeType<JEIAnvilWork> getRecipeType() { return TYPE; }

    @Nonnull @Override public Component getTitle() { return Component.translatable("rdpl.jei.anvil.title"); }

    @Override public int getWidth() { return WIDTH; }

    @Override public int getHeight() { return HEIGHT; }

    @Nullable @Override public IDrawable getIcon() { return icon; }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull JEIAnvilWork recipe, @Nonnull IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 1, 1).setBackground(slot, -1, -1).addItemStacks(List.of(recipe.left()));
        builder.addSlot(RecipeIngredientRole.INPUT, RIGHT_X + 1, 1).setBackground(slot, -1, -1).addItemStacks(recipe.rights());
        builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X + 1, 1).setBackground(slot, -1, -1).addItemStacks(List.of(recipe.output()));
    }

    @Override public void draw(@Nonnull JEIAnvilWork recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {
        Minecraft minecraft = Minecraft.getInstance();
        Component text = Component.translatable("container.repair.cost", recipe.def().levels());
        LocalPlayer player = minecraft.player;
        boolean lacking = player != null && !player.getAbilities().instabuild && player.experienceLevel < recipe.def().levels();
        int x = WIDTH - TEXT_GAP - minecraft.font.width(text);
        guiGraphics.text(minecraft.font, text, x, TEXT_TOP, lacking ? RED : GREEN);
    }
}
