package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.generators.GeneratorFile;
import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraftforge.registries.IForgeRegistry;

public final class GeneratedRecipes {
    private static final Set<String> CRAFTING_TYPES = new HashSet<>(Arrays.asList("minecraft:crafting_shaped", "minecraft:crafting_shapeless", "forge:ore_shaped", "forge:ore_shapeless"));
    private static final Field ORES = ReflectionUtil.fieldOrNull(OreIngredient.class, "ores");

    private GeneratedRecipes() {}

    public static List<Map<String, String>> matches(GeneratorFile file, IForgeRegistry<IRecipe> registry) {
        RecipeSelector selector = selectorOf(file);
        if (selector == null) { return Collections.emptyList(); }
        Set<ResourceLocation> generated = GeneratorStore.recipeKeys();
        List<Map<String, String>> found = new ArrayList<>();
        for (ResourceLocation key : registry.getKeys()) {
            IRecipe recipe = registry.getValue(key);
            if (recipe == null || generated.contains(key) || !selector.selects(key, recipe)) { continue; }
            Map<String, String> fields = fieldsOf(key, recipe);
            if (fields != null) { found.add(fields); }
        }
        ContentLog.LOGGER.info("Generators {}: for_each.recipes matched {}", file.id(), found.size());
        return found;
    }

    public static boolean craftable(GeneratorFile file) {
        for (Map.Entry<String, JsonElement> entry : file.files().entrySet()) {
            String[] parts = entry.getKey().split("/");
            if (!PackManager.RECIPES.equals(parts[2])) { continue; }
            String type = entry.getValue().isJsonObject() ? Json.getString(entry.getValue().getAsJsonObject(), "type", "") : "";
            if (!CRAFTING_TYPES.contains(type)) {
                ContentLog.LOGGER.error("Generator {}: recipe type {} needs a bridge (step 7), skipping the file", file.id(), type);
                return false;
            }
        }
        return true;
    }

    @Nullable private static RecipeSelector selectorOf(GeneratorFile file) {
        if (!file.selector().isJsonObject()) {
            ContentLog.LOGGER.error("Generator {}: for_each.recipes must be an object, skipping the file", file.id());
            return null;
        }
        JsonObject json = file.selector().getAsJsonObject();
        Json.unknownKeys(json, "recipes", RecipeSelector.KEYS);
        RecipeSelector selector = new RecipeSelector();
        selector.read(file.id(), json);
        if (!selector.selectsNothing()) { return selector; }
        ContentLog.LOGGER.error("Generator {}: for_each.recipes selects no recipes, skipping the file", file.id());
        return null;
    }

    @Nullable private static Map<String, String> fieldsOf(ResourceLocation key, IRecipe recipe) {
        ItemStack result;
        String group;
        NonNullList<Ingredient> ingredients;
        try {
            result = recipe.getRecipeOutput();
            group = recipe.getGroup();
            ingredients = recipe.getIngredients();
        }
        catch (RuntimeException ex) { return null; }
        ResourceLocation item = result.isEmpty() ? null : result.getItem().getRegistryName();
        if (item == null) { return null; }
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("name", key.getPath());
        fields.put("id", key.toString());
        fields.put("namespace", key.getNamespace());
        fields.put("path", key.getPath());
        fields.put("group", group);
        fields.put("result.id", item.toString());
        fields.put("result.meta", String.valueOf(result.getMetadata()));
        fields.put("result.count", String.valueOf(result.getCount()));
        for (int index = 0; index < ingredients.size(); index++) {
            String text = textOf(ingredients.get(index));
            if (text == null) { continue; }
            fields.put("ingredients." + index, text);
            fields.putIfAbsent("ingredient", text);
        }
        return fields;
    }

    @Nullable private static String textOf(Ingredient ingredient) {
        if (ingredient instanceof OreIngredient) { return oreOf((OreIngredient) ingredient); }
        String text = null;
        for (ItemStack stack : ingredient.getMatchingStacks()) {
            ResourceLocation item = stack.isEmpty() ? null : stack.getItem().getRegistryName();
            if (item == null) { continue; }
            String each = item + "@" + stack.getMetadata();
            if (text != null && !text.equals(each)) { return null; }
            text = each;
        }
        return text;
    }

    @Nullable private static String oreOf(OreIngredient ingredient) {
        if (ORES == null) { return null; }
        try {
            Object ores = ORES.get(ingredient);
            for (String name : OreDictionary.getOreNames()) {
                if (OreDictionary.getOres(name, false) == ores) { return "#" + name; }
            }
        }
        catch (IllegalAccessException ex) { return null; }
        return null;
    }
}
