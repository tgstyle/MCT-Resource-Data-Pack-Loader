package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;

public final class RecipeSwaps {
    private static final String ITEM_TAGS = Registries.tagsDirPath(Registries.ITEM);
    private static final String TYPE = "type";
    private static final String CRAFTTWEAKER = "com.blamejared.crafttweaker.";
    private static final Map<ResourceLocation, ItemStack> ORIGINALS = new HashMap<>();
    private static final Set<ResourceLocation> TOUCHED = new HashSet<>();
    private static final Set<ResourceLocation> LEFT = new HashSet<>();
    private static final Set<String> LEFT_TYPES = new HashSet<>();
    private static final Map<String, Map<ResourceLocation, Set<ResourceLocation>>> INPUTS = new HashMap<>();
    private static final Set<ResourceLocation> FILED = new HashSet<>();
    @Nullable private static volatile Map<ResourceLocation, Set<ResourceLocation>> built;
    private static Map<ResourceLocation, Set<ResourceLocation>> active = Map.of();
    private static int ingredients;
    private static int results;

    private RecipeSwaps() {}

    public static void reload() {
        ORIGINALS.clear();
        TOUCHED.clear();
        LEFT.clear();
        LEFT_TYPES.clear();
        INPUTS.clear();
        FILED.clear();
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

    public static void clientTags(HolderLookup.Provider registries) {
        Map<ResourceLocation, Collection<Holder<Item>>> found = new HashMap<>();
        BuiltInRegistries.ITEM.getTags().forEach(tag -> found.put(tag.getFirst().location(), tag.getSecond().stream().toList()));
        tags(ITEM_TAGS, found);
        RecipeFacts.attach(registries);
    }

    static Map<ResourceLocation, Set<ResourceLocation>> itemTags() {
        Map<ResourceLocation, Set<ResourceLocation>> stored = built;
        return stored == null ? Map.of() : stored;
    }

    @Nullable public static ItemStack originalResult(ResourceLocation id) { return ORIGINALS.get(id); }

    public static void apply(Map<ResourceLocation, JsonElement> recipes, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        FILED.clear();
        FILED.addAll(recipes.keySet());
        pass(recipes, parse, true);
    }

    public static Map<ResourceLocation, RecipeHolder<?>> scripted(Map<ResourceLocation, RecipeHolder<?>> byName, HolderLookup.Provider registries) {
        Set<ResourceLocation> filed = Set.copyOf(FILED);
        FILED.clear();
        if (SwapEntry.all().isEmpty()) { return byName; }
        boolean whole = filed.isEmpty();
        if (whole) { reload(); }
        DynamicOps<JsonElement> ops = registries.createSerializationContext(JsonOps.INSTANCE);
        BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse = (id, json) -> Recipe.CODEC.parse(ops, json).getOrThrow(JsonParseException::new);
        Map<ResourceLocation, JsonElement> encoded = new LinkedHashMap<>();
        for (RecipeHolder<?> holder : byName.values()) {
            if (filed.contains(holder.id()) || crafttweaker(holder.value())) { continue; }
            JsonElement json = encoded(ops, holder.value());
            if (json == null) { ContentLog.LOGGER.debug("Recipe {} did not encode for the scripted swap pass", holder.id()); }
            else { encoded.put(holder.id(), json); }
        }
        Map<ResourceLocation, JsonElement> swapped = new LinkedHashMap<>(encoded);
        pass(swapped, parse, whole);
        summarize();
        Map<ResourceLocation, RecipeHolder<?>> made = new LinkedHashMap<>(byName);
        boolean changed = false;
        for (Map.Entry<ResourceLocation, JsonElement> each : swapped.entrySet()) {
            if (each.getValue() == encoded.get(each.getKey())) { continue; }
            Recipe<?> recipe = parsed(each.getKey(), each.getValue().getAsJsonObject(), parse, "scripted swap");
            if (recipe == null) { continue; }
            made.put(each.getKey(), new RecipeHolder<>(each.getKey(), recipe));
            changed = true;
        }
        return changed ? made : byName;
    }

    private static boolean crafttweaker(Recipe<?> recipe) { return recipe.getClass().getName().startsWith(CRAFTTWEAKER); }

    private static JsonElement encoded(DynamicOps<JsonElement> ops, Recipe<?> recipe) {
        try { return Recipe.CODEC.encodeStart(ops, recipe).result().orElse(null); }
        catch (RuntimeException ex) { return null; }
    }

    private static void pass(Map<ResourceLocation, JsonElement> recipes, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, boolean loud) {
        List<SwapEntry> entries = SwapEntry.all();
        if (entries.isEmpty()) { return; }
        Map<ResourceLocation, Set<ResourceLocation>> stored = built;
        active = stored == null ? Map.of() : stored;
        List<Swap> swaps = resolved(entries, stored != null, loud);
        for (Map.Entry<ResourceLocation, JsonElement> each : recipes.entrySet()) {
            if (each.getValue().isJsonObject()) { index(each.getValue().getAsJsonObject(), each.getKey(), active); }
        }
        for (Map.Entry<ResourceLocation, JsonElement> each : recipes.entrySet()) {
            ResourceLocation id = each.getKey();
            if (id.getPath().startsWith("_") || !each.getValue().isJsonObject()) { continue; }
            JsonObject current = each.getValue().getAsJsonObject();
            RecipeSubject subject = RecipeSubject.ofJson(id, current, parse, active);
            for (Swap swap : swaps) {
                if (!inputScope(swap.entry(), subject) && !swap.entry().foreign(type(current))) { continue; }
                JsonObject next = swap(swap, id, current, subject, parse);
                if (next != null) {
                    current = next;
                    subject = RecipeSubject.ofJson(id, current, parse, active);
                }
            }
            each.setValue(current);
        }
    }

    private static boolean inputScope(SwapEntry entry, RecipeSubject subject) { return entry.unscoped() || entry.inScope(subject); }

    private static List<Swap> resolved(List<SwapEntry> entries, boolean tagged, boolean loud) {
        List<Swap> swaps = new ArrayList<>();
        for (SwapEntry entry : entries) {
            if (!entry.tags().isEmpty() && !tagged) {
                if (loud) { ContentLog.LOGGER.error("A recipe swap to {} names item tags, but the item tags were not built for this reload, skipping it", entry.to()); }
                continue;
            }
            Set<ResourceLocation> targets = entry.tagged() ? active.get(entry.to()) : Set.of(entry.to());
            if (targets == null) {
                if (loud) { ContentLog.LOGGER.error("The to tag {} of a swap in {} is no item tag, skipping it", entry.to(), entry.key()); }
                continue;
            }
            Set<ResourceLocation> matched = entry.members(active);
            if (!matched.isEmpty()) { swaps.add(new Swap(entry, new RecipeSwapJson(matched, entry.to(), entry.data(), entry.output(), entry.tagged(), active), targets)); }
        }
        return swaps;
    }

    @Nullable private static JsonObject swap(Swap swap, ResourceLocation id, JsonObject current, RecipeSubject subject, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        SwapEntry entry = swap.entry();
        RecipeSwapJson walker = swap.walker();
        if (entry.excepts() && entry.excludes(subject)) { return null; }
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
        ItemStack made = was == null ? ItemStack.EMPTY : was.getResultItem(ContentStacks.registries());
        return made.is(item) ? made.copy() : new ItemStack(item);
    }

    private static boolean accepted(ResourceLocation id, JsonObject json, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, SwapEntry entry, String type) {
        Recipe<?> kept = parsed(id, json, parse, "swap");
        return kept != null && inScope(kept, entry, type);
    }

    private static boolean inScope(Recipe<?> recipe, SwapEntry entry, String type) {
        boolean cooking = recipe instanceof AbstractCookingRecipe;
        return recipe.getType() == RecipeType.CRAFTING || cooking && entry.unscoped() || entry.foreign(type) || entry.reaches(recipe);
    }

    @Nullable static Recipe<?> parsed(ResourceLocation id, JsonObject json, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, String pass) {
        try { return parse.apply(id, json); }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.debug("Recipe {} did not parse during the {} pass: {}", id, pass, ex.getMessage());
            return null;
        }
    }

    private static void markLeft(ResourceLocation id, JsonObject json) {
        if (!LEFT.add(id)) { return; }
        String type = type(json);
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

    private record Swap(SwapEntry entry, RecipeSwapJson walker, Set<ResourceLocation> targets) {}
}
