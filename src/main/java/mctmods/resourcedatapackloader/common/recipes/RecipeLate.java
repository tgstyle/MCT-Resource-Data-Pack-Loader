package mctmods.resourcedatapackloader.common.recipes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

public final class RecipeLate {
    private static final Set<ResourceLocation> SEEN = new HashSet<>();

    private RecipeLate() {}

    static void settle(IForgeRegistry<IRecipe> registry) {
        SEEN.clear();
        SEEN.addAll(registry.getKeys());
    }

    public static void apply() {
        RecipeRemainders.applyLate();
        RecipeTransfer.applyLate();
        CraftRules.applyLate();
    }

    static <E, T> void each(List<E> entries, Function<E, RecipeSelector> scope, Predicate<E> scripted, BiConsumer<List<T>, E> collect, Map<ResourceLocation, List<T>> into) {
        List<E> with = new ArrayList<>();
        List<E> without = new ArrayList<>();
        for (E entry : entries) { (scripted.test(entry) ? with : without).add(entry); }
        RecipeSelector.byRecipe(ForgeRegistries.RECIPES, with, scope, collect, into, key -> !SEEN.contains(key));
        RecipeSelector.byRecipe(ForgeRegistries.RECIPES, without, scope, collect, into, key -> !SEEN.contains(key) && !RecipeSpared.scripted(key));
    }
}
