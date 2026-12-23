package mctmods.resourcedatapackloader.common.recipes;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.json.Json;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;

final class RecipeSubject {
    private final ResourceLocation id;
    @Nullable private final JsonObject json;
    @Nullable private final BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse;
    private final Map<ResourceLocation, Set<ResourceLocation>> tags;
    @Nullable private Recipe<?> recipe;
    @Nullable private final ItemStack judged;
    @Nullable private final HolderLookup.Provider lookup;
    private boolean parsedOnce;
    @Nullable private RecipeWalk.Read read;
    private final Map<ResourceLocation, Set<ResourceLocation>> members = new HashMap<>();

    private RecipeSubject(ResourceLocation id, @Nullable JsonObject json, @Nullable BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, Map<ResourceLocation, Set<ResourceLocation>> tags, @Nullable Recipe<?> recipe, @Nullable ItemStack judged, @Nullable HolderLookup.Provider lookup) {
        this.id = id;
        this.json = json;
        this.parse = parse;
        this.tags = tags;
        this.recipe = recipe;
        this.judged = judged;
        this.lookup = lookup;
    }

    static RecipeSubject ofJson(ResourceLocation id, JsonObject json, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, Map<ResourceLocation, Set<ResourceLocation>> tags) {
        return new RecipeSubject(id, json, parse, tags, null, null, null);
    }

    static RecipeSubject ofRecipe(ResourceLocation id, Recipe<?> recipe, ItemStack judged, @Nullable HolderLookup.Provider lookup) {
        return new RecipeSubject(id, null, null, Map.of(), recipe, judged, lookup);
    }

    ResourceLocation id() { return id; }

    @Nullable ItemStack judged() { return judged; }

    @Nullable Recipe<?> recipe() { return recipe; }

    @Nullable String typeId() {
        if (json != null && !parsedOnce) {
            parsedOnce = true;
            recipe = RecipeSwaps.parsed(id, json, parse, "recipe selector");
        }
        if (recipe == null) { return null; }
        ResourceLocation key = BuiltInRegistries.RECIPE_TYPE.getKey(recipe.getType());
        return key == null ? null : key.toString();
    }

    String typeName() { return RecipeSwaps.type(json()); }

    String group() {
        if (json != null) { return Json.getString(json, "group", ""); }
        return recipe == null ? "" : recipe.getGroup();
    }

    JsonObject json() { return json != null ? json : RecipeFacts.of(id, recipe, lookup).json(); }

    RecipeWalk.Read read() {
        if (json == null) { return RecipeFacts.of(id, recipe, lookup).read(); }
        if (read == null) { read = RecipeWalk.read(json); }
        return read;
    }

    Set<ResourceLocation> members(ResourceLocation tag) {
        if (json != null) { return tags.getOrDefault(tag, Set.of()); }
        Set<ResourceLocation> memo = members.get(tag);
        if (memo == null) {
            memo = new HashSet<>();
            Set<ResourceLocation> found = memo;
            BuiltInRegistries.ITEM.getTag(TagKey.create(Registries.ITEM, tag)).ifPresent(named -> named.forEach(holder -> {
                ResourceLocation item = ItemSelection.id(holder);
                if (item != null) { found.add(item); }
            }));
            members.put(tag, memo);
        }
        return memo;
    }
}
