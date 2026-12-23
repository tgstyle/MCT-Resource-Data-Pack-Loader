package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public final class RecipeSwaps {
    private static final String ITEM_TAGS = Registries.tagsDirPath(Registries.ITEM);
    private static final String TYPE = "type";
    private static final Map<Identifier, ItemStackTemplate> ORIGINALS = new ConcurrentHashMap<>();
    private static final Map<String, Map<Identifier, Set<Identifier>>> INPUTS = new HashMap<>();
    private static final Set<Identifier> FILED = new HashSet<>();
    private static final String CRAFTTWEAKER = "com.blamejared.crafttweaker.";
    private static final Set<Identifier> TOUCHED = new HashSet<>();
    private static final Set<Identifier> LEFT = new HashSet<>();
    private static final Set<String> LEFT_TYPES = new HashSet<>();
    @Nullable private static volatile Map<Identifier, List<Identifier>> tagStore;
    private static int ingredients;
    private static int results;
    private static boolean indexed;

    private RecipeSwaps() {}

    public static void reload() {
        ORIGINALS.clear();
        INPUTS.clear();
        FILED.clear();
        TOUCHED.clear();
        LEFT.clear();
        LEFT_TYPES.clear();
        ingredients = 0;
        results = 0;
        indexed = false;
        SwapEntry.all();
    }

    public static <T> void tags(String directory, Map<Identifier, List<T>> built) {
        if (!ITEM_TAGS.equals(directory)) { return; }
        Map<Identifier, List<Identifier>> store = new HashMap<>();
        for (Map.Entry<Identifier, List<T>> entry : built.entrySet()) {
            List<Identifier> ids = new ArrayList<>();
            for (T value : entry.getValue()) {
                Identifier id = ItemSelection.id(value);
                if (id != null) { ids.add(id); }
            }
            store.put(entry.getKey(), List.copyOf(ids));
        }
        tagStore = store;
    }

    public static void clientTags() {
        Map<Identifier, List<Holder<Item>>> built = new HashMap<>();
        BuiltInRegistries.ITEM.getTags().forEach(named -> built.put(named.key().location(), named.stream().toList()));
        tags(ITEM_TAGS, built);
    }

    public static Map<Identifier, List<Identifier>> builtTags() {
        Map<Identifier, List<Identifier>> store = tagStore;
        return store == null ? Map.of() : store;
    }

    @Nullable public static ItemStackTemplate originalResult(Identifier id) { return ORIGINALS.get(id); }

    public static void apply(Map<Identifier, JsonElement> recipes, Function<JsonElement, Optional<Recipe<?>>> parse) {
        FILED.clear();
        FILED.addAll(recipes.keySet());
        pass(recipes, parse, true);
    }

    public static List<RecipeHolder<?>> scripted(List<RecipeHolder<?>> holders, DynamicOps<JsonElement> ops, Codec<Recipe<?>> codec) {
        RecipeSubject.use(ops, codec);
        Set<Identifier> filed = Set.copyOf(FILED);
        FILED.clear();
        if (SwapEntry.all().isEmpty()) { return holders; }
        boolean whole = filed.isEmpty();
        if (whole) { reload(); }
        indexed = false;
        Function<JsonElement, Optional<Recipe<?>>> parse = json -> Optional.of(codec.parse(ops, json).getOrThrow(JsonParseException::new));
        Map<Identifier, JsonElement> encoded = new LinkedHashMap<>();
        for (RecipeHolder<?> holder : holders) {
            Identifier id = holder.id().identifier();
            if (filed.contains(id) || crafttweaker(holder.value())) { continue; }
            JsonElement json = encoded(codec, ops, holder.value());
            if (json == null) { ContentLog.LOGGER.debug("Recipe {} did not encode for the scripted swap pass", id); }
            else { encoded.put(id, json); }
        }
        Map<Identifier, JsonElement> swapped = new LinkedHashMap<>(encoded);
        pass(swapped, parse, whole);
        List<RecipeHolder<?>> made = new ArrayList<>(holders.size());
        for (RecipeHolder<?> holder : holders) {
            Identifier id = holder.id().identifier();
            JsonElement json = swapped.get(id);
            Optional<Recipe<?>> recipe = json == null || json == encoded.get(id) ? Optional.empty() : parsed(id, json.getAsJsonObject(), parse, "scripted swap");
            if (recipe.isPresent()) {
                ResourceKey<Recipe<?>> key = ResourceKey.create(Registries.RECIPE, id);
                made.add(new RecipeHolder<>(key, recipe.get()));
            }
            else { made.add(holder); }
        }
        return made;
    }

    private static boolean crafttweaker(Recipe<?> recipe) { return recipe.getClass().getName().startsWith(CRAFTTWEAKER); }

    private static JsonElement encoded(Codec<Recipe<?>> codec, DynamicOps<JsonElement> ops, Recipe<?> recipe) {
        try { return codec.encodeStart(ops, recipe).result().orElse(null); }
        catch (RuntimeException ex) { return null; }
    }

    private static void pass(Map<Identifier, JsonElement> recipes, Function<JsonElement, Optional<Recipe<?>>> parse, boolean loud) {
        List<SwapEntry> entries = SwapEntry.all();
        if (entries.isEmpty()) { return; }
        Map<Identifier, List<Identifier>> tags = tagStore;
        for (SwapEntry entry : entries) {
            if (tags == null && entry.needsTags()) {
                if (loud) { ContentLog.LOGGER.error("A recipe swap names item tags but the built item tags were not seen for this reload, skipping it"); }
                continue;
            }
            Map<Identifier, List<Identifier>> known = tags == null ? Map.of() : tags;
            List<Identifier> held = entry.tagged() ? known.get(entry.to()) : null;
            if (entry.tagged() && held == null) {
                if (loud) { ContentLog.LOGGER.error("The to tag {} of a swap in {} is no item tag, skipping it", entry.to(), entry.key()); }
                continue;
            }
            Set<Identifier> from = entry.members(known);
            if (from.isEmpty()) { continue; }
            if (!indexed) { index(recipes, known); }
            Set<Identifier> targets = held == null ? Set.of(entry.to()) : Set.copyOf(held);
            RecipeSwapJson walker = new RecipeSwapJson(from, entry.to(), entry.data(), entry.output(), entry.tagged(), known);
            for (Map.Entry<Identifier, JsonElement> each : recipes.entrySet()) { swap(entry, walker, targets, each, parse, known); }
        }
    }

    public static void report() {
        if (SwapEntry.all().isEmpty()) { return; }
        Summary.info("recipes.swapped", "Replaced " + ingredients + " ingredient(s) and " + results + " result(s) in " + TOUCHED.size() + " recipe(s)");
        if (!LEFT.isEmpty()) { Summary.info("recipes.swapped.left", "Left " + LEFT.size() + " recipe(s) alone, they name a replaced item in a form RDPL cannot rewrite"); }
    }

    private static void index(Map<Identifier, JsonElement> recipes, Map<Identifier, List<Identifier>> tags) {
        indexed = true;
        for (Map.Entry<Identifier, JsonElement> each : recipes.entrySet()) {
            if (!each.getValue().isJsonObject()) { continue; }
            index(each.getValue().getAsJsonObject(), each.getKey(), tags);
        }
    }

    private static void index(JsonObject json, Identifier id, Map<Identifier, List<Identifier>> tags) {
        for (Identifier item : RecipeSwapJson.inputs(json, tags)) { input(type(json), item, id); }
    }

    static String type(JsonObject json) { return json.has(TYPE) && json.get(TYPE).isJsonPrimitive() ? json.get(TYPE).getAsString() : ""; }

    private static void swap(SwapEntry entry, RecipeSwapJson walker, Set<Identifier> targets, Map.Entry<Identifier, JsonElement> each, Function<JsonElement, Optional<Recipe<?>>> parse, Map<Identifier, List<Identifier>> tags) {
        Identifier id = each.getKey();
        if (id.getPath().startsWith("_") || !each.getValue().isJsonObject()) { return; }
        String type = type(each.getValue().getAsJsonObject());
        RecipeSubject subject = RecipeSubject.ofJson(id, each.getValue().getAsJsonObject(), parse);
        if (!entry.inScope(subject) && !entry.foreign(type)) { return; }
        if (entry.excludes(subject)) { return; }
        JsonObject copy = each.getValue().deepCopy().getAsJsonObject();
        RecipeSwapJson.Outcome found = entry.foreign(type) ? walker.rewriteForeign(copy, entry.paths()) : walker.rewrite(copy);
        for (String path : found.missing) { ContentLog.LOGGER.debug("Recipe {} has no {} for the swap in {}, leaving that path", id, path, entry.key()); }
        if (found.taggedResult) { ContentLog.LOGGER.info("Left the result of {} alone, a swap in {} to the tag {} cannot make a result", id, entry.key(), entry.to()); }
        if (found.taggedSlot) { ContentLog.LOGGER.info("Left a slot of {} alone, it is written as a tag and a swap in {} to the tag {} does not rewrite a tag slot", id, entry.key(), entry.to()); }
        if (!found.changed() && !found.typed) { return; }
        Optional<Recipe<?>> held = parsed(id, copy, parse, "swap");
        if (held.isEmpty()) {
            if (found.changed() && accepted(id, each.getValue().getAsJsonObject(), parse, entry, type)) {
                ContentLog.LOGGER.error("Left {} alone, its swapped form does not parse", id);
                left(id, type(copy));
            }
            return;
        }
        Recipe<?> parsed = held.get();
        boolean cooking = parsed instanceof AbstractCookingRecipe;
        if (!inScope(parsed, entry, type)) {
            ContentLog.LOGGER.debug("Recipe {} is of type {}, which a recipe swap does not touch", id, type(copy));
            return;
        }
        if (found.typed) { left(id, type(copy)); }
        if (!found.changed()) { return; }
        if (cooking && found.slots > 0 && collides(type(copy), targets, id)) {
            ContentLog.LOGGER.info("Did not swap the ingredient of {}: {} already smelts in another {} recipe", id, entry.to(), type(copy));
            return;
        }
        JsonObject current = each.getValue().getAsJsonObject();
        each.setValue(copy);
        TOUCHED.add(id);
        ingredients += found.slots;
        results += found.results;
        if (found.made != null) { ORIGINALS.computeIfAbsent(id, key -> original(key, current, parse, found.made)); }
        if (cooking && found.slots > 0) {
            unindex(type(copy), id);
            index(copy, id, tags);
        }
    }

    @Nullable private static ItemStackTemplate original(Identifier id, JsonObject current, Function<JsonElement, Optional<Recipe<?>>> parse, Identifier replaced) {
        Item item = ContentStacks.item(replaced);
        if (item == null || item == Items.AIR) { return null; }
        ItemStackTemplate made = parsed(id, current, parse, "swap").map(RecipeSwaps::shown).orElse(null);
        return made != null && made.item().value() == item ? made : new ItemStackTemplate(item);
    }

    @Nullable private static ItemStackTemplate shown(Recipe<?> recipe) {
        try {
            List<RecipeDisplay> displays = recipe.display();
            return !displays.isEmpty() && displays.getFirst().result() instanceof SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate stack) ? stack : null;
        }
        catch (RuntimeException ex) { return null; }
    }

    private static boolean accepted(Identifier id, JsonObject json, Function<JsonElement, Optional<Recipe<?>>> parse, SwapEntry entry, String type) {
        Optional<Recipe<?>> kept = parsed(id, json, parse, "swap");
        return kept.isPresent() && inScope(kept.get(), entry, type);
    }

    private static boolean inScope(Recipe<?> recipe, SwapEntry entry, String type) {
        boolean cooking = recipe instanceof AbstractCookingRecipe;
        return recipe.getType() == RecipeType.CRAFTING || cooking && entry.unscoped() || entry.foreign(type) || entry.scopeTypes(recipe);
    }

    private static void unindex(String type, Identifier id) {
        Map<Identifier, Set<Identifier>> inputs = INPUTS.get(type);
        if (inputs == null) { return; }
        for (Set<Identifier> holders : inputs.values()) { holders.remove(id); }
    }

    private static void input(String type, Identifier item, Identifier id) { INPUTS.computeIfAbsent(type, _ -> new HashMap<>()).computeIfAbsent(item, _ -> new HashSet<>()).add(id); }

    static Optional<Recipe<?>> parsed(Identifier id, JsonObject copy, Function<JsonElement, Optional<Recipe<?>>> parse, String pass) {
        try {
            Optional<Recipe<?>> recipe = parse.apply(copy);
            if (recipe.isEmpty()) { ContentLog.LOGGER.debug("Recipe {} gave no recipe during the {} pass, conditions dropped it", id, pass); }
            return recipe;
        }
        catch (IllegalArgumentException | JsonParseException ex) {
            ContentLog.LOGGER.debug("Recipe {} did not parse during the {} pass: {}", id, pass, ex.getMessage());
            return Optional.empty();
        }
    }

    private static boolean collides(String type, Set<Identifier> targets, Identifier id) {
        Map<Identifier, Set<Identifier>> inputs = INPUTS.get(type);
        if (inputs == null) { return false; }
        for (Identifier target : targets) {
            Set<Identifier> held = inputs.get(target);
            if (held == null) { continue; }
            for (Identifier other : held) {
                if (!other.equals(id)) { return true; }
            }
        }
        return false;
    }

    private static void left(Identifier id, String type) {
        if (!LEFT.add(id) || !LEFT_TYPES.add(type)) { return; }
        ContentLog.LOGGER.info("Left {} alone, a recipe of type {} names a replaced item where RDPL cannot rewrite it", id, type);
    }
}
