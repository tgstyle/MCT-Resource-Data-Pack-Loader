package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.anvils.ContentAnvils;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.AnvilDef;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;

final class JEIAnvilWork implements IRecipeWrapper {
    private static final int GREEN = 0xFF80FF20;
    private static final int RED = 0xFFFF6060;
    private static final int TEXT_TOP = 27;
    private static final int TEXT_GAP = 2;
    private final AnvilDef def;
    private final ItemStack left;
    private final List<ItemStack> rights;
    private final ItemStack output;

    private JEIAnvilWork(AnvilDef def, ItemStack left, List<ItemStack> rights, ItemStack output) {
        this.def = def;
        this.left = left;
        this.rights = rights;
        this.output = output;
    }

    static List<JEIAnvilWork> all() {
        List<JEIAnvilWork> works = new ArrayList<>();
        for (AnvilDef def : ContentAnvils.defs()) {
            List<ItemStack> rights = sized(ContentAnvils.rights(def), def.withCount);
            if (rights.isEmpty()) { continue; }
            for (ItemStack left : sized(ContentAnvils.lefts(def), def.itemCount)) {
                ItemStack output = ContentAnvils.shown(def, left);
                if (!output.isEmpty()) { works.add(new JEIAnvilWork(def, left, rights, output)); }
            }
        }
        return works;
    }

    private static List<ItemStack> sized(List<ItemStack> stacks, int count) {
        List<ItemStack> sized = new ArrayList<>(stacks.size());
        for (ItemStack stack : stacks) {
            if (!stack.isEmpty()) { sized.add(ItemHandlerHelper.copyStackWithSize(stack, count)); }
        }
        return sized;
    }

    @Override public void getIngredients(@Nonnull IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, Arrays.asList(Collections.singletonList(left), rights));
        ingredients.setOutput(VanillaTypes.ITEM, output);
    }

    @Override public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) {
        String text = I18n.format("container.repair.cost", def.levels);
        EntityPlayerSP player = minecraft.player;
        boolean lacking = player != null && !player.capabilities.isCreativeMode && player.experienceLevel < def.levels;
        int x = recipeWidth - TEXT_GAP - minecraft.fontRenderer.getStringWidth(text);
        minecraft.fontRenderer.drawStringWithShadow(text, x, TEXT_TOP, lacking ? RED : GREEN);
    }
}
