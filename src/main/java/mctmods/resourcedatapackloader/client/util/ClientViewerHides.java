package mctmods.resourcedatapackloader.client.util;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

public final class ClientViewerHides {
    private static volatile Set<Identifier> recipes = Set.of();
    private static volatile IntSet displays = new IntOpenHashSet();
    private static volatile Int2ObjectMap<Identifier> local = new Int2ObjectOpenHashMap<>();

    private ClientViewerHides() {}

    public static void receive(List<Identifier> hiddenRecipes, List<Integer> hiddenDisplays) {
        recipes = new HashSet<>(hiddenRecipes);
        displays = new IntOpenHashSet(hiddenDisplays);
    }

    public static void local(RecipeManager manager) {
        Int2ObjectMap<Identifier> mapped = new Int2ObjectOpenHashMap<>();
        for (RecipeHolder<?> holder : manager.getRecipes()) { manager.listDisplaysForRecipe(holder.id(), entry -> mapped.put(entry.id().index(), holder.id().identifier())); }
        local = mapped;
    }

    public static boolean hidesRecipe(Identifier id) { return recipes.contains(id); }

    public static boolean hidesDisplay(int index) { return displays.contains(index); }

    public static boolean hidesLocal(int index) {
        Identifier id = local.get(index);
        return id != null && recipes.contains(id);
    }

    public static void clear() {
        recipes = Set.of();
        displays = new IntOpenHashSet();
        local = new Int2ObjectOpenHashMap<>();
    }
}
