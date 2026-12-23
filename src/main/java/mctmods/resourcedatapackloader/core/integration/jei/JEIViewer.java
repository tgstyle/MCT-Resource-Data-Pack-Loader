package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerDrops;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.VanillaRecipeCategoryUid;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import mezz.jei.ingredients.Ingredients;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

@SuppressWarnings("unused") @JEIPlugin public final class JEIViewer implements IModPlugin {
    private IIngredientRegistry ingredients;

    @Override public void registerItemSubtypes(@Nonnull ISubtypeRegistry registry) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (Map.Entry<String, List<String>> entry : def.subtypes.entrySet()) {
                Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(entry.getKey()));
                if (item == null) {
                    ContentLog.LOGGER.error("Viewer file {} lists subtypes for '{}', which is no registered item, skipping it", def.key, entry.getKey());
                    continue;
                }
                List<String> tags = entry.getValue();
                registry.registerSubtypeInterpreter(item, stack -> subtype(stack, tags));
            }
        }
    }

    @Override public void registerCategories(@Nonnull IRecipeCategoryRegistration registry) { JEIWorldCategories.registerCategories(registry); }

    @Override public void register(@Nonnull IModRegistry registry) {
        JEIWorldCategories.register(registry);
        ingredients = registry.getIngredientRegistry();
        IIngredientBlacklist blacklist = registry.getJeiHelpers().getIngredientBlacklist();
        boolean drops = false;
        for (ViewerDef def : ViewerFiles.all()) {
            drops |= def.extras.drops;
            for (ViewerDef.Info info : def.info) {
                List<ItemStack> stacks = stacks(def.key, info.items);
                if (!stacks.isEmpty()) { registry.addIngredientInfo(stacks, VanillaTypes.ITEM, info.text); }
            }
            for (ViewerDef.Catalyst catalyst : def.catalysts) {
                for (ItemStack stack : stacks(def.key, catalyst.items)) { registry.addRecipeCatalyst(stack, catalyst.category); }
            }
            if (!def.hideItems.isEmpty()) { ItemSelection.fromText("Viewer hide_items", def.key, def.hideItems, def.withPlacedForm).eachStack(blacklist::addIngredientToBlacklist); }
            for (String name : def.hideFluids) {
                Fluid fluid = FluidRegistry.getFluid(name);
                if (fluid == null) { ContentLog.LOGGER.error("Viewer file {} hides fluid '{}', which is not a registered fluid, skipping it", def.key, name); }
                else { blacklist.addIngredientToBlacklist(new FluidStack(fluid, 1000)); }
            }
        }
        if (drops) {
            for (Map.Entry<ItemStack, List<String>> page : ViewerDrops.pages().entrySet()) { registry.addIngredientInfo(page.getKey(), VanillaTypes.ITEM, String.join("\n", page.getValue())); }
        }
        JEIViewerExtras.capture(registry);
    }

    @Override public void onRuntimeAvailable(@Nonnull IJeiRuntime jeiRuntime) {
        IRecipeRegistry recipes = jeiRuntime.getRecipeRegistry();
        int hidden = 0;
        for (ViewerDef def : ViewerFiles.all()) {
            hidden += hideCategories(recipes, def);
            if (def.recipes != null) { hidden += hideRecipes(recipes, def.key, def.recipes); }
            if (def.recipes != null && def.extras.anyCategory) { hidden += hideAnyCategory(recipes, def.recipes); }
            List<ItemStack> added = new ArrayList<>();
            for (String text : def.addItems) {
                ItemStack stack = ContentStacks.parse(def.key, text, 1);
                if (!stack.isEmpty()) { added.add(stack); }
            }
            if (!added.isEmpty()) { ingredients.addIngredientsAtRuntime(VanillaTypes.ITEM, added); }
        }
        JEIViewerExtras.hideInfo(recipes);
        JEIViewerExtras.applyIngredients(ingredients);
        if (hidden > 0) { Summary.info("viewer_hidden", "Hid " + hidden + " JEI recipe(s) and category/categories for viewer files"); }
    }

    private static int hideCategories(IRecipeRegistry recipes, ViewerDef def) {
        int hidden = 0;
        List<String> uids = new ArrayList<>();
        for (String uid : def.categories) {
            if ("*".equals(uid)) {
                for (IRecipeCategory<?> each : recipes.getRecipeCategories()) { uids.add(each.getUid()); }
            }
            else { uids.add(uid); }
        }
        for (String uid : uids) {
            if (recipes.getRecipeCategory(uid) == null) {
                ContentLog.LOGGER.error("Viewer file {} hides JEI category '{}', which no loaded plugin registers, so it is shown as it was", def.key, uid);
                continue;
            }
            recipes.hideRecipeCategory(uid);
            hidden++;
        }
        return hidden;
    }

    private static int hideRecipes(IRecipeRegistry recipes, ResourceLocation key, RecipeSelector selector) {
        IRecipeCategory<?> crafting = recipes.getRecipeCategory(VanillaRecipeCategoryUid.CRAFTING);
        int hidden = 0;
        if (crafting != null) {
            for (IRecipeWrapper wrapper : recipes.getRecipeWrappers(crafting)) {
                ResourceLocation id = wrapper instanceof ICraftingRecipeWrapper ? ((ICraftingRecipeWrapper) wrapper).getRegistryName() : null;
                IRecipe recipe = id == null ? null : ForgeRegistries.RECIPES.getValue(id);
                if (recipe == null || !selector.selects(id, recipe)) { continue; }
                recipes.hideRecipe(wrapper, VanillaRecipeCategoryUid.CRAFTING);
                hidden++;
            }
        }
        if (hidden == 0) { ContentLog.LOGGER.error("Viewer file {} selects no crafting recipe; on 1.12.2 other recipes are hidden by their category in types", key); }
        return hidden;
    }

    private static int hideAnyCategory(IRecipeRegistry recipes, RecipeSelector selector) {
        int hidden = 0;
        for (IRecipeCategory<?> category : new ArrayList<>(recipes.getRecipeCategories())) {
            String uid = category.getUid();
            if (VanillaRecipeCategoryUid.CRAFTING.equals(uid)) { continue; }
            for (IRecipeWrapper wrapper : recipes.getRecipeWrappers(category)) {
                Ingredients held = new Ingredients();
                wrapper.getIngredients(held);
                List<ItemStack> in = flatten(held.getInputs(VanillaTypes.ITEM));
                List<ItemStack> out = flatten(held.getOutputs(VanillaTypes.ITEM));
                if (!selector.selectsAnyEntry(in, fluidNames(held.getInputs(VanillaTypes.FLUID)), out, fluidNames(held.getOutputs(VanillaTypes.FLUID)))) { continue; }
                recipes.hideRecipe(wrapper, uid);
                hidden++;
            }
        }
        return hidden;
    }

    private static List<ItemStack> flatten(List<List<ItemStack>> slots) {
        List<ItemStack> all = new ArrayList<>();
        for (List<ItemStack> slot : slots) { all.addAll(slot); }
        return all;
    }

    private static List<String> fluidNames(List<List<FluidStack>> slots) {
        List<String> names = new ArrayList<>();
        for (List<FluidStack> slot : slots) {
            for (FluidStack fluid : slot) {
                if (fluid != null) { names.add(fluid.getFluid().getName()); }
            }
        }
        return names;
    }

    static List<ItemStack> stacks(ResourceLocation key, List<String> texts) {
        List<ItemStack> stacks = new ArrayList<>();
        for (String text : texts) {
            if (text.startsWith("#")) {
                stacks.addAll(OreDictionary.getOres(text.substring(1), false));
                continue;
            }
            ItemStack stack = ContentStacks.parse(key, text, 1);
            if (!stack.isEmpty()) { stacks.add(stack); }
        }
        return stacks;
    }

    private static String subtype(ItemStack stack, List<String> tags) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) { return ISubtypeRegistry.ISubtypeInterpreter.NONE; }
        StringBuilder joined = new StringBuilder();
        for (String name : tags) {
            if (tag.hasKey(name)) { joined.append(name).append('=').append(tag.getTag(name)).append(';'); }
        }
        return joined.length() == 0 ? ISubtypeRegistry.ISubtypeInterpreter.NONE : joined.toString();
    }
}
