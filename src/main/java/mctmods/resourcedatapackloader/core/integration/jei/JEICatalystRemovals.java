package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.common.collect.ImmutableListMultimap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.resources.Identifier;

public final class JEICatalystRemovals {
    private static int built = -1;
    private static Map<Identifier, ItemSelection> selections = Map.of();

    private JEICatalystRemovals() {}

    public static ImmutableListMultimap<IRecipeType<?>, Consumer<IIngredientAcceptor<?>>> filter(ImmutableListMultimap<IRecipeType<?>, Consumer<IIngredientAcceptor<?>>> source) {
        Map<Identifier, ItemSelection> byUid = selections();
        if (byUid.isEmpty()) { return source; }
        Set<Identifier> seen = new HashSet<>();
        ImmutableListMultimap.Builder<IRecipeType<?>, Consumer<IIngredientAcceptor<?>>> kept = ImmutableListMultimap.builder();
        for (Map.Entry<IRecipeType<?>, Consumer<IIngredientAcceptor<?>>> entry : source.entries()) {
            Identifier uid = entry.getKey().getUid();
            ItemSelection selection = byUid.get(uid);
            Consumer<IIngredientAcceptor<?>> adder = entry.getValue();
            if (selection == null) { kept.put(entry.getKey(), adder); }
            else {
                seen.add(uid);
                kept.put(entry.getKey(), target -> adder.accept(new JEICatalystFilter(target, selection)));
            }
        }
        for (Identifier uid : byUid.keySet()) {
            if (!seen.contains(uid)) { ContentLog.LOGGER.error("A viewer file removes catalysts from '{}', which has no catalysts registered, so nothing is removed", uid); }
        }
        return kept.build();
    }

    private static synchronized Map<Identifier, ItemSelection> selections() {
        int generation = PackManager.get().getGeneration();
        if (generation != built) {
            Map<Identifier, ItemSelection> byUid = new HashMap<>();
            for (Map.Entry<String, List<String>> removal : ViewerFiles.removedCatalysts().entrySet()) {
                Identifier named = Identifier.tryParse(removal.getKey());
                if (named == null) { ContentLog.LOGGER.error("A viewer file names the remove_catalysts category '{}', which is not an identifier, skipping it", removal.getKey()); }
                else {
                    ItemSelection selection = byUid.get(named);
                    if (selection == null) {
                        selection = new ItemSelection("Viewer remove_catalysts", "removes");
                        byUid.put(named, selection);
                    }
                    selection.readNames(removal.getValue(), ResourceDataPackLoader.id("viewer"));
                }
            }
            selections = byUid;
            built = generation;
        }
        return selections;
    }
}
