package mctmods.resourcedatapackloader.common.recipes;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;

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
            JsonElement encoded = Recipe.CODEC.encodeStart(provider.createSerializationContext(JsonOps.INSTANCE), recipe).getOrThrow(JsonParseException::new);
            if (!(encoded instanceof JsonObject object)) { throw new IllegalStateException("Recipe did not encode to an object"); }
            return new Held(recipe, object, null);
        } catch (RuntimeException ex) {
            return new Held(recipe, null, ex);
        }
    }
}
