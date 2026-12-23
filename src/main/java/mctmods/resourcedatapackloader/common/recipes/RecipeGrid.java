package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

final class RecipeGrid {
    private final int width;
    private final int height;
    private final List<Cell> cells;

    private record Cell(Set<Item> items, @Nullable TagKey<Item> tag) {
        static final Cell EMPTY = new Cell(Set.of(), null);

        Set<Item> wanted() {
            if (tag == null) { return items; }
            Set<Item> found = new LinkedHashSet<>();
            ITagManager<Item> tags = ForgeRegistries.ITEMS.tags();
            if (tags != null) { tags.getTag(tag).forEach(found::add); }
            return found;
        }
    }

    private RecipeGrid(int width, int height, List<Cell> cells) {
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
        List<Cell> cells = new ArrayList<>();
        for (JsonElement entry : list) { cells.add(cell(file, entry.getAsString())); }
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
        if (rows.isEmpty() || width == 0) {
            ContentLog.LOGGER.error("The grid pattern in {} is empty, so it selects nothing", file);
            return null;
        }
        List<Cell> cells = new ArrayList<>();
        for (JsonElement row : rows) {
            String text = row.getAsString();
            if (text.length() != width) {
                ContentLog.LOGGER.error("The grid pattern rows in {} are not all the same width, so it selects nothing", file);
                return null;
            }
            for (char symbol : text.toCharArray()) {
                if (symbol == ' ') {
                    cells.add(Cell.EMPTY);
                    continue;
                }
                String name = String.valueOf(symbol);
                if (!key.has(name)) {
                    ContentLog.LOGGER.error("The grid pattern in {} uses '{}', which its key does not define, so it selects nothing", file, symbol);
                    return null;
                }
                cells.add(cell(file, key.get(name).getAsString()));
            }
        }
        return new RecipeGrid(width, rows.size(), cells);
    }

    private static Cell cell(ResourceLocation file, String text) {
        if (text.startsWith("#")) {
            ResourceLocation tag = Registered.tagId(text);
            if (tag != null) { return new Cell(Set.of(), TagKey.create(Registries.ITEM, tag)); }
            ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", text, file);
            return Cell.EMPTY;
        }
        Item item = ContentStacks.find(file, text);
        return item == null ? Cell.EMPTY : new Cell(Set.of(item), null);
    }

    private static Set<Item> items(Ingredient ingredient) {
        Set<Item> found = new LinkedHashSet<>();
        for (ItemStack stack : ingredient.getItems()) { found.add(stack.getItem()); }
        return found;
    }

    boolean matches(Recipe<?> recipe) {
        if (recipe.getType() != RecipeType.CRAFTING) { return false; }
        if (width == 0) { return !(recipe instanceof IShapedRecipe<?>) && sameBag(recipe.getIngredients().stream().map(RecipeGrid::items).toList()); }
        if (!(recipe instanceof IShapedRecipe<?> shaped) || shaped.getRecipeWidth() != width || shaped.getRecipeHeight() != height) { return false; }
        List<Set<Item>> have = recipe.getIngredients().stream().map(RecipeGrid::items).toList();
        return have.size() == cells.size() && (sameCells(have, false) || sameCells(have, true));
    }

    private boolean sameCells(List<Set<Item>> have, boolean mirrored) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int from = mirrored ? width - 1 - x : x;
                if (!cells.get(y * width + x).wanted().equals(have.get(y * width + from))) { return false; }
            }
        }
        return true;
    }

    private boolean sameBag(List<Set<Item>> have) {
        List<Set<Item>> left = new ArrayList<>(have.stream().filter(each -> !each.isEmpty()).toList());
        for (Cell cell : cells) {
            Set<Item> wanted = cell.wanted();
            if (!wanted.isEmpty() && !left.remove(wanted)) { return false; }
        }
        return left.isEmpty();
    }
}
