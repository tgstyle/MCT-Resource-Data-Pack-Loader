package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedRecipes;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.pack.io.RDPLResourcePack;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;

public final class RecipeLoading {
    private static final String ITEM = "item";
    private static final String CONDITIONS = "conditions";
    private static final String NEOFORGE_CONDITIONS = "neoforge:conditions";
    private static final FileToIdConverter FILES = FileToIdConverter.json("recipe");
    private static final Map<String, Boolean> REGISTERED = new HashMap<>();
    private static int removedByFile;
    private static int removedByName;
    private static int removedByOutput;
    private static int removedByType;
    private static int removedLate;
    private static int removedDisabled;
    private static int skipped;
    @Nullable private static IRecipeFilter attached;
    private static final Set<String> SCRIPTED = Set.of("crafttweaker", "kubejs", "groovyscript");
    private static final Set<ResourceLocation> LOADED = new HashSet<>();
    private static final Set<ResourceLocation> PASSED = new HashSet<>();
    private static boolean rebuilt;

    private RecipeLoading() {}

    public static void begin(Map<ResourceLocation, JsonElement> recipes, ResourceManager manager, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        RecipeFacts.begin();
        rebuilt = false;
        RecipeRemovals.reload();
        RecipeSwaps.reload();
        RecipeLocks.reload();
        RecipeRemainders.reload();
        RecipeRewrites.reload();
        Map<ResourceLocation, Set<ResourceLocation>> itemTags = RecipeSwaps.itemTags();
        Generators.tagsAndRecipes(itemTags, GeneratedRecipes.matcher(recipes, conditions, parse, itemTags), recipes);
        RecipeRemainders.begin();
        FurnaceRecipes.reload();
        FurnaceRecipes.begin();
        RecipeBlocking.reload();
        FurnaceBlocking.reload();
        REGISTERED.clear();
        removedByFile = 0;
        removedByName = 0;
        removedByOutput = 0;
        removedByType = 0;
        removedLate = 0;
        removedDisabled = 0;
        skipped = 0;
        keepOriginals(recipes, manager, conditions, parse);
        boolean skipMissing = Config.recipes.skipMissingItems();
        Iterator<Map.Entry<ResourceLocation, JsonElement>> iterator = recipes.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<ResourceLocation, JsonElement> entry = iterator.next();
            ResourceLocation id = entry.getKey();
            if (id.getPath().startsWith("_")) { continue; }
            if (RecipeRemovals.isRemoval(entry.getValue())) {
                iterator.remove();
                removedByFile++;
                continue;
            }
            if (!skipMissing) { continue; }
            String missing = missingItem(entry.getValue(), id.getNamespace());
            if (missing == null) { continue; }
            ContentLog.LOGGER.debug("Skipping recipe {}, it uses '{}' which is not registered", id, missing);
            iterator.remove();
            skipped++;
        }
        LOADED.clear();
        LOADED.addAll(recipes.keySet());
        CompressedRecipes.register(recipes);
        RecipeRewrites.apply(recipes, parse, true);
        RecipeSwaps.apply(recipes, parse);
        RecipeRewrites.apply(recipes, parse, false);
        PASSED.clear();
        PASSED.addAll(recipes.keySet());
        RecipeFacts.index(recipes);
    }

    @SuppressWarnings("resource") private static void keepOriginals(Map<ResourceLocation, JsonElement> recipes, ResourceManager manager, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        for (Map.Entry<ResourceLocation, List<Resource>> stack : manager.listResourceStacks("recipe", path -> path.getPath().endsWith(PackManager.JSON_SUFFIX)).entrySet()) {
            List<Resource> layers = stack.getValue();
            if (layers.size() < 2 || !(layers.getLast().source() instanceof RDPLResourcePack)) { continue; }
            ResourceLocation id = FILES.fileToId(stack.getKey());
            JsonElement held = recipes.get(id);
            if (id.getPath().startsWith("_") || held != null && RecipeRemovals.isRemoval(held)) { continue; }
            JsonElement original = original(layers);
            if (original != null && failed(id, held, conditions, parse)) { recipes.put(id, original); }
        }
    }

    private static boolean failed(ResourceLocation id, @Nullable JsonElement held, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        if (held == null) {
            ContentLog.LOGGER.error("Parsing error in recipe {} while reading it, leaving the original in place: it is not valid JSON", id);
            return true;
        }
        if (!conditions.test(held)) {
            ContentLog.LOGGER.debug("Recipe {} was skipped by its own conditions, leaving the original in place", id);
            return true;
        }
        try { parse.apply(id, held); }
        catch (IllegalArgumentException | JsonParseException ex) {
            ContentLog.LOGGER.error("Parsing error in recipe {} while building it, leaving the original in place: {}", id, ex.getMessage());
            return true;
        }
        return false;
    }

    @SuppressWarnings("resource") @Nullable private static JsonElement original(List<Resource> layers) {
        for (int i = layers.size() - 2; i >= 0; i--) {
            Resource layer = layers.get(i);
            if (layer.source() instanceof RDPLResourcePack) { continue; }
            try (Reader reader = layer.openAsReader()) { return JsonParser.parseReader(reader); }
            catch (IOException | JsonParseException ex) { return null; }
        }
        return null;
    }

    public static boolean doomed(ResourceLocation id, Recipe<?> recipe, ItemStack result) {
        RecipeFacts.sight(id, recipe);
        ItemStack judged = judged(id, result);
        boolean spared = spared(id);
        boolean crafting = recipe.getType() == RecipeType.CRAFTING;
        RecipeRemovals.Removal removal = RecipeRemovals.early(RecipeSubject.ofRecipe(id, recipe, judged, null), spared, crafting);
        if (removal != RecipeRemovals.Removal.NONE) {
            count(removal);
            return true;
        }
        if (spared) { return false; }
        if (recipe instanceof AbstractCookingRecipe) { return (FurnaceRecipes.resolvedAtLoad() && FurnaceRecipes.removes(recipe.getIngredients(), result)) || FurnaceBlocking.blocks(judged); }
        if (!crafting) { return false; }
        return RecipeBlocking.blocks(id, judged);
    }

    private static void count(RecipeRemovals.Removal removal) {
        switch (removal) {
            case FILE -> removedByFile++;
            case TYPE -> removedByType++;
            case NAME -> removedByName++;
            case OUTPUT -> removedByOutput++;
            case NONE -> {}
        }
    }

    private static ItemStack judged(ResourceLocation id, ItemStack result) {
        ItemStack was = RecipeSwaps.originalResult(id);
        return was == null ? result : was.copyWithCount(result.getCount());
    }

    public static boolean late(ResourceLocation id, Recipe<?> recipe, ItemStack result) { return usesDisabled(id, recipe, result) || !FurnaceRecipes.resolvedAtLoad() && recipe instanceof AbstractCookingRecipe && FurnaceRecipes.removesLate(recipe.getType(), id, recipe.getIngredients(), result, spared(id)) || removedLate(id, recipe, result); }

    private static boolean usesDisabled(ResourceLocation id, Recipe<?> recipe, ItemStack result) {
        if (!RecipeDisabled.uses(id, recipe, result)) { return false; }
        removedDisabled++;
        return true;
    }

    private static boolean removedLate(ResourceLocation id, Recipe<?> recipe, ItemStack result) {
        RecipeSubject subject = RecipeSubject.ofRecipe(id, recipe, judged(id, result), null);
        if (!RecipeRemovals.late(subject, spared(id), recipe.getType() == RecipeType.CRAFTING)) { return false; }
        removedLate++;
        return true;
    }

    public static void remaindered(RecipeHolder<?> holder, ItemStack result) { RecipeRemainders.mark(holder, judged(holder.id(), result)); }

    public static void attach(IRecipeFilter filter) {
        attached = filter;
        rebuilt = true;
    }

    private static boolean spared(ResourceLocation id) { return !LOADED.contains(id) || scripted(id); }

    static boolean scripted(ResourceLocation id) { return SCRIPTED.contains(id.getNamespace().toLowerCase(Locale.ROOT)); }

    public static void afterReload(IRecipeFilter filter) {
        Generators.publish();
        RecipeFacts.dropIndex();
        if (!rebuilt) {
            ContentLog.LOGGER.info("The recipe pass did not run inside RecipeManager.apply (another mod took the method over), running it after the reload instead");
            RecipeRewrites.scriptedNote();
            filter.rdpl$filterSkipped();
        }
        rebuilt = false;
    }

    public static void onTagsBound(HolderLookup.Provider lookup) {
        RecipeFacts.attach(lookup);
        IRecipeFilter filter = attached;
        if (filter == null) { return; }
        filter.rdpl$swapScripted();
        if (FurnaceRecipes.resolvedAtLoad() && ContentDisabled.none() && RecipeRemovals.allEarly() && !RecipeRemainders.any()) { return; }
        filter.rdpl$filterLate();
        reportLate();
        if (FurnaceRecipes.resolvedAtLoad()) { return; }
        reportFurnaces();
    }

    private static void reportLate() {
        RecipeRemainders.report(PASSED);
        if (removedLate > 0) { Summary.info("recipes.removed", "Removed " + (removedByFile + removedByName + removedByOutput + removedByType + removedLate) + " recipe(s): " + removedByFile + " by a remove file, " + removedByName + " by name, " + removedByOutput + " by output, " + removedByType + " by type, " + removedLate + " by input or tag"); }
        if (removedDisabled > 0) { Summary.info("disabled.recipes", "Removed " + removedDisabled + " recipe(s) that use disabled blocks and items"); }
    }

    private static void reportFurnaces() {
        FurnaceBlocking.report();
        FurnaceRecipes.report();
    }

    public static void finish() {
        REGISTERED.clear();
        if (skipped > 0) { Summary.info("recipes.skipped", "Skipped " + skipped + " recipe(s) that use items which are not registered, usually content a mod's config has disabled"); }
        int removed = removedByFile + removedByName + removedByOutput + removedByType;
        if (removed > 0) { Summary.info("recipes.removed", "Removed " + removed + " recipe(s): " + removedByFile + " by a remove file, " + removedByName + " by name, " + removedByOutput + " by output, " + removedByType + " by type"); }
        RecipeBlocking.report();
        if (!FurnaceRecipes.resolvedAtLoad()) { return; }
        reportFurnaces();
    }

    @Nullable private static String missingItem(JsonElement element, String namespace) {
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                String missing = missingItem(child, namespace);
                if (missing != null) { return missing; }
            }
            return null;
        }
        if (!element.isJsonObject()) { return null; }
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            if (CONDITIONS.equals(entry.getKey()) || NEOFORGE_CONDITIONS.equals(entry.getKey())) { continue; }
            JsonElement value = entry.getValue();
            if (ITEM.equals(entry.getKey()) && value.isJsonPrimitive()) {
                String name = qualify(value.getAsString(), namespace);
                if (name != null && !registered(name)) { return name; }
                continue;
            }
            String missing = missingItem(value, namespace);
            if (missing != null) { return missing; }
        }
        return null;
    }

    @Nullable private static String qualify(String name, String namespace) {
        if (name.isEmpty() || name.charAt(0) == '#') { return null; }
        return name.indexOf(':') < 0 ? namespace + ":" + name : name;
    }

    private static boolean registered(String name) {
        Boolean known = REGISTERED.get(name);
        if (known != null) { return known; }
        ResourceLocation location = ResourceLocation.tryParse(name);
        boolean present = location == null || ContentStacks.registered(location);
        REGISTERED.put(name, present);
        return present;
    }
}
