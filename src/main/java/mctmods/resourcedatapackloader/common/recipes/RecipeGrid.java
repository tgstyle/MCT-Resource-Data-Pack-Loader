package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraftforge.oredict.OreDictionary;

final class RecipeGrid {
    private final int width;
    private final int height;
    private final List<Set<String>> cells;

    private RecipeGrid(int width, int height, List<Set<String>> cells) {
        this.width = width;
        this.height = height;
        this.cells = cells;
    }

    @Nullable static RecipeGrid read(ResourceLocation file, JsonElement element) {
        try {
            if (element.isJsonArray()) { return shapeless(file, element.getAsJsonArray()); }
            if (element.isJsonObject()) { return shaped(file, element.getAsJsonObject()); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("The grid in {} is not readable: {}", file, ex.getMessage());
            return null;
        }
        ContentLog.LOGGER.error("The grid in {} must be a list of ingredients or an object with a pattern and a key, so it selects nothing", file);
        return null;
    }

    private static RecipeGrid shapeless(ResourceLocation file, JsonArray list) {
        List<Set<String>> cells = new ArrayList<>();
        for (JsonElement entry : list) { cells.add(tokens(file, entry.getAsString())); }
        return new RecipeGrid(0, 0, cells);
    }

    @Nullable private static RecipeGrid shaped(ResourceLocation file, JsonObject json) {
        if (!json.has("pattern") || !json.get("pattern").isJsonArray() || !json.has("key") || !json.get("key").isJsonObject()) {
            ContentLog.LOGGER.error("The grid in {} needs a pattern list and a key object, so it selects nothing", file);
            return null;
        }
        JsonArray rows = json.getAsJsonArray("pattern");
        JsonObject key = json.getAsJsonObject("key");
        int width = 0;
        for (JsonElement row : rows) { width = Math.max(width, row.getAsString().length()); }
        if (rows.size() == 0 || width == 0) {
            ContentLog.LOGGER.error("The grid pattern in {} is empty, so it selects nothing", file);
            return null;
        }
        List<Set<String>> cells = new ArrayList<>();
        for (JsonElement row : rows) {
            String text = row.getAsString();
            if (text.length() != width) {
                ContentLog.LOGGER.error("The grid pattern rows in {} are not all the same width, so it selects nothing", file);
                return null;
            }
            for (char symbol : text.toCharArray()) {
                if (symbol == ' ') {
                    cells.add(Collections.emptySet());
                    continue;
                }
                String name = String.valueOf(symbol);
                if (!key.has(name)) {
                    ContentLog.LOGGER.error("The grid pattern in {} uses '{}', which its key does not define, so it selects nothing", file, symbol);
                    return null;
                }
                cells.add(tokens(file, key.get(name).getAsString()));
            }
        }
        return new RecipeGrid(width, rows.size(), cells);
    }

    private static Set<String> tokens(ResourceLocation file, String text) {
        Set<String> found = new LinkedHashSet<>();
        if (text.startsWith("#")) {
            for (ItemStack stack : OreDictionary.getOres(text.substring(1))) { found.add(token(stack)); }
            return found;
        }
        ItemStack stack = ContentStacks.parse(file, text, 1);
        if (!stack.isEmpty()) { found.add(token(stack)); }
        return found;
    }

    private static String token(ItemStack stack) {
        ResourceLocation name = stack.getItem().getRegistryName();
        return name + "@" + stack.getItemDamage();
    }

    private static Set<String> tokens(Ingredient ingredient) {
        Set<String> found = new LinkedHashSet<>();
        for (ItemStack stack : ingredient.getMatchingStacks()) {
            if (!stack.isEmpty()) { found.add(token(stack)); }
        }
        return found;
    }

    boolean matches(IRecipe recipe) {
        List<Set<String>> have = new ArrayList<>();
        for (Ingredient ingredient : recipe.getIngredients()) { have.add(tokens(ingredient)); }
        if (width == 0) { return !(recipe instanceof IShapedRecipe) && sameBag(have); }
        if (!(recipe instanceof IShapedRecipe)) { return false; }
        IShapedRecipe shaped = (IShapedRecipe) recipe;
        if (shaped.getRecipeWidth() != width || shaped.getRecipeHeight() != height || have.size() != cells.size()) { return false; }
        return sameCells(have, false) || sameCells(have, true);
    }

    private boolean sameCells(List<Set<String>> have, boolean mirrored) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int from = mirrored ? width - 1 - x : x;
                if (!cells.get(y * width + x).equals(have.get(y * width + from))) { return false; }
            }
        }
        return true;
    }

    private boolean sameBag(List<Set<String>> have) {
        List<Set<String>> left = new ArrayList<>();
        for (Set<String> cell : have) {
            if (!cell.isEmpty()) { left.add(cell); }
        }
        List<Set<String>> wanted = new ArrayList<>();
        for (Set<String> cell : cells) {
            if (!cell.isEmpty()) { wanted.add(cell); }
        }
        if (left.size() != wanted.size()) { return false; }
        for (Set<String> cell : wanted) {
            if (!left.remove(cell)) { return false; }
        }
        return left.isEmpty();
    }
}
