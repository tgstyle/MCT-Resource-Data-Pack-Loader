package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.common.recipes.RecipeIds;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableJson;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.BiMap;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;

abstract class ThaumcraftArcane implements AdapterTarget {
    private static final Map<ResourceLocation, Integer> IDS = new HashMap<>();
    private final AdapterIssued issued = new AdapterIssued();
    private final String recipeType;
    private final String prefix;

    ThaumcraftArcane(String recipeType, String prefix) {
        this.recipeType = recipeType;
        this.prefix = prefix;
    }

    abstract Object build(String research, int vis, Object crystals, TableRecipe recipe, NonNullList<Ingredient> inputs) throws ReflectiveOperationException;

    abstract List<String> keys();

    private static void unlocked(Consumer<ForgeRegistry<IRecipe>> change) {
        if (!(ForgeRegistries.RECIPES instanceof ForgeRegistry)) {
            ContentLog.LOGGER.error("The recipe registry is not a Forge registry, so the arcane recipe change was skipped");
            return;
        }
        ForgeRegistry<IRecipe> registry = ReflectionUtil.cast(ForgeRegistries.RECIPES);
        boolean locked = registry.isLocked();
        registry.unfreeze();
        try { change.accept(registry); }
        finally { if (locked) { registry.freeze(); } }
    }

    private static IRecipe recipe(Object entry) { return (IRecipe) ((AdapterEntry) entry).values[0]; }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(recipeType);
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<ResourceLocation, IRecipe> each : ForgeRegistries.RECIPES.getEntries()) {
            if (type.isInstance(each.getValue())) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        List<Object> found = new ArrayList<>(recipe(entry).getIngredients());
        found.add(((AdapterEntry) entry).key.toString());
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.singletonList(recipe(entry).getRecipeOutput()); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        ResourceLocation key = (ResourceLocation) ((AdapterEntry) entry).key;
        BiMap<?, ?> owners = ReflectionUtil.cast(AdapterReflect.access(ForgeRegistry.class, "owners").get(ForgeRegistries.RECIPES));
        unlocked(registry -> {
            IRecipe held = registry.getValue(key);
            if (held != null) { IDS.put(key, RecipeIds.of(registry, held)); }
            IRecipe removed = registry.remove(key);
            if (removed != null) { owners.inverse().remove(removed); }
        });
        ThaumcraftCatalog.regroup();
        return 0;
    }

    @Override public void restore(Object entry, int index) {
        IRecipe recipe = recipe(entry);
        ResourceLocation key = (ResourceLocation) ((AdapterEntry) entry).key;
        unlocked(registry -> RecipeIds.reregister(registry, IDS.getOrDefault(key, -1), recipe));
        IDS.remove(key);
        ThaumcraftCatalog.regroup();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys());
        ThaumcraftArcaneCells cells = ThaumcraftArcaneCells.read(entry, where);
        TableRecipe read = cells == null ? null : TableJson.read(cells.table, where, 3, false);
        TableRecipe recipe = read == null || entry.has("mirrored") ? read : read.withMirrored(false);
        Integer vis = AdapterJson.wholeOr(entry, "vis", where, 0, Integer.MAX_VALUE, 0);
        Object crystals = ThaumcraftAspects.optional(entry, "crystals", where);
        String research = entry.has("research") ? Json.text(entry.get("research")) : "";
        if (research == null) { AdapterJson.fail(where, "research must be a research key"); return; }
        if (cells == null || recipe == null || vis == null || crystals == null) { return; }
        String given = Json.text(entry.get("name"));
        String replace = entry.has("replace") ? Json.text(entry.get("replace")) : "";
        if (replace == null || !replace.isEmpty() && !"output".equals(replace) && !"name".equals(replace)) { AdapterJson.fail(where, "replace must be output or name"); return; }
        if ("name".equals(replace) && (given == null || given.trim().isEmpty())) { AdapterJson.fail(where, "replace name needs a name"); return; }
        replaced(replace, given, recipe.output);
        ResourceLocation name = name(given, recipe.output, where);
        if (name == null) { return; }
        IRecipe made = (IRecipe) build(research, vis, crystals, recipe, cells.ingredients(recipe));
        made.setRegistryName(name);
        unlocked(registry -> registry.register(made));
        ThaumcraftCatalog.regroup();
    }

    private void replaced(String replace, @Nullable String given, ItemStack output) throws ReflectiveOperationException {
        if (replace.isEmpty()) { return; }
        String text = given == null ? "" : given.trim();
        ResourceLocation named = new ResourceLocation(text.contains(":") ? text : "rdpl:" + text);
        for (Object each : entries()) {
            AdapterEntry held = (AdapterEntry) each;
            boolean hit = "output".equals(replace) ? ItemStack.areItemsEqual(recipe(held).getRecipeOutput(), output) : held.key.equals(named);
            if (hit) { remove(held); }
        }
    }

    @Nullable private ResourceLocation name(@Nullable String given, ItemStack output, String where) {
        if (given != null && !given.trim().isEmpty()) {
            ResourceLocation named = new ResourceLocation(given.trim().contains(":") ? given.trim() : "rdpl:" + given.trim());
            return ForgeRegistries.RECIPES.containsKey(named) ? AdapterJson.fail(where, "recipe name " + named + " is already registered") : named;
        }
        ResourceLocation item = output.getItem().getRegistryName();
        String base = prefix + (item == null ? "output" : item.getNamespace() + "_" + item.getPath());
        ResourceLocation name = new ResourceLocation("rdpl", base);
        for (int i = 2; ForgeRegistries.RECIPES.containsKey(name); i++) { name = new ResourceLocation("rdpl", base + "_" + i); }
        return name;
    }
}
