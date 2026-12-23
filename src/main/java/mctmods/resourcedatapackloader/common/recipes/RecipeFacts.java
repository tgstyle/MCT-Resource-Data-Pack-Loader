package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;

final class RecipeFacts {
    private static volatile Map<ResourceLocation, JsonElement> filed = Map.of();
    private static final Map<ResourceLocation, Held> HELD = new ConcurrentHashMap<>();
    @Nullable private static volatile HolderLookup.Provider registries;

    private RecipeFacts() {}

    static final class Held {
        private final Recipe<?> recipe;
        @Nullable private final JsonObject json;
        @Nullable private final RuntimeException failure;
        @Nullable private volatile RecipeWalk.Read read;

        private Held(Recipe<?> recipe, @Nullable JsonObject json, @Nullable RuntimeException failure) {
            this.recipe = recipe;
            this.json = json;
            this.failure = failure;
        }

        JsonObject json() {
            if (failure != null) { throw failure; }
            return json;
        }

        RecipeWalk.Read read() {
            RecipeWalk.Read memo = read;
            if (memo == null) {
                memo = RecipeWalk.read(json());
                read = memo;
            }
            return memo;
        }
    }

    static void attach(HolderLookup.Provider lookup) { registries = lookup; }

    static DynamicOps<Tag> tagOps() {
        HolderLookup.Provider provider = registries;
        return (provider != null ? provider : ContentStacks.registries()).createSerializationContext(NbtOps.INSTANCE);
    }

    static void begin() {
        filed = Map.of();
        HELD.clear();
    }

    static void index(Map<ResourceLocation, JsonElement> recipes) { filed = recipes; }

    static void sight(ResourceLocation id, Recipe<?> recipe) {
        if (filed.get(id) instanceof JsonObject object) { HELD.put(id, new Held(recipe, object, null)); }
    }

    static void dropIndex() { filed = Map.of(); }

    static Held of(ResourceLocation id, Recipe<?> recipe, @Nullable HolderLookup.Provider lookup) {
        Held held = HELD.get(id);
        if (held == null || held.recipe != recipe) {
            HolderLookup.Provider provider = lookup != null ? lookup : registries;
            if (provider == null) { throw new IllegalStateException("No registry access to read recipe " + id); }
            held = encode(recipe, provider);
            HELD.put(id, held);
        }
        if (held.failure != null) { throw held.failure; }
        return held;
    }

    private static Held encode(Recipe<?> recipe, HolderLookup.Provider provider) {
        try {
            return new Held(recipe, written(recipe, provider), null);
        } catch (RuntimeException ex) {
            if (recipe instanceof ShapedRecipe shaped) {
                try {
                    JsonObject object = written(new ShapedRecipe(shaped.getGroup(), shaped.category(), repacked(shaped), shaped.getResultItem(provider), shaped.showNotification()), provider);
                    object.addProperty("type", String.valueOf(BuiltInRegistries.RECIPE_SERIALIZER.getKey(shaped.getSerializer())));
                    return new Held(recipe, object, null);
                } catch (RuntimeException again) { ex.addSuppressed(again); }
            }
            return new Held(recipe, null, ex);
        }
    }

    private static JsonObject written(Recipe<?> recipe, HolderLookup.Provider provider) {
        JsonElement encoded = Recipe.CODEC.encodeStart(provider.createSerializationContext(JsonOps.INSTANCE), recipe).getOrThrow(JsonParseException::new);
        if (!(encoded instanceof JsonObject object)) { throw new IllegalStateException("Recipe did not encode to an object"); }
        return object;
    }

    private static ShapedRecipePattern repacked(ShapedRecipe recipe) {
        Map<Character, Ingredient> key = new HashMap<>();
        List<String> rows = new ArrayList<>();
        for (int y = 0; y < recipe.getHeight(); y++) {
            StringBuilder row = new StringBuilder();
            for (int x = 0; x < recipe.getWidth(); x++) {
                int slot = x + y * recipe.getWidth();
                Ingredient ingredient = recipe.getIngredients().get(slot);
                char symbol = ingredient.isEmpty() ? ' ' : (char) ('A' + slot);
                if (symbol != ' ') { key.put(symbol, ingredient); }
                row.append(symbol);
            }
            rows.add(row.toString());
        }
        return ShapedRecipePattern.of(key, rows);
    }
}
