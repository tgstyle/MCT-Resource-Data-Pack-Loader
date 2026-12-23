package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;

public final class RecipeSelector {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("names", "namespaces", "regex", "types", "inputs", "outputs", "groups", "paths", "match"));
    private static final List<String> JUDGED = Collections.unmodifiableList(Arrays.asList("names", "namespaces", "regex", "inputs", "outputs", "groups"));
    private static final String CRAFTING = "minecraft:crafting";
    private static final Set<ResourceLocation> UNREADABLE = new LinkedHashSet<>();
    private final List<ItemStack> outputs = new ArrayList<>();
    private final Set<String> outputOres = new LinkedHashSet<>();
    private final List<Pattern> patterns = new ArrayList<>();
    private final List<String> inputTexts = new ArrayList<>();
    private final List<String> inputNameTexts = new ArrayList<>();
    private final List<String> outputNameTexts = new ArrayList<>();
    private final List<Pattern> typeGlobs = new ArrayList<>();
    private final List<Pattern> namedGlobs = new ArrayList<>();
    private ItemSelection inputs = new ItemSelection("Recipe selector input", "matches");
    private boolean resolved;
    private final Set<String> names = new LinkedHashSet<>();
    private final Set<String> namePrefixes = new LinkedHashSet<>();
    private final Set<String> spacePrefixes = new LinkedHashSet<>();
    private final Set<String> groups = new LinkedHashSet<>();
    private final Set<String> listed = new LinkedHashSet<>();
    private boolean typesListed;
    private boolean all;
    private boolean badMatch;
    private int invalid;
    @Nullable private NBTTagCompound outputNbt;
    @Nullable private RecipeGrid grid;

    static boolean lacksRecipes(String kind, ResourceLocation key, JsonObject json) {
        if (json.has("recipes") && json.get("recipes").isJsonObject()) { return false; }
        ContentLog.LOGGER.error("{} file {} needs a recipes object saying which recipes it covers, ignoring it", kind, key);
        return true;
    }

    @Nullable public static RecipeSelector scopeOf(String kind, ResourceLocation key, JsonObject json) {
        RecipeSelector scope = new RecipeSelector();
        scope.read(key, json);
        if (!scope.selectsNothing()) { return scope; }
        ContentLog.LOGGER.error("{} file {} selects no recipes, ignoring it", kind, key);
        return null;
    }

    static <E, T> void byRecipe(IForgeRegistry<IRecipe> registry, List<E> entries, Function<E, RecipeSelector> scope, BiConsumer<List<T>, E> collect, Map<ResourceLocation, List<T>> into) { byRecipe(registry, entries, scope, collect, into, key -> true); }

    static <E, T> void byRecipe(IForgeRegistry<IRecipe> registry, List<E> entries, Function<E, RecipeSelector> scope, BiConsumer<List<T>, E> collect, Map<ResourceLocation, List<T>> into, Predicate<ResourceLocation> keys) {
        for (ResourceLocation key : registry.getKeys()) {
            if (!keys.test(key)) { continue; }
            IRecipe recipe = registry.getValue(key);
            if (recipe == null) { continue; }
            for (E entry : entries) {
                if (scope.apply(entry).selects(key, recipe)) { collect.accept(into.computeIfAbsent(key, k -> new ArrayList<>()), entry); }
            }
        }
    }

    public boolean selectsNothing() { return baseEmpty() && outputNbt == null && grid == null; }

    private boolean baseEmpty() { return names.isEmpty() && namePrefixes.isEmpty() && spacePrefixes.isEmpty() && outputs.isEmpty() && outputOres.isEmpty() && outputNameTexts.isEmpty() && patterns.isEmpty() && inputTexts.isEmpty() && inputNameTexts.isEmpty() && groups.isEmpty() && typeGlobs.isEmpty(); }

    public boolean selectsType(String type) {
        for (Pattern glob : typeGlobs) {
            if (glob.matcher(type).matches()) { return true; }
        }
        return false;
    }

    public boolean selectsNamedType(String type) {
        for (Pattern glob : namedGlobs) {
            if (glob.matcher(type).matches()) { return true; }
        }
        return false;
    }

    public boolean selectsNamedEntry(String type, List<ItemStack> inputStacks, List<ItemStack> outputStacks) { return selectsNamedType(type) && selectsEntry(type, inputStacks, Collections.emptyList(), outputStacks, Collections.emptyList()); }

    int invalid() { return invalid; }

    boolean badMatch() { return badMatch; }

    boolean isAll() { return all; }

    void read(ResourceLocation key, JsonObject json) {
        for (JsonElement element : array(json, "names")) {
            String name = element.getAsString();
            if (name.endsWith("*")) { namePrefixes.add(name.substring(0, name.length() - 1)); }
            else { names.add(name); }
        }
        for (JsonElement element : array(json, "namespaces")) { spacePrefixes.add(element.getAsString() + ":"); }
        for (JsonElement element : array(json, "outputs")) { readOutput(key, element.getAsString()); }
        for (String regex : Json.strings(json, "regex")) { readPattern(key, regex); }
        for (String text : Json.strings(json, "inputs")) {
            if (isNameText(text)) { inputNameTexts.add(text); }
            else { inputTexts.add(text); }
        }
        groups.addAll(Json.strings(json, "groups"));
        for (String member : JUDGED) {
            if (!Json.strings(json, member).isEmpty()) { listed.add(member); }
        }
        String match = Json.getString(json, "match", "any");
        all = "all".equals(match);
        badMatch = !all && !"any".equals(match);
        if (badMatch) { ContentLog.LOGGER.error("{} has match '{}', which is not any or all, so it selects nothing", key, match); }
        if (!Json.strings(json, "paths").isEmpty()) { ContentLog.LOGGER.error("{} lists paths, but 1.12.2 reads ingredients from the recipe object, so they are ignored", key); }
        for (String type : Json.strings(json, "types")) {
            Pattern glob = Pattern.compile(globRegex(type));
            typeGlobs.add(glob);
            if (!"*".equals(type) && !"minecraft:*".equals(type)) { namedGlobs.add(glob); }
        }
        typesListed = !typeGlobs.isEmpty();
        readFilters(key, json);
        resolved = false;
    }

    private void readFilters(ResourceLocation key, JsonObject json) {
        outputNbt = null;
        grid = null;
        if (json.has("outputNbt")) {
            String written = Json.getString(json, "outputNbt", "");
            outputNbt = ContentStates.parseTag(written, null, key.toString(), "The outputNbt '{}' in {} is not readable NBT, so it selects nothing: {}", written, key);
            if (outputNbt == null) { badMatch = true; }
        }
        if (json.has("grid")) {
            grid = RecipeGrid.read(key, json.get("grid"));
            if (grid == null) { badMatch = true; }
        }
    }

    private boolean holdsNbt(ItemStack stack) {
        NBTTagCompound have = stack.getTagCompound();
        return outputNbt != null && have != null && NBTUtil.areNBTEquals(outputNbt, have, true);
    }

    private boolean filtersHit(ResourceLocation id, @Nullable IRecipe recipe, @Nullable ItemStack crafted) {
        if (outputNbt == null && grid == null) { return true; }
        if (recipe == null) { return false; }
        try {
            if (outputNbt != null && !holdsNbt(crafted != null ? crafted : recipe.getRecipeOutput())) { return false; }
            return grid == null || grid.matches(recipe);
        }
        catch (RuntimeException ex) {
            unreadable(id, ex);
            return false;
        }
    }

    public static boolean isNameText(String text) { return !text.startsWith("#") && (!text.contains(":") || text.regionMatches(true, 0, "gas:", 0, 4)); }

    private static String globRegex(String glob) {
        StringBuilder regex = new StringBuilder();
        int from = 0;
        for (int star = glob.indexOf('*'); star >= 0; star = glob.indexOf('*', from)) {
            if (star > from) { regex.append(Pattern.quote(glob.substring(from, star))); }
            regex.append(".*");
            from = star + 1;
        }
        if (from < glob.length()) { regex.append(Pattern.quote(glob.substring(from))); }
        return regex.toString();
    }

    private void resolveInputs() {
        if (resolved) { return; }
        inputs = ItemSelection.fromText("Recipe selector input", ResourceDataPackLoader.rdpl("recipe_selector"), inputTexts);
        resolved = true;
    }

    private void readOutput(ResourceLocation key, String value) {
        String ore = ItemSelection.oreName(value);
        if (ore != null) {
            outputOres.add(ore);
            return;
        }
        if (isNameText(value)) {
            outputNameTexts.add(value);
            return;
        }
        ItemStack stack = ContentStacks.parse(key, value, 1);
        if (!stack.isEmpty()) { outputs.add(stack); }
    }

    private void readPattern(ResourceLocation key, String regex) {
        try { patterns.add(Pattern.compile(regex)); }
        catch (PatternSyntaxException ex) { invalid++; ContentLog.LOGGER.error("The regex '{}' in {} is not valid, skipping it: {}", regex, key, ex.getDescription()); }
    }

    public boolean selects(ResourceLocation id, @Nullable IRecipe recipe) { return judge(id, recipe, null); }

    public boolean selectsEntry(String type, List<ItemStack> inputStacks, List<String> inputNames, List<ItemStack> outputStacks, List<String> outputNames) {
        if (!typesListed || !selectsType(type) || entryFiltered(outputStacks)) { return false; }
        if (!all) { return true; }
        if (listed.contains("names") || listed.contains("namespaces") || listed.contains("regex") || listed.contains("groups")) { return false; }
        if (listed.contains("inputs") && !hitsInputs(inputStacks, inputNames)) { return false; }
        return !listed.contains("outputs") || hitsOutputs(outputStacks, outputNames);
    }

    public boolean selectsAnyEntry(List<ItemStack> inputStacks, List<String> inputNames, List<ItemStack> outputStacks, List<String> outputNames) {
        boolean byInput = listed.contains("inputs");
        boolean byOutput = listed.contains("outputs");
        if (!byInput && !byOutput || entryFiltered(outputStacks)) { return false; }
        if (!all) { return byInput && hitsInputs(inputStacks, inputNames) || byOutput && hitsOutputs(outputStacks, outputNames); }
        if (listed.contains("names") || listed.contains("namespaces") || listed.contains("regex") || listed.contains("groups")) { return false; }
        return (!byInput || hitsInputs(inputStacks, inputNames)) && (!byOutput || hitsOutputs(outputStacks, outputNames));
    }

    private boolean entryFiltered(List<ItemStack> outputStacks) { return badMatch || grid != null || outputNbt != null && !anyHoldsNbt(outputStacks); }

    private boolean anyHoldsNbt(List<ItemStack> stacks) {
        for (ItemStack stack : stacks) {
            if (holdsNbt(stack)) { return true; }
        }
        return false;
    }

    private boolean hitsInputs(List<ItemStack> stacks, List<String> names) {
        if (!inputTexts.isEmpty()) {
            resolveInputs();
            for (ItemStack stack : stacks) {
                if (inputs.matches(stack)) { return true; }
            }
        }
        return namesHit(inputNameTexts, names);
    }

    private boolean hitsOutputs(List<ItemStack> stacks, List<String> names) {
        for (ItemStack stack : stacks) {
            if (makes(stack)) { return true; }
        }
        return namesHit(outputNameTexts, names);
    }

    private static boolean namesHit(List<String> texts, List<String> names) {
        for (String text : texts) {
            for (String name : names) {
                if (text.equalsIgnoreCase(name)) { return true; }
            }
        }
        return false;
    }

    boolean selectsCrafted(ResourceLocation id, IRecipe recipe, ItemStack crafted) { return judge(id, recipe, crafted); }

    boolean selectsResultOf(ItemStack stack) {
        if (badMatch || grid != null || (outputNbt != null && !holdsNbt(stack))) { return false; }
        if (!all) { return selectsType(CRAFTING) || makes(stack); }
        return !selectsNothing() && (!typesListed || selectsType(CRAFTING)) && listed.size() == 1 && listed.contains("outputs") && makes(stack);
    }

    private boolean makes(ItemStack output) {
        if (output.isEmpty()) { return false; }
        for (ItemStack wanted : outputs) {
            if (Stacks.matches(wanted, output)) { return true; }
        }
        if (outputOres.isEmpty()) { return false; }
        for (int id : OreDictionary.getOreIDs(output)) {
            if (outputOres.contains(OreDictionary.getOreName(id))) { return true; }
        }
        return false;
    }

    private boolean judge(ResourceLocation id, @Nullable IRecipe recipe, @Nullable ItemStack crafted) {
        if (badMatch) { return false; }
        if (!filtersHit(id, recipe, crafted)) { return false; }
        if (baseEmpty()) { return outputNbt != null || grid != null; }
        String name = id.toString();
        if (!all) {
            if (selectsType(CRAFTING)) { return true; }
            if (hitsName(name) || hitsNamespace(name) || hitsPattern(name)) { return true; }
            return recipe != null && (hitsOutput(id, recipe, crafted) || hitsInput(id, recipe) || hitsGroup(id, recipe));
        }
        if (selectsNothing() || (typesListed && !selectsType(CRAFTING))) { return false; }
        for (String member : listed) {
            if (!hits(member, name, id, recipe, crafted)) { return false; }
        }
        return !listed.isEmpty() || typesListed;
    }

    private boolean hits(String member, String name, ResourceLocation id, @Nullable IRecipe recipe, @Nullable ItemStack crafted) {
        switch (member) {
            case "names": return hitsName(name);
            case "namespaces": return hitsNamespace(name);
            case "regex": return hitsPattern(name);
            case "outputs": return recipe != null && hitsOutput(id, recipe, crafted);
            case "inputs": return recipe != null && hitsInput(id, recipe);
            default: return recipe != null && hitsGroup(id, recipe);
        }
    }

    private boolean hitsName(String name) {
        if (names.contains(name)) { return true; }
        for (String prefix : namePrefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private boolean hitsNamespace(String name) {
        for (String prefix : spacePrefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }

    private boolean hitsPattern(String name) {
        for (Pattern pattern : patterns) {
            if (pattern.matcher(name).find()) { return true; }
        }
        return false;
    }

    private boolean hitsOutput(ResourceLocation id, IRecipe recipe, @Nullable ItemStack crafted) {
        if (outputs.isEmpty() && outputOres.isEmpty()) { return false; }
        if (crafted != null) { return makes(crafted); }
        ItemStack made;
        try { made = recipe.getRecipeOutput(); }
        catch (RuntimeException ex) {
            unreadable(id, ex);
            return false;
        }
        return makes(made);
    }

    private boolean hitsInput(ResourceLocation id, IRecipe recipe) {
        if (inputTexts.isEmpty()) { return false; }
        List<ItemStack> members = new ArrayList<>();
        try {
            for (Ingredient ingredient : recipe.getIngredients()) { Collections.addAll(members, ingredient.getMatchingStacks()); }
        }
        catch (RuntimeException ex) {
            unreadable(id, ex);
            return false;
        }
        resolveInputs();
        for (ItemStack member : members) {
            if (inputs.matches(member)) { return true; }
        }
        return false;
    }

    private boolean hitsGroup(ResourceLocation id, IRecipe recipe) {
        if (groups.isEmpty()) { return false; }
        String group;
        try { group = recipe.getGroup(); }
        catch (RuntimeException ex) {
            unreadable(id, ex);
            return false;
        }
        return !group.isEmpty() && groups.contains(group);
    }

    private static void unreadable(ResourceLocation id, RuntimeException ex) { ContentLog.LOGGER.errorOnce(UNREADABLE, id, "Recipe {} cannot be read by a recipe selector, skipping it: {}", id, ex.toString()); }

    private static JsonArray array(JsonObject json, String member) { return json.has(member) ? Json.getJsonArray(json, member) : new JsonArray(); }
}
