package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerDrops;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.common.viewer.ViewerWorld;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import javax.annotation.Nonnull;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.forge.ForgeTypes;
import mezz.jei.api.ingredients.IIngredientSupplier;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

@SuppressWarnings("unused") @JeiPlugin public final class JEIViewer implements IModPlugin {
    private static final ResourceLocation UID = ResourceDataPackLoader.id("viewer");
    private final List<JEIWorldCategory> world = new ArrayList<>();

    @Override @Nonnull public ResourceLocation getPluginUid() { return UID; }

    @Override public void registerCategories(@Nonnull IRecipeCategoryRegistration registration) {
        world.clear();
        for (ViewerWorld.Category category : ViewerWorld.categories()) { world.add(new JEIWorldCategory(registration.getJeiHelpers().getGuiHelper(), category)); }
        for (JEIWorldCategory category : world) { registration.addRecipeCategories(category); }
    }

    @Override public void registerItemSubtypes(@Nonnull ISubtypeRegistration registry) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (Map.Entry<String, List<String>> entry : def.subtypes().entrySet()) {
                Item item = ContentStacks.find(def.key(), entry.getKey());
                if (item != null) { registry.registerSubtypeInterpreter(item, new DataKeys(entry.getValue())); }
            }
        }
    }

    @Override public void registerRecipes(@Nonnull IRecipeRegistration registration) {
        IIngredientManager ingredients = registration.getIngredientManager();
        for (JEIWorldCategory category : world) { registration.addRecipes(category.getRecipeType(), category.category().recipes()); }
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Info info : def.info()) {
                List<ItemStack> stacks = stacks(ingredients, def.key(), info.items());
                if (!stacks.isEmpty()) { registration.addItemStackInfo(stacks, Component.translatable(info.text())); }
            }
        }
        if (ViewerFiles.all().stream().anyMatch(def -> def.extras().drops())) {
            for (Map.Entry<ItemStack, List<String>> page : ViewerDrops.pages().entrySet()) { registration.addItemStackInfo(page.getKey(), page.getValue().stream().map(Component::literal).toArray(Component[]::new)); }
        }
    }

    @Override public void registerRecipeCatalysts(@Nonnull IRecipeCatalystRegistration registration) {
        for (JEIWorldCategory category : world) {
            for (ItemStack stack : category.category().catalysts()) { registration.addRecipeCatalyst(stack, category.getRecipeType()); }
        }
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Catalyst catalyst : def.catalysts()) {
                ResourceLocation named = ResourceLocation.tryParse(catalyst.category());
                ResourceLocation uid = named == null ? null : JEIDisabled.jeiUid(named);
                RecipeType<?> type = uid == null ? null : registration.getJeiHelpers().getAllRecipeTypes().filter(each -> each.getUid().equals(uid)).findFirst().orElse(null);
                if (type == null) {
                    ContentLog.LOGGER.error("Viewer file {} names the catalyst category '{}', which no loaded plugin registers, skipping it", def.key(), catalyst.category());
                    continue;
                }
                for (ItemStack stack : stacks(registration.getIngredientManager(), def.key(), catalyst.items())) { registration.addRecipeCatalyst(stack, type); }
            }
        }
    }

    @Override public void onRuntimeAvailable(@Nonnull IJeiRuntime runtime) {
        IIngredientManager ingredients = runtime.getIngredientManager();
        JEIViewerExtras.reset();
        int hidden = 0;
        List<ItemStack> added = new ArrayList<>();
        for (ViewerDef def : ViewerFiles.all()) {
            if (!def.groups().isEmpty()) { ContentLog.LOGGER.error("Viewer file {} lists groups, which JEI has no API for, so they are not shown", def.key()); }
            hidden += JEIDisabled.hideCategories(runtime.getRecipeManager(), categories(runtime.getRecipeManager(), def), "Viewer file " + def.key());
            if (def.recipes() != null) { hidden += hideRecipes(runtime.getRecipeManager(), def.key(), def.recipes()); }
            if (def.recipes() != null && def.extras().anyCategory()) { hidden += hideAnyCategory(runtime.getRecipeManager(), def.recipes()); }
            hideItems(ingredients, def);
            hideFluids(ingredients, def);
            JEIViewerExtras.apply(runtime, def);
            for (String text : def.addItems()) {
                ItemStack stack = ContentStacks.parse(def.key(), text, 1);
                if (!stack.isEmpty()) { added.add(stack); }
            }
        }
        if (!added.isEmpty()) { ingredients.addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, added); }
        if (hidden > 0) { Summary.info("viewer_hidden", "Hid " + hidden + " JEI recipe(s) and category/categories for viewer files"); }
    }

    private static List<String> categories(IRecipeManager recipes, ViewerDef def) {
        if (!ViewerResolve.everyType(def)) { return def.categories(); }
        List<String> every = recipes.createRecipeCategoryLookup().get().map(category -> category.getRecipeType().getUid().toString()).toList();
        return def.categories().stream().flatMap(name -> "*".equals(name) ? every.stream() : Stream.of(name)).toList();
    }

    private static int hideAnyCategory(IRecipeManager recipes, RecipeSelector selector) {
        int hidden = 0;
        for (IRecipeCategory<?> category : recipes.createRecipeCategoryLookup().get().toList()) {
            if (!RecipeTypes.CRAFTING.equals(category.getRecipeType())) { hidden += hideEntries(recipes, category, selector); }
        }
        return hidden;
    }

    private static <T> int hideEntries(IRecipeManager recipes, IRecipeCategory<T> category, RecipeSelector selector) {
        List<T> hide = recipes.createRecipeLookup(category.getRecipeType()).get().filter(recipe -> {
            IIngredientSupplier held = recipes.getRecipeIngredients(category, recipe);
            return selector.selectsAnyEntry(items(held, RecipeIngredientRole.INPUT), items(held, RecipeIngredientRole.OUTPUT));
        }).toList();
        if (!hide.isEmpty()) { recipes.hideRecipes(category.getRecipeType(), hide); }
        return hide.size();
    }

    private static List<ItemStack> items(IIngredientSupplier held, RecipeIngredientRole role) {
        return held.getIngredients(role).stream().flatMap(ingredient -> ingredient.getItemStack().stream()).toList();
    }

    private static int hideRecipes(IRecipeManager recipes, ResourceLocation key, RecipeSelector selector) {
        Level level = Minecraft.getInstance().level;
        if (level == null) { return 0; }
        List<CraftingRecipe> hide = recipes.createRecipeLookup(RecipeTypes.CRAFTING).get().filter(recipe -> selector.selects(recipe, recipe.getResultItem(level.registryAccess()))).toList();
        if (hide.isEmpty()) { ContentLog.LOGGER.error("Viewer file {} selects no crafting recipe; other recipes are hidden by their category in types", key); }
        else { recipes.hideRecipes(RecipeTypes.CRAFTING, hide); }
        return hide.size();
    }

    private static void hideItems(IIngredientManager ingredients, ViewerDef def) {
        if (def.hideItems().isEmpty()) { return; }
        ItemSelection selection = new ItemSelection("Viewer hide_items", "hides");
        selection.readNames(def.hideItems(), def.key());
        selection.placing(def.withPlacedForm());
        selection.unknown();
        List<ItemStack> hide = ingredients.getAllIngredients(VanillaTypes.ITEM_STACK).stream().filter(selection::matches).toList();
        if (!hide.isEmpty()) { JEIViewerExtras.remove(ingredients, VanillaTypes.ITEM_STACK, hide); }
    }

    private static void hideFluids(IIngredientManager ingredients, ViewerDef def) {
        Set<ResourceLocation> names = new HashSet<>();
        for (String name : def.hideFluids()) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            if (id == null || !ForgeRegistries.FLUIDS.containsKey(id)) { ContentLog.LOGGER.error("Viewer file {} hides fluid '{}', which is not a registered fluid, skipping it", def.key(), name); }
            else { names.add(id); }
        }
        if (names.isEmpty()) { return; }
        List<FluidStack> hide = ingredients.getAllIngredients(ForgeTypes.FLUID_STACK).stream().filter(stack -> names.contains(ForgeRegistries.FLUIDS.getKey(stack.getFluid()))).toList();
        if (!hide.isEmpty()) { JEIViewerExtras.remove(ingredients, ForgeTypes.FLUID_STACK, hide); }
    }

    private static List<ItemStack> stacks(IIngredientManager ingredients, ResourceLocation key, List<String> texts) {
        List<ItemStack> stacks = new ArrayList<>();
        for (String text : texts) {
            if (text.startsWith("#")) {
                ItemSelection selection = new ItemSelection("Viewer item", "matches");
                selection.readNames(List.of(text), key);
                ingredients.getAllIngredients(VanillaTypes.ITEM_STACK).stream().filter(selection::matches).forEach(stacks::add);
                continue;
            }
            ItemStack stack = ContentStacks.parse(key, text, 1);
            if (!stack.isEmpty()) { stacks.add(stack); }
        }
        return stacks;
    }

    private record DataKeys(List<String> keys) implements IIngredientSubtypeInterpreter<ItemStack> {
        @Override @Nonnull public String apply(@Nonnull ItemStack stack, @Nonnull UidContext context) {
            CompoundTag held = stack.getTag();
            if (held == null) { return NONE; }
            CompoundTag picked = new CompoundTag();
            for (String name : keys) {
                Tag value = held.get(name);
                if (value != null) { picked.put(name, value); }
            }
            return picked.isEmpty() ? NONE : picked.toString();
        }
    }
}
