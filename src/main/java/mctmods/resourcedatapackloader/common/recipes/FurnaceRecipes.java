package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;

public final class FurnaceRecipes {
    private static final String REMOVE = "remove";
    private static final String ADD = "add";
    private static final String INPUT = "input";
    private static final String RESULT = "result";
    private static final String OUTPUT = "output";
    private static final String COUNT = "count";
    private static final String EXPERIENCE = "experience";
    private static final String REQUIRES = "requires";
    private static final String TIME = "time";
    private static final String FUEL_CONVERSIONS = "fuel_conversions";
    private static final String SMELTED_KEY = "smelted";
    private static final String FUEL = "fuel";
    private static final String LEAVES = "leaves";
    private static final List<String> FILE_KEYS = List.of(REQUIRES, REMOVE, ADD, FUEL_CONVERSIONS);
    private static final List<String> REMOVE_KEYS = List.of(RESULT, INPUT);
    private static final List<String> ADD_KEYS = List.of(INPUT, OUTPUT, COUNT, EXPERIENCE, TIME);
    private static final List<String> CONVERSION_KEYS = List.of(SMELTED_KEY, FUEL, LEAVES);
    private static final int VANILLA_TIME = 200;
    private static final int KEPT = Integer.MAX_VALUE;
    private static final List<Removal> REMOVALS = new ArrayList<>();
    private static final List<Pending> ADDITIONS = new ArrayList<>();
    private static final List<Smelted> SMELTED = new ArrayList<>();
    private static final Map<Item, Integer> TIMES = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static int order;
    private static int removed;
    private static int added;

    private FurnaceRecipes() {}

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        REMOVALS.clear();
        ADDITIONS.clear();
        FurnaceConversions.clear();
        order = 0;
        if (!Config.recipes.furnace()) { return; }
        Json.eachObject(PackManager.FURNACE, "furnace file", FurnaceRecipes::read);
    }

    public static void begin() {
        SMELTED.clear();
        TIMES.clear();
        removed = 0;
        added = 0;
        for (Removal removal : REMOVALS) { removal.matched = 0; }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (json.has(REMOVE)) { for (JsonElement element : Json.getJsonArray(json, REMOVE)) { removal(key, element); } }
        if (json.has(ADD)) {
            int index = 0;
            for (JsonElement element : Json.getJsonArray(json, ADD)) { addition(key, element, index++); }
        }
        if (json.has(FUEL_CONVERSIONS)) { for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, FUEL_CONVERSIONS), "A fuel conversion in {} is not an object, skipping it", key)) { conversion(key, element); } }
    }

    private static void conversion(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, FUEL_CONVERSIONS, CONVERSION_KEYS);
        String smelted = Json.getString(json, SMELTED_KEY, "");
        String fuel = Json.getString(json, FUEL, "");
        String leaves = Json.getString(json, LEAVES, "");
        if (smelted.isEmpty() || fuel.isEmpty() || leaves.isEmpty()) {
            ContentLog.LOGGER.error("A fuel conversion in {} needs a smelted item, a fuel and a leaves item, skipping it", key);
            return;
        }
        FurnaceConversions.add(key, smelted, fuel, leaves);
    }

    private static void removal(ResourceLocation key, JsonElement element) {
        JsonObject json = element.isJsonObject() ? element.getAsJsonObject() : null;
        if (json != null) { Json.unknownKeys(json, REMOVE, REMOVE_KEYS); }
        String result = json == null ? element.getAsString() : Json.getString(json, RESULT, "");
        String input = json == null ? "" : Json.getString(json, INPUT, "");
        Item resultItem = result.isEmpty() ? null : ContentStacks.find(key, result);
        TagKey<Item> inputTag = tagOf(key, input);
        Item inputItem = input.isEmpty() || inputTag != null ? null : ContentStacks.find(key, input);
        if (resultItem == null && inputItem == null && inputTag == null) {
            ContentLog.LOGGER.error("A removal in {} names neither an input nor a result, skipping it", key);
            return;
        }
        REMOVALS.add(new Removal(key, result.isEmpty() ? input : result, inputItem, inputTag, resultItem, order++));
    }

    @Nullable private static TagKey<Item> tagOf(ResourceLocation key, String text) {
        if (!text.startsWith("#")) { return null; }
        ResourceLocation tag = Registered.tagId(text);
        if (tag == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", text, key); }
        return tag == null ? null : TagKey.create(Registries.ITEM, tag);
    }

    private static void addition(ResourceLocation key, JsonElement element, int index) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("An addition in {} is not an object, skipping it", key);
            return;
        }
        JsonObject json = element.getAsJsonObject();
        Json.unknownKeys(json, ADD, ADD_KEYS);
        String inputName = Json.getString(json, INPUT, "");
        String outputName = Json.getString(json, OUTPUT, "");
        if (inputName.isEmpty() || outputName.isEmpty()) {
            ContentLog.LOGGER.error("An addition in {} needs both an input and an output, skipping it", key);
            return;
        }
        TagKey<Item> tag = tagOf(key, inputName);
        Item input = tag == null ? ContentStacks.find(key, inputName) : null;
        ItemStack output = ContentStacks.parse(key, outputName, Json.getInt(json, COUNT, 1));
        int time = Json.atLeast(json, TIME, VANILLA_TIME, 1);
        if (input == null && tag == null || output.isEmpty()) { return; }
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(key.getNamespace(), PackManager.FURNACE + "/" + key.getPath() + "/" + index);
        ADDITIONS.add(new Pending(key, id, input, tag, output, Json.getFloat(json, EXPERIENCE, 0.0F), time, order++));
    }

    public static boolean resolvedAtLoad() {
        if (!ADDITIONS.isEmpty()) { return false; }
        for (Removal removal : REMOVALS) { if (removal.input != null || removal.inputTag != null) { return false; } }
        return true;
    }

    public static boolean removes(List<Ingredient> ingredients, ItemStack result) { return removedAt(ingredients, result) != KEPT; }

    public static boolean removesLate(RecipeType<?> type, ResourceLocation id, List<Ingredient> ingredients, ItemStack result, boolean spared) {
        if (added(id)) { return false; }
        int at = spared ? KEPT : removedAt(ingredients, result);
        if (type == RecipeType.SMELTING && !ingredients.isEmpty()) { SMELTED.add(new Smelted(id, ingredients.getFirst(), result, at)); }
        return at != KEPT;
    }

    private static int removedAt(List<Ingredient> ingredients, ItemStack result) {
        for (Removal removal : REMOVALS) {
            if (removal.result != null && (result.isEmpty() || result.getItem() != removal.result)) { continue; }
            if (removal.input != null && !accepts(ingredients, removal.input)) { continue; }
            if (removal.inputTag != null && !accepts(ingredients, removal.inputTag)) { continue; }
            removal.matched++;
            removed++;
            return removal.order;
        }
        return KEPT;
    }

    private static boolean accepts(List<Ingredient> ingredients, Item input) { return accepts(ingredients, new ItemStack(input)); }

    private static boolean accepts(List<Ingredient> ingredients, ItemStack probe) {
        for (Ingredient ingredient : ingredients) { if (ingredient.test(probe)) { return true; } }
        return false;
    }

    private static boolean accepts(List<Ingredient> ingredients, TagKey<Item> tag) {
        for (Ingredient ingredient : ingredients) {
            for (ItemStack member : ingredient.getItems()) { if (member.is(tag)) { return true; } }
        }
        return false;
    }

    private static boolean added(ResourceLocation id) {
        for (Pending pending : ADDITIONS) { if (pending.owns(id)) { return true; } }
        return false;
    }

    private static List<Addition> expanded() {
        List<Addition> all = new ArrayList<>();
        for (Pending pending : ADDITIONS) {
            if (pending.tag == null) {
                all.add(new Addition(pending.id, pending.input, pending.output, pending.experience, pending.time, pending.order));
                continue;
            }
            int before = all.size();
            for (Holder<Item> held : BuiltInRegistries.ITEM.getTagOrEmpty(pending.tag)) {
                Item member = held.value();
                ResourceLocation name = Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(member));
                all.add(new Addition(ResourceLocation.fromNamespaceAndPath(pending.id.getNamespace(), pending.id.getPath() + "/" + name.getNamespace() + "/" + name.getPath()), member, pending.output.copy(), pending.experience, pending.time, pending.order));
            }
            if (all.size() == before) { ContentLog.LOGGER.error("The tag {} in {} has no members, so it names no item", pending.tag.location(), pending.key); }
        }
        return all;
    }

    public static List<Addition> settle() {
        List<Addition> placed = new ArrayList<>();
        TIMES.clear();
        for (Addition addition : expanded()) {
            Smelted loaded = loadedInTheWay(addition);
            Addition earlier = loaded == null ? earlierInTheWay(addition, placed) : null;
            if (loaded != null) { inTheWay(addition, loaded.id(), loaded.result(), () -> { if (loaded.removedAt() == KEPT) { TIMES.put(addition.input(), addition.time()); } }); }
            else if (earlier != null) { inTheWay(addition, earlier.id(), earlier.output(), () -> placed.set(placed.indexOf(earlier), earlier.timed(addition.time()))); }
            else if (!FurnaceBlocking.blocks(addition.output())) { placed.add(addition); }
        }
        List<Addition> kept = new ArrayList<>();
        for (Addition addition : placed) {
            Removal removal = removalOf(addition);
            if (removal == null) {
                kept.add(addition);
                continue;
            }
            removal.matched++;
            removed++;
        }
        SMELTED.clear();
        added = kept.size();
        return kept;
    }

    private static void inTheWay(Addition addition, ResourceLocation id, ItemStack held, Runnable retime) {
        if (!ItemStack.matches(held, addition.output())) {
            ContentLog.LOGGER.info("Ignored the furnace addition {}: its input already smelts by the recipe {}, and 1.12.2 ignores a conflicting input the same way. Remove that recipe under remove, in the same file or an earlier one, to replace it", addition.id(), id);
            return;
        }
        if (addition.time() != VANILLA_TIME) { retime.run(); }
    }

    @Nullable private static Smelted loadedInTheWay(Addition addition) {
        ItemStack probe = new ItemStack(addition.input());
        for (Smelted smelted : SMELTED) { if (smelted.removedAt() > addition.order() && smelted.ingredient().test(probe)) { return smelted; } }
        return null;
    }

    @Nullable private static Addition earlierInTheWay(Addition addition, List<Addition> placed) {
        for (Addition earlier : placed) {
            if (earlier.input() != addition.input()) { continue; }
            Removal removal = removalOf(earlier);
            if (removal == null || removal.order > addition.order()) { return earlier; }
        }
        return null;
    }

    public static int time(ItemStack input, int recipeTime) { return TIMES.getOrDefault(input.getItem(), recipeTime); }

    @Nullable private static Removal removalOf(Addition addition) {
        for (Removal removal : REMOVALS) {
            if (removal.order < addition.order()) { continue; }
            if (removal.result != null && removal.result != addition.output().getItem()) { continue; }
            if (removal.input != null && removal.input != addition.input()) { continue; }
            if (removal.inputTag != null && !new ItemStack(addition.input()).is(removal.inputTag)) { continue; }
            return removal;
        }
        return null;
    }

    public static void report() {
        Map<String, int[]> perPack = new LinkedHashMap<>();
        for (Removal removal : REMOVALS) {
            if (removal.matched == 0) { ContentLog.LOGGER.debug("No furnace recipe matched the removal {} in {}", removal.asked, removal.key); }
            perPack.computeIfAbsent(removal.key.getNamespace(), k -> new int[2])[0] += removal.matched;
        }
        for (Pending pending : ADDITIONS) { perPack.computeIfAbsent(pending.id.getNamespace(), k -> new int[2])[1]++; }
        if (removed == 0 && added == 0 && FurnaceConversions.size() == 0) { return; }
        Summary.info("furnace", "Removed " + removed + " and added " + added + " furnace recipe(s)");
        if (FurnaceConversions.size() > 0) { Summary.info("furnace", "Loaded " + FurnaceConversions.size() + " fuel conversion(s)"); }
        if (perPack.size() < 2) { return; }
        for (Map.Entry<String, int[]> entry : perPack.entrySet()) { ContentLog.LOGGER.debug("  {} removed {} and added {}", entry.getKey(), entry.getValue()[0], entry.getValue()[1]); }
    }

    public record Addition(ResourceLocation id, Item input, ItemStack output, float experience, int time, int order) {
        Addition timed(int ticks) { return new Addition(id, input, output, experience, ticks, order); }
    }

    private record Smelted(ResourceLocation id, Ingredient ingredient, ItemStack result, int removedAt) {}

    private record Pending(ResourceLocation key, ResourceLocation id, @Nullable Item input, @Nullable TagKey<Item> tag, ItemStack output, float experience, int time, int order) {
        boolean owns(ResourceLocation recipe) { return tag == null ? id.equals(recipe) : id.getNamespace().equals(recipe.getNamespace()) && recipe.getPath().startsWith(id.getPath() + "/"); }
    }

    private static final class Removal {
        final ResourceLocation key;
        final String asked;
        @Nullable final Item input;
        @Nullable final TagKey<Item> inputTag;
        @Nullable final Item result;
        final int order;
        int matched;

        Removal(ResourceLocation key, String asked, @Nullable Item input, @Nullable TagKey<Item> inputTag, @Nullable Item result, int order) {
            this.key = key;
            this.asked = asked;
            this.input = input;
            this.inputTag = inputTag;
            this.result = result;
            this.order = order;
        }
    }
}
