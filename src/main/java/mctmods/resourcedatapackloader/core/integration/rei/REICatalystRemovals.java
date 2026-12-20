package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.entry.EntryStack;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public final class REICatalystRemovals {
    private static final String PLUGINS = "plugins/";
    private static int built = -1;
    private static Map<Identifier, ItemSelection> selections = Map.of();

    private REICatalystRemovals() {}

    public static List<EntryIngredient> filter(CategoryIdentifier<?> category, List<EntryIngredient> workstations) {
        ItemSelection selection = selection(category.getIdentifier());
        if (selection == null) { return workstations; }
        List<EntryIngredient> kept = new ArrayList<>(workstations.size());
        for (EntryIngredient each : workstations) {
            List<EntryStack<?>> left = new ArrayList<>(each.size());
            for (EntryStack<?> stack : each) {
                if (stack.getValue() instanceof ItemStack item && selection.matches(item)) { continue; }
                left.add(stack);
            }
            if (left.size() == each.size()) { kept.add(each); }
            else if (!left.isEmpty()) { kept.add(EntryIngredient.of(left)); }
        }
        return Collections.unmodifiableList(kept);
    }

    @Nullable private static synchronized ItemSelection selection(Identifier id) {
        int generation = PackManager.get().getGeneration();
        if (generation != built) {
            Map<Identifier, ItemSelection> byId = new HashMap<>();
            for (Map.Entry<String, List<String>> removal : ViewerFiles.removedCatalysts().entrySet()) {
                Identifier named = Identifier.tryParse(removal.getKey());
                if (named == null) { ContentLog.LOGGER.error("A viewer file names the remove_catalysts category '{}', which is not an identifier, skipping it", removal.getKey()); }
                else {
                    ItemSelection selection = byId.get(named);
                    if (selection == null) {
                        selection = new ItemSelection("Viewer remove_catalysts", "removes");
                        byId.put(named, selection);
                    }
                    selection.readNames(removal.getValue(), ResourceDataPackLoader.id("viewer"));
                }
            }
            selections = byId;
            built = generation;
        }
        ItemSelection direct = selections.get(id);
        if (direct != null || !id.getPath().startsWith(PLUGINS)) { return direct; }
        return selections.get(id.withPath(id.getPath().substring(PLUGINS.length())));
    }
}
