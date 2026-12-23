package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;

public final class FurnaceRecipes {
    public static final String TYPE = "minecraft:smelting";
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "remove", "add", "fuel_conversions"));
    private static final List<String> REMOVE_KEYS = Collections.unmodifiableList(Arrays.asList("result", "input"));
    private static final List<String> ADD_KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "count", "experience", "time"));
    private static final List<String> CONVERSION_KEYS = Collections.unmodifiableList(Arrays.asList("smelted", "fuel", "leaves"));
    private static final PackGeneration GENERATION = new PackGeneration();

    private FurnaceRecipes() {}

    public static void reload(boolean force) {
        if (!Config.recipes.furnace) { return; }
        if (!force && !GENERATION.stale()) { return; }
        FurnaceTimes.clear();
        FurnaceConversions.clear();
        int[] counts = new int[2];
        Map<String, int[]> perPack = new LinkedHashMap<>();
        Json.eachObject(PackManager.FURNACE, "furnace file", (key, json) -> apply(key, json,perPack.computeIfAbsent(key.getNamespace(), k -> new int[2])));
        for (int[] mine : perPack.values()) {
            counts[0] += mine[0];
            counts[1] += mine[1];
        }
        if (counts[0] == 0 && counts[1] == 0 && FurnaceConversions.size() == 0) { return; }
        Summary.info("furnace", "Removed " + counts[0] + " and added " + counts[1] + " furnace recipe(s)");
        if (FurnaceConversions.size() > 0) { Summary.info("furnace", "Loaded " + FurnaceConversions.size() + " fuel conversion(s)"); }
        if (perPack.size() < 2) { return; }
        for (Map.Entry<String, int[]> entry : perPack.entrySet()) { ContentLog.LOGGER.debug("  {} removed {} and added {}", entry.getKey(), entry.getValue()[0], entry.getValue()[1]); }
    }

    private static void apply(ResourceLocation key, JsonObject json, int[] counts) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (json.has("remove")) { for (JsonElement element : Json.getJsonArray(json, "remove")) { counts[0] += remove(key, element); } }
        if (json.has("add")) { for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "add"), "An addition in {} is not an object, skipping it", key)) { counts[1] += add(key, element); } }
        if (json.has("fuel_conversions")) { for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "fuel_conversions"), "A fuel conversion in {} is not an object, skipping it", key)) { addConversion(key, element); } }
    }

    private static int remove(ResourceLocation key, JsonElement element) {
        JsonObject json = element.isJsonObject() ? element.getAsJsonObject() : null;
        if (json != null) { Json.unknownKeys(json, "remove", REMOVE_KEYS); }
        String result = json == null ? element.getAsString() : Json.getString(json, "result", "");
        String input = json == null ? "" : Json.getString(json, "input", "");
        ItemStack resultStack = result.isEmpty() ? ItemStack.EMPTY : ContentStacks.parse(key, result, 1);
        List<ItemStack> inputStacks = input.isEmpty() ? Collections.emptyList() : stacks(key, input);
        if (resultStack.isEmpty() && inputStacks.isEmpty()) {
            ContentLog.LOGGER.error("A removal in {} names neither an input nor a result, skipping it", key);
            return 0;
        }
        int removed = removeWhere((in, out) -> (resultStack.isEmpty() || Stacks.matches(resultStack, out)) && (inputStacks.isEmpty() || inputStacks.stream().anyMatch(wanted -> Stacks.matches(wanted, in))));
        if (removed == 0) { ContentLog.LOGGER.debug("No furnace recipe matched the removal {} in {}", result.isEmpty() ? input : result, key); }
        return removed;
    }

    public static int removeSelected(List<RecipeSelector> selectors) {
        for (RecipeSelector selector : selectors) {
            if (selector.selectsNamedType(TYPE)) { return removeWhere((input, output) -> selectedBy(selectors, input, output)); }
        }
        return 0;
    }

    private static boolean selectedBy(List<RecipeSelector> selectors, ItemStack input, ItemStack output) {
        for (RecipeSelector selector : selectors) {
            if (selector.selectsNamedEntry(TYPE, Collections.singletonList(input), Collections.singletonList(output))) { return true; }
        }
        return false;
    }

    public static int removeWhere(BiPredicate<ItemStack, ItemStack> doomed) {
        int removed = 0;
        Map<ItemStack, ItemStack> smelting = net.minecraft.item.crafting.FurnaceRecipes.instance().getSmeltingList();
        Map<ItemStack, Float> experience = net.minecraft.item.crafting.FurnaceRecipes.instance().experienceList;
        Iterator<Map.Entry<ItemStack, ItemStack>> iterator = smelting.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<ItemStack, ItemStack> recipe = iterator.next();
            if (!doomed.test(recipe.getKey(), recipe.getValue())) { continue; }
            SmeltJournal.removed(recipe.getKey(), recipe.getValue(), experience.get(recipe.getValue()));
            experience.remove(recipe.getValue());
            FurnaceTimes.drop(recipe.getKey());
            iterator.remove();
            removed++;
        }
        return removed;
    }

    private static List<ItemStack> stacks(ResourceLocation key, String text) {
        String ore = ItemSelection.oreName(text);
        if (ore == null) {
            ItemStack stack = ContentStacks.parse(key, text, 1);
            return stack.isEmpty() ? Collections.emptyList() : Collections.singletonList(stack);
        }
        List<ItemStack> found = new ArrayList<>();
        for (ItemStack entry : OreDictionary.getOres(ore)) { found.add(entry.copy()); }
        if (found.isEmpty()) { ContentLog.LOGGER.error("The ore {} in {} has no members, so it names no item", ore, key); }
        return found;
    }

    private static int add(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "add", ADD_KEYS);
        String inputName = Json.getString(json, "input", "");
        String outputName = Json.getString(json, "output", "");
        if (inputName.isEmpty() || outputName.isEmpty()) {
            ContentLog.LOGGER.error("An addition in {} needs both an input and an output, skipping it", key);
            return 0;
        }
        List<ItemStack> inputs = stacks(key, inputName);
        ItemStack output = ContentStacks.parse(key, outputName, Json.getInt(json, "count", 1));
        int time = Json.atLeast(json, "time", FurnaceTimes.VANILLA, 1);
        if (inputs.isEmpty() || output.isEmpty()) { return 0; }
        int added = 0;
        for (ItemStack input : inputs) {
            ItemStack existing = net.minecraft.item.crafting.FurnaceRecipes.instance().getSmeltingResult(input);
            if (!existing.isEmpty()) {
                if (ItemStack.areItemStacksEqual(existing, output)) {
                    if (time != FurnaceTimes.VANILLA) { FurnaceTimes.put(input, time); }
                    continue;
                }
                ContentLog.LOGGER.info("Ignored the furnace addition {} -> {} in {}: its input already smelts into {}. Remove that recipe under remove to replace it", inputName, outputName, key, existing);
                continue;
            }
            ItemStack result = output.copy();
            net.minecraft.item.crafting.FurnaceRecipes.instance().addSmeltingRecipe(input, result, Json.getFloat(json, "experience", 0.0F));
            SmeltJournal.added(input, result);
            if (time != FurnaceTimes.VANILLA) { FurnaceTimes.put(input, time); }
            added++;
        }
        return added;
    }

    private static void addConversion(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "fuel_conversions", CONVERSION_KEYS);
        String smelted = Json.getString(json, "smelted", "");
        String fuel = Json.getString(json, "fuel", "");
        String leaves = Json.getString(json, "leaves", "");
        if (smelted.isEmpty() || fuel.isEmpty() || leaves.isEmpty()) {
            ContentLog.LOGGER.error("A fuel conversion in {} needs a smelted item, a fuel and a leaves item, skipping it", key);
            return;
        }
        FurnaceConversions.add(key, smelted, fuel, ContentStacks.parse(key, leaves, 1));
    }
}
