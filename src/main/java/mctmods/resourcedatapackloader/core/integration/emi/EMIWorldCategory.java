package mctmods.resourcedatapackloader.core.integration.emi;

import mctmods.resourcedatapackloader.common.viewer.ViewerWorld;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.network.chat.Component;

final class EMIWorldCategory extends EmiRecipeCategory {
    private final Component title;

    EMIWorldCategory(ViewerWorld.Category category) {
        super(category.uid(), EmiStack.of(category.icon()));
        title = category.title();
    }

    @Override public Component getName() { return title; }
}
