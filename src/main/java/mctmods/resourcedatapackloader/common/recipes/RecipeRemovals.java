package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.anvils.ContentAnvils;
import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.potions.BrewingRecipes;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridges;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryModifiable;

public final class RecipeRemovals {
    private static final List<RecipeSelector> SPARED = new ArrayList<>();
    private static final List<RecipeSelector> UNSPARED = new ArrayList<>();
    private static final List<String> FILE_KEYS = Stream.concat(Stream.of("requires", "includeScripted", "outputNbt", "grid"), RecipeSelector.KEYS.stream()).collect(Collectors.toList());
    private static int removed;

    private RecipeRemovals() {}

    public static void apply(IForgeRegistry<IRecipe> registry) {
        removed = 0;
        if (!Config.recipes.removals) { return; }
        readSelectors();
        if (SPARED.isEmpty() && UNSPARED.isEmpty()) { return; }
        removed = removeWhere(registry, (key, recipe) -> !RecipeSpared.spares(key) && selects(SPARED, key, recipe) || selects(UNSPARED, key, recipe)).size();
    }

    public static void readSelectors() {
        SPARED.clear();
        UNSPARED.clear();
        if (!Config.recipes.removals) { return; }
        Json.eachObject(PackManager.RECIPE_REMOVALS, "recipe removal file", (key, json) -> {
            Json.unknownKeys(json, "the top level", FILE_KEYS);
            if (!ContentRegistry.available(json, key)) { return; }
            RecipeSelector selector = new RecipeSelector();
            selector.read(key, json);
            if (!selector.selectsNothing()) { (Json.getBoolean(json, "includeScripted", false) ? UNSPARED : SPARED).add(selector); }
        });
    }

    public static List<RecipeSelector> selectors() {
        List<RecipeSelector> all = new ArrayList<>(SPARED);
        all.addAll(UNSPARED);
        return all;
    }

    public static void applyLate() {
        if (!UNSPARED.isEmpty()) { removed += removeWhere(ForgeRegistries.RECIPES, (key, recipe) -> selects(UNSPARED, key, recipe)).size(); }
        int bridged = 0;
        List<RecipeSelector> all = selectors();
        for (RecipeSelector selector : all) { bridged += RecipeBridges.removedBy(selector); }
        int others = FurnaceRecipes.removeSelected(all) + BrewingRecipes.removeSelected(all) + ContentAnvils.removeSelected(all);
        if (removed > 0 || bridged > 0 || others > 0) { Summary.info("recipes.removed", "Removed " + removed + " crafting recipe(s), " + bridged + " machine recipe(s) and " + others + " furnace, brewing or anvil recipe(s)"); }
    }

    public static List<ResourceLocation> removeWhere(IForgeRegistry<IRecipe> registry, BiPredicate<ResourceLocation, IRecipe> doomed) { return removeWhere(registry, doomed, "removed"); }

    public static List<ResourceLocation> removeWhere(IForgeRegistry<IRecipe> registry, BiPredicate<ResourceLocation, IRecipe> doomed, String outcome) {
        IForgeRegistryModifiable<IRecipe> modifiable = modifiable(registry, "no recipes were " + outcome);
        if (modifiable == null) { return new ArrayList<>(); }
        List<ResourceLocation> keys = new ArrayList<>();
        for (ResourceLocation key : registry.getKeys()) {
            if (doomed.test(key, registry.getValue(key))) { keys.add(key); }
        }
        for (ResourceLocation key : keys) { drop(modifiable, registry, key); }
        return keys;
    }

    static void drop(IForgeRegistryModifiable<IRecipe> modifiable, IForgeRegistry<IRecipe> registry, ResourceLocation key) {
        IRecipe old = registry.getValue(key);
        int id = RecipeIds.of(registry, old);
        modifiable.remove(key);
        if (old != null) {
            RecipeJournal.removed(key, old, id);
            if (Config.reload.recipes) { RecipeIds.free(key, id); }
        }
    }

    static void register(IForgeRegistry<IRecipe> registry, ResourceLocation key, IRecipe recipe) {
        ContentOwners.as(key.getNamespace(), () -> {
            IRecipe named = recipe.setRegistryName(key);
            Integer id = RecipeIds.freed(key);
            if (id == null || !(registry instanceof ForgeRegistry)) { registry.register(named); }
            else { RecipeIds.reregister((ForgeRegistry<IRecipe>) registry, id, named); }
            RecipeJournal.added(key, named);
        });
    }

    @Nullable static IForgeRegistryModifiable<IRecipe> modifiable(IForgeRegistry<IRecipe> registry) { return registry instanceof IForgeRegistryModifiable ? (IForgeRegistryModifiable<IRecipe>) registry : null; }

    @Nullable static IForgeRegistryModifiable<IRecipe> modifiable(IForgeRegistry<IRecipe> registry, String outcome) {
        IForgeRegistryModifiable<IRecipe> modifiable = modifiable(registry);
        if (modifiable == null) { ContentLog.LOGGER.error("The recipe registry cannot be modified, {}", outcome); }
        return modifiable;
    }

    private static boolean selects(List<RecipeSelector> selectors, ResourceLocation key, IRecipe recipe) {
        for (RecipeSelector selector : selectors) {
            if (selector.selects(key, recipe)) { return true; }
        }
        return false;
    }
}
