package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagManager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraftforge.common.crafting.CompoundIngredient;
import net.minecraftforge.common.crafting.PartialNBTIngredient;
import net.minecraftforge.registries.ForgeRegistries;

public final class RecipeSwaps {
    private static final String ITEM_TAGS = TagManager.getTagDir(Registries.ITEM);
    private static final String TYPE = "type";
    private static final Map<ResourceLocation, ItemStack> ORIGINALS = new HashMap<>();
    private static final Set<ResourceLocation> TOUCHED = new HashSet<>();
    private static final Set<ResourceLocation> LEFT = new HashSet<>();
    private static final Set<String> LEFT_TYPES = new HashSet<>();
    private static final Map<String, Map<ResourceLocation, Set<ResourceLocation>>> INPUTS = new HashMap<>();
    private static final Set<ResourceLocation> SEEN = new HashSet<>();
    @Nullable private static volatile Map<ResourceLocation, Set<ResourceLocation>> built;
    private static Map<ResourceLocation, Set<ResourceLocation>> active = Map.of();
    private static List<Swap> prepared = List.of();
    private static int ingredients;
    private static int results;

    private RecipeSwaps() {}

    public static void reload() {
        ORIGINALS.clear();
        TOUCHED.clear();
        LEFT.clear();
        LEFT_TYPES.clear();
        INPUTS.clear();
        SEEN.clear();
        prepared = List.of();
        ingredients = 0;
        results = 0;
    }

    public static <T> void tags(String directory, Map<ResourceLocation, Collection<T>> tags) {
        if (!ITEM_TAGS.equals(directory)) { return; }
        Map<ResourceLocation, Set<ResourceLocation>> members = new HashMap<>();
        for (Map.Entry<ResourceLocation, Collection<T>> tag : tags.entrySet()) {
            Set<ResourceLocation> ids = new LinkedHashSet<>();
            for (T value : tag.getValue()) {
                ResourceLocation id = ItemSelection.id(value);
                if (id != null) { ids.add(id); }
            }
            members.put(tag.getKey(), ids);
        }
        built = members;
        ContentLog.LOGGER.debug("Stored {} item tag(s) for recipe swaps", members.size());
    }

    static Map<ResourceLocation, Set<ResourceLocation>> tagView() {
        Map<ResourceLocation, Set<ResourceLocation>> stored = built;
        return stored == null ? Map.of() : stored;
    }

    public static Set<ResourceLocation> itemTag(ResourceLocation tag) { return tagView().getOrDefault(tag, Set.of()); }

    @Nullable public static ItemStack originalResult(ResourceLocation id) { return ORIGINALS.get(id); }

    public static void apply(Map<ResourceLocation, JsonElement> recipes, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        List<SwapEntry> entries = SwapEntry.all();
        if (entries.isEmpty()) { return; }
        Map<ResourceLocation, Set<ResourceLocation>> stored = built;
        active = stored == null ? Map.of() : stored;
        prepared = resolved(entries, stored != null);
        SEEN.addAll(recipes.keySet());
        for (Map.Entry<ResourceLocation, JsonElement> each : recipes.entrySet()) {
            if (each.getValue().isJsonObject()) { index(each.getValue().getAsJsonObject(), each.getKey(), active); }
        }
        for (Map.Entry<ResourceLocation, JsonElement> each : recipes.entrySet()) {
            ResourceLocation id = each.getKey();
            if (id.getPath().startsWith("_") || !each.getValue().isJsonObject()) { continue; }
            JsonObject current = each.getValue().getAsJsonObject();
            RecipeFacts facts = jsonFacts(id, current, parse, "swap scope");
            for (Swap swap : prepared) {
                if (!inputScope(swap.entry(), id, facts) && !swap.entry().foreign(type(current))) { continue; }
                JsonObject next = swap(swap, id, current, facts, parse);
                if (next != null) {
                    current = next;
                    facts = jsonFacts(id, current, parse, "swap scope");
                }
            }
            each.setValue(current);
        }
    }

    static RecipeFacts jsonFacts(ResourceLocation id, JsonObject json, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, String pass) {
        return RecipeFacts.ofJson(json, tagView(), () -> parsed(id, json, parse, pass));
    }

    private static boolean inputScope(SwapEntry entry, ResourceLocation id, RecipeFacts facts) { return entry.unscoped() || entry.inScope(id, facts); }

    private static List<Swap> resolved(List<SwapEntry> entries, boolean tagged) {
        List<Swap> swaps = new ArrayList<>();
        for (SwapEntry entry : entries) {
            Set<ResourceLocation> matched = new LinkedHashSet<>(entry.items());
            if (!entry.tags().isEmpty() && !tagged) {
                ContentLog.LOGGER.error("A recipe swap to {} names item tags, but the item tags were not built for this reload, skipping it", entry.to());
                continue;
            }
            Set<ResourceLocation> targets = entry.tagged() ? active.get(entry.to()) : Set.of(entry.to());
            if (targets == null) {
                ContentLog.LOGGER.error("The to tag {} of a swap in {} is no item tag, skipping it", entry.to(), entry.key());
                continue;
            }
            for (ResourceLocation tag : entry.tags()) {
                Set<ResourceLocation> held = active.get(tag);
                if (held == null) { ContentLog.LOGGER.debug("Recipe swap tag {} is no item tag", tag); }
                else { matched.addAll(held); }
            }
            if (!entry.tagged()) { matched.remove(entry.to()); }
            if (!matched.isEmpty()) { swaps.add(new Swap(entry, new RecipeSwapJson(matched, entry.to(), entry.data(), entry.output(), entry.tagged(), active), targets, matched)); }
        }
        return swaps;
    }

    @Nullable private static JsonObject swap(Swap swap, ResourceLocation id, JsonObject current, RecipeFacts facts, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        SwapEntry entry = swap.entry();
        RecipeSwapJson walker = swap.walker();
        if (entry.excepts() && entry.excludes(id, facts)) { return null; }
        String type = type(current);
        JsonObject copy = entry.foreign(type) ? walker.walkForeign(current, entry.paths()) : walker.walk(current);
        for (String path : walker.missing()) { ContentLog.LOGGER.debug("Recipe {} has no {} for the swap in {}, leaving that path", id, path, entry.key()); }
        if (walker.taggedResult()) { ContentLog.LOGGER.info("Left the result of {} alone, a swap in {} to the tag {} cannot make a result", id, entry.key(), entry.to()); }
        if (walker.taggedSlot()) { ContentLog.LOGGER.info("Left a slot of {} alone, it is written as a tag and a swap in {} to the tag {} does not rewrite a tag slot", id, entry.key(), entry.to()); }
        if (copy == null) {
            if (walker.left() && accepted(id, current, parse, entry, type)) { markLeft(id, current); }
            return null;
        }
        Recipe<?> made = parsed(id, copy, parse, "swap");
        if (made == null) {
            if (accepted(id, current, parse, entry, type)) {
                ContentLog.LOGGER.error("Left {} alone, its swapped form does not parse", id);
                markLeft(id, current);
            }
            return null;
        }
        if (!inScope(made, entry, type)) {
            ContentLog.LOGGER.debug("Recipe {} is not a crafting or cooking recipe this swap touches, leaving it", id);
            return null;
        }
        boolean smelting = made instanceof AbstractCookingRecipe && walker.ingredients() > 0;
        if (smelting && collides(type, id, swap.targets())) {
            ContentLog.LOGGER.info("Did not swap the ingredient of {}: {} already smelts in another {} recipe", id, entry.to(), type);
            return null;
        }
        if (smelting) {
            unindex(type, id);
            index(copy, id, active);
        }
        ingredients += walker.ingredients();
        results += walker.results();
        TOUCHED.add(id);
        ResourceLocation replaced = walker.replaced();
        if (replaced != null) { ORIGINALS.computeIfAbsent(id, key -> original(key, current, parse, replaced)); }
        if (walker.left()) { markLeft(id, current); }
        return copy;
    }

    @Nullable private static ItemStack original(ResourceLocation id, JsonObject current, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, ResourceLocation replaced) {
        Item item = ContentStacks.item(replaced);
        if (item == null) { return null; }
        Recipe<?> was = parsed(id, current, parse, "swap");
        ItemStack made = was == null ? ItemStack.EMPTY : RecipeTransfer.result(was);
        return made.is(item) ? made.copy() : new ItemStack(item);
    }

    private static boolean accepted(ResourceLocation id, JsonObject json, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, SwapEntry entry, String type) {
        Recipe<?> kept = parsed(id, json, parse, "swap");
        return kept != null && inScope(kept, entry, type);
    }

    private static boolean inScope(Recipe<?> recipe, SwapEntry entry, String type) {
        boolean cooking = recipe instanceof AbstractCookingRecipe;
        return recipe.getType() == RecipeType.CRAFTING || cooking && entry.unscoped() || entry.foreign(type) || entry.scopeHitsType(recipe);
    }

    @Nullable static Recipe<?> parsed(ResourceLocation id, JsonObject json, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, String pass) {
        try { return parse.apply(id, json); }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.debug("Recipe {} did not parse during the {} pass: {}", id, pass, ex.getMessage());
            return null;
        }
    }

    private static void markLeft(ResourceLocation id, JsonObject json) { markLeft(id, type(json)); }

    private static void markLeft(ResourceLocation id, String type) {
        if (!LEFT.add(id)) { return; }
        if (LEFT_TYPES.add(type)) { ContentLog.LOGGER.info("Left {} alone, a recipe of type {} names a replaced item where RDPL cannot rewrite it", id, type); }
    }

    static String type(JsonObject json) { return json.has(TYPE) && json.get(TYPE).isJsonPrimitive() ? json.get(TYPE).getAsString() : ""; }

    private static void index(JsonObject json, ResourceLocation id, Map<ResourceLocation, Set<ResourceLocation>> tags) {
        Map<ResourceLocation, Set<ResourceLocation>> byItem = null;
        for (ResourceLocation item : RecipeSwapJson.inputs(json, tags)) {
            if (byItem == null) { byItem = INPUTS.computeIfAbsent(type(json), k -> new HashMap<>()); }
            byItem.computeIfAbsent(item, k -> new HashSet<>()).add(id);
        }
    }

    private static void unindex(String type, ResourceLocation id) {
        Map<ResourceLocation, Set<ResourceLocation>> byItem = INPUTS.get(type);
        if (byItem == null) { return; }
        for (Set<ResourceLocation> holders : byItem.values()) { holders.remove(id); }
    }

    private static boolean collides(String type, ResourceLocation id, Set<ResourceLocation> targets) {
        Map<ResourceLocation, Set<ResourceLocation>> byItem = INPUTS.get(type);
        if (byItem == null) { return false; }
        for (ResourceLocation target : targets) {
            Set<ResourceLocation> holders = byItem.get(target);
            if (holders == null) { continue; }
            for (ResourceLocation holder : holders) {
                if (!holder.equals(id)) { return true; }
            }
        }
        return false;
    }

    private static void summarize() {
        Summary.info("recipes.swapped", "Replaced " + ingredients + " ingredient(s) and " + results + " result(s) in " + TOUCHED.size() + " recipe(s)");
        if (!LEFT.isEmpty()) { Summary.info("recipes.swapped.left", "Left " + LEFT.size() + " recipe(s) alone, they name a replaced item in a form RDPL cannot rewrite"); }
    }

    public static void scripted(Collection<Recipe<?>> recipes, Function<Recipe<?>, ItemStack> reader) {
        if (SwapEntry.all().isEmpty()) { return; }
        List<Recipe<?>> made = new ArrayList<>();
        Map<NonNullList<Ingredient>, List<Recipe<?>>> holders = new IdentityHashMap<>();
        for (Recipe<?> recipe : recipes) {
            NonNullList<Ingredient> list = storedIngredients(recipe);
            if (!list.isEmpty()) { holders.computeIfAbsent(list, k -> new ArrayList<>()).add(recipe); }
            if (SEEN.contains(recipe.getId())) { continue; }
            made.add(recipe);
            if (recipe instanceof AbstractCookingRecipe cooking) { index(cooking); }
        }
        for (Swap swap : prepared) {
            for (Recipe<?> recipe : made) {
                RecipeFacts facts = RecipeFacts.of(recipe.getId(), recipe, reader.apply(recipe));
                if (swap.entry().inScope(recipe.getId(), facts)) { swapMade(swap, recipe, facts, holders, reader); }
            }
        }
        summarize();
    }

    private static NonNullList<Ingredient> storedIngredients(Recipe<?> recipe) {
        NonNullList<Ingredient> shown = recipe.getIngredients();
        NonNullList<Ingredient> held = recipe instanceof ShapedRecipe shaped ? shaped.recipeItems : recipe instanceof ShapelessRecipe shapeless ? shapeless.ingredients : null;
        return held != null && sameIngredients(held, shown) ? held : shown;
    }

    private static boolean sameIngredients(List<Ingredient> held, List<Ingredient> shown) {
        if (held.size() != shown.size()) { return false; }
        for (int i = 0; i < held.size(); i++) {
            if (held.get(i) != shown.get(i)) { return false; }
        }
        return true;
    }

    private static void swapMade(Swap swap, Recipe<?> recipe, RecipeFacts facts, Map<NonNullList<Ingredient>, List<Recipe<?>>> holders, Function<Recipe<?>, ItemStack> reader) {
        ItemStack shown = reader.apply(recipe);
        if (swap.entry().excludes(recipe.getId(), facts)) { return; }
        boolean made = swap.entry().output() && hits(swap, shown);
        if (recipe instanceof AbstractCookingRecipe cooking) {
            if (!swap.entry().unscoped() && !swap.entry().scopeHitsType(recipe)) { return; }
            if (hits(swap, cooking.ingredient) && !collided(swap, cooking)) { cook(swap, cooking); }
            if (made && unwritten(swap, recipe, shown, reader)) { markLeft(recipe.getId(), serializer(recipe)); }
            return;
        }
        NonNullList<Ingredient> list = storedIngredients(recipe);
        boolean named = names(swap, list);
        if (!named && !made) { return; }
        boolean stuck = recipe.getType() != RecipeType.CRAFTING || named && !slots(swap, recipe, list, holders, reader);
        if (made && recipe.getType() == RecipeType.CRAFTING && unwritten(swap, recipe, shown, reader)) { stuck = true; }
        if (stuck) { markLeft(recipe.getId(), serializer(recipe)); }
    }

    private static boolean names(Swap swap, NonNullList<Ingredient> list) {
        for (Ingredient ingredient : list) {
            if (hits(swap, ingredient)) { return true; }
        }
        return false;
    }

    private static boolean hits(Swap swap, Ingredient ingredient) {
        for (ItemStack member : ingredient.getItems()) {
            if (hits(swap, member)) { return true; }
        }
        return false;
    }

    private static boolean hits(Swap swap, ItemStack stack) { return !stack.isEmpty() && swap.from().contains(ForgeRegistries.ITEMS.getKey(stack.getItem())); }

    private static boolean slots(Swap swap, Recipe<?> recipe, NonNullList<Ingredient> list, Map<NonNullList<Ingredient>, List<Recipe<?>>> holders, Function<Recipe<?>, ItemStack> reader) {
        List<Recipe<?>> held = holders.get(list);
        if (held == null) { return false; }
        for (Recipe<?> other : held) {
            if (SEEN.contains(other.getId()) || !swap.entry().inScope(other.getId(), RecipeFacts.of(other.getId(), other, reader.apply(other)))) { return false; }
        }
        Map<Ingredient, Ingredient> fresh = new IdentityHashMap<>();
        for (Ingredient each : list) {
            if (!fresh.containsKey(each)) { fresh.put(each, replacement(swap, each)); }
        }
        Ingredient[] next = new Ingredient[list.size()];
        int changed = 0;
        for (int i = 0; i < next.length; i++) {
            Ingredient swapped = fresh.get(list.get(i));
            next[i] = swapped == null ? list.get(i) : swapped;
            if (swapped != null) { changed++; }
        }
        try {
            for (int i = 0; i < next.length; i++) {
                if (next[i] != list.get(i)) { list.set(i, next[i]); }
            }
        }
        catch (UnsupportedOperationException ex) { return false; }
        NonNullList<Ingredient> again = recipe.getIngredients();
        if (again.size() != next.length) { return false; }
        for (int i = 0; i < next.length; i++) {
            if (again.get(i) != next[i]) { return false; }
        }
        for (Recipe<?> other : held) {
            TOUCHED.add(other.getId());
            RecipeFacts.forget(other.getId());
        }
        ingredients += changed;
        return true;
    }

    @Nullable private static Ingredient replacement(Swap swap, Ingredient ingredient) {
        Item item = swap.entry().tagged() ? null : ContentStacks.item(swap.entry().to());
        if (item == null && !swap.entry().tagged()) { return null; }
        List<ItemStack> kept = new ArrayList<>();
        boolean hit = false;
        for (ItemStack member : ingredient.getItems()) {
            if (hits(swap, member)) { hit = true; }
            else { include(kept, member.copy()); }
        }
        if (!hit) { return null; }
        CompoundTag data = swap.entry().data();
        if (item != null && data != null) {
            Ingredient special = PartialNBTIngredient.of(item, data);
            return kept.isEmpty() ? special : CompoundIngredient.of(Ingredient.of(kept.toArray(new ItemStack[0])), special);
        }
        if (item != null) {
            include(kept, new ItemStack(item));
            return Ingredient.of(kept.toArray(new ItemStack[0]));
        }
        Ingredient tag = Ingredient.of(TagKey.create(Registries.ITEM, swap.entry().to()));
        return kept.isEmpty() ? tag : Ingredient.merge(List.of(Ingredient.of(kept.toArray(new ItemStack[0])), tag));
    }

    private static void include(List<ItemStack> stacks, ItemStack stack) {
        for (ItemStack held : stacks) {
            if (held.is(stack.getItem())) { return; }
        }
        stacks.add(stack);
    }

    private static boolean collided(Swap swap, AbstractCookingRecipe cooking) {
        String type = serializer(cooking);
        if (!collides(type, cooking.getId(), swap.targets())) { return false; }
        ContentLog.LOGGER.info("Did not swap the ingredient of {}: {} already smelts in another {} recipe", cooking.getId(), swap.entry().to(), type);
        return true;
    }

    private static void cook(Swap swap, AbstractCookingRecipe cooking) {
        Ingredient next = replacement(swap, cooking.ingredient);
        if (next == null) { return; }
        unindex(serializer(cooking), cooking.getId());
        cooking.ingredient = next;
        RecipeFacts.forget(cooking.getId());
        index(cooking);
        ingredients++;
        TOUCHED.add(cooking.getId());
    }

    private static void index(AbstractCookingRecipe cooking) {
        Map<ResourceLocation, Set<ResourceLocation>> byItem = INPUTS.computeIfAbsent(serializer(cooking), k -> new HashMap<>());
        for (ItemStack stack : cooking.ingredient.getItems()) { byItem.computeIfAbsent(ForgeRegistries.ITEMS.getKey(stack.getItem()), k -> new HashSet<>()).add(cooking.getId()); }
    }

    private static boolean unwritten(Swap swap, Recipe<?> recipe, ItemStack shown, Function<Recipe<?>, ItemStack> reader) {
        SwapEntry entry = swap.entry();
        if (entry.tagged()) {
            ContentLog.LOGGER.info("Left the result of {} alone, a swap in {} to the tag {} cannot make a result", recipe.getId(), entry.key(), entry.to());
            return false;
        }
        ItemStack held = stored(recipe);
        Item item = ContentStacks.item(entry.to());
        if (held == null || item == null) { return true; }
        ItemStack next = new ItemStack(item, shown.getCount());
        if (entry.data() != null) { next.getOrCreateTag().merge(entry.data()); }
        store(recipe, next);
        if (!reader.apply(recipe).is(item)) {
            store(recipe, held);
            return true;
        }
        ORIGINALS.putIfAbsent(recipe.getId(), shown.copy());
        results++;
        TOUCHED.add(recipe.getId());
        return false;
    }

    @Nullable private static ItemStack stored(Recipe<?> recipe) {
        if (recipe instanceof ShapedRecipe shaped) { return shaped.result; }
        if (recipe instanceof ShapelessRecipe shapeless) { return shapeless.result; }
        return recipe instanceof AbstractCookingRecipe cooking ? cooking.result : null;
    }

    private static void store(Recipe<?> recipe, ItemStack stack) {
        if (recipe instanceof ShapedRecipe shaped) { shaped.result = stack; }
        else if (recipe instanceof ShapelessRecipe shapeless) { shapeless.result = stack; }
        else if (recipe instanceof AbstractCookingRecipe cooking) { cooking.result = stack; }
    }

    private static String serializer(Recipe<?> recipe) {
        ResourceLocation key = ForgeRegistries.RECIPE_SERIALIZERS.getKey(recipe.getSerializer());
        return key == null ? "" : key.toString();
    }

    private record Swap(SwapEntry entry, RecipeSwapJson walker, Set<ResourceLocation> targets, Set<ResourceLocation> from) {}
}
