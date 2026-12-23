package mctmods.resourcedatapackloader.core.integration.emi;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerDrops;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.common.viewer.ViewerWorld;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.registry.EmiRecipes;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

@SuppressWarnings("unused") @EmiEntrypoint public final class EMIViewer implements EmiPlugin {
    @Override public void register(EmiRegistry registry) {
        Set<ResourceLocation> hidden = new HashSet<>();
        addWorld(registry);
        for (ViewerDef def : ViewerFiles.all()) {
            for (Map.Entry<String, List<String>> entry : def.subtypes().entrySet()) {
                Item item = ContentStacks.find(def.key(), entry.getKey());
                if (item != null) { registry.setDefaultComparison(EmiStack.of(item), Comparison.compareData(stack -> ViewerResolve.picked(stack.getItemStack(), entry.getValue()))); }
            }
            if (!def.catalysts().isEmpty()) { registry.addDeferredRecipes(ignored -> workstations(registry, def)); }
            hide(registry, def, hidden);
            EMIExtras.register(registry, def);
        }
        EMIExtras.removeWorkstations(registry);
        if (!hidden.isEmpty()) { registry.removeRecipes(recipe -> hidden.contains(recipe.getId())); }
        if (ViewerFiles.all().stream().anyMatch(def -> def.extras().drops())) { addDropPages(registry); }
    }

    private static void addWorld(EmiRegistry registry) {
        for (ViewerWorld.Category category : ViewerWorld.categories()) {
            EmiRecipeCategory shown = new EMIWorldCategory(category);
            registry.addCategory(shown);
            for (ItemStack stack : category.catalysts()) { registry.addWorkstation(shown, EmiStack.of(stack)); }
            int row = 0;
            for (ViewerRecipe recipe : category.recipes()) { registry.addRecipe(new EMIWorldRecipe(shown, ResourceDataPackLoader.id("/world/" + category.uid().getPath() + "/" + row++), recipe)); }
        }
    }

    private static void addDropPages(EmiRegistry registry) {
        int page = 0;
        for (Map.Entry<ItemStack, List<String>> entry : ViewerDrops.pages().entrySet()) {
            registry.addRecipe(new EmiInfoRecipe(List.of(EmiStack.of(entry.getKey())), entry.getValue().stream().<Component>map(Component::literal).toList(), ResourceDataPackLoader.id("/drops/" + page++)));
        }
    }

    private static List<ItemStack> items(List<? extends EmiIngredient> ingredients) {
        return ingredients.stream().flatMap(ingredient -> ingredient.getEmiStacks().stream()).map(EmiStack::getItemStack).filter(stack -> !stack.isEmpty()).toList();
    }

    private static void hide(EmiRegistry registry, ViewerDef def, Set<ResourceLocation> hidden) {
        Set<ResourceLocation> types = ViewerResolve.types(def);
        RecipeSelector selector = def.recipes();
        if (types.isEmpty() && selector == null) { return; }
        RecipeSelector anywhere = def.extras().anyCategory() ? selector : null;
        if (anywhere != null) { registry.removeRecipes(recipe -> recipe.getCategory() != VanillaEmiRecipeCategories.CRAFTING && anywhere.selectsAnyEntry(items(recipe.getInputs()), items(recipe.getOutputs()))); }
        Level level = Minecraft.getInstance().level;
        for (Recipe<?> recipe : registry.getRecipeManager().getRecipes()) {
            boolean typed = types.contains(ForgeRegistries.RECIPE_TYPES.getKey(recipe.getType()));
            if (typed || selector != null && level != null && selector.selects(recipe, recipe.getResultItem(level.registryAccess()))) { hidden.add(recipe.getId()); }
        }
    }

    private static void workstations(EmiRegistry registry, ViewerDef def) {
        for (ViewerDef.Catalyst catalyst : def.catalysts()) {
            ResourceLocation uid = ResourceLocation.tryParse(catalyst.category());
            EmiRecipeCategory category = uid == null ? null : category(uid);
            if (category == null) {
                ContentLog.LOGGER.error("Viewer file {} names the catalyst category '{}', which no loaded EMI plugin registers, skipping it", def.key(), catalyst.category());
                continue;
            }
            for (ItemStack stack : ViewerResolve.stacks(def.key(), catalyst.items())) { registry.addWorkstation(category, EmiStack.of(stack)); }
        }
    }

    @Nullable static EmiRecipeCategory category(ResourceLocation id) {
        for (EmiRecipeCategory category : EmiRecipes.categories) {
            if (id.equals(category.getId())) { return category; }
        }
        return null;
    }
}
