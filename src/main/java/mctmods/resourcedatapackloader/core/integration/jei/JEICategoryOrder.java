package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.resources.ResourceLocation;

public final class JEICategoryOrder {
    private record Wrapped(int generation, Comparator<RecipeType<?>> usual, Comparator<RecipeType<?>> comparator) {}

    private static volatile Wrapped cached = new Wrapped(-1, null, null);

    private JEICategoryOrder() {}

    public static Comparator<RecipeType<?>> wrap(Comparator<RecipeType<?>> usual) {
        Wrapped held = cached;
        if (held.generation() == PackManager.get().getGeneration() && held.usual() == usual) { return held.comparator(); }
        return build(usual);
    }

    public static List<IRecipeCategory<?>> reorder(List<IRecipeCategory<?>> sorted) {
        Map<String, Integer> listed = listed();
        if (listed.isEmpty()) { return sorted; }
        List<IRecipeCategory<?>> copy = new ArrayList<>(sorted);
        copy.sort(Comparator.comparingInt(category -> listed.getOrDefault(category.getRecipeType().getUid().toString(), Integer.MAX_VALUE)));
        return copy;
    }

    private static Map<String, Integer> listed() {
        Map<String, Integer> listed = new HashMap<>();
        for (String name : ViewerFiles.categoryOrder()) {
            ResourceLocation named = ResourceLocation.tryParse(name);
            if (named != null) { listed.putIfAbsent(JEIDisabled.jeiUid(named).toString(), listed.size()); }
        }
        return listed;
    }

    private static synchronized Comparator<RecipeType<?>> build(Comparator<RecipeType<?>> usual) {
        int generation = PackManager.get().getGeneration();
        Map<String, Integer> listed = listed();
        Comparator<RecipeType<?>> ordered = usual;
        if (!listed.isEmpty()) {
            ordered = (first, second) -> {
                int a = listed.getOrDefault(first.getUid().toString(), Integer.MAX_VALUE);
                int b = listed.getOrDefault(second.getUid().toString(), Integer.MAX_VALUE);
                return a == b ? usual.compare(first, second) : Integer.compare(a, b);
            };
        }
        cached = new Wrapped(generation, usual, ordered);
        return ordered;
    }
}
