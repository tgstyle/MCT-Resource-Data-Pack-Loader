package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.core.config.Config;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistry;

public final class RecipeJournal {
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final List<Runnable> MUTATIONS = new ArrayList<>();

    private RecipeJournal() {}

    static void removed(ResourceLocation key, IRecipe old, int id) {
        if (Config.reload.recipes) { ENTRIES.add(new Entry(key, old, id, true)); }
    }

    public static void added(ResourceLocation key, IRecipe recipe) {
        if (Config.reload.recipes) { ENTRIES.add(new Entry(key, recipe, -1, false)); }
    }

    static void mutated(Runnable undo) {
        if (Config.reload.recipes) { MUTATIONS.add(undo); }
    }

    static boolean addedKey(ResourceLocation key) {
        for (Entry entry : ENTRIES) {
            if (!entry.removed && entry.key.equals(key)) { return true; }
        }
        return false;
    }

    static int size() { return ENTRIES.size() + MUTATIONS.size(); }

    static void undo(ForgeRegistry<IRecipe> registry) {
        for (int i = MUTATIONS.size() - 1; i >= 0; i--) { MUTATIONS.get(i).run(); }
        for (int i = ENTRIES.size() - 1; i >= 0; i--) {
            Entry entry = ENTRIES.get(i);
            if (entry.removed) {
                ContentOwners.as(entry.key.getNamespace(), () -> RecipeIds.reregister(registry, entry.id, entry.recipe));
            }
            else if (registry.getValue(entry.key) == entry.recipe) {
                registry.remove(entry.key);
            }
        }
        clear();
    }

    static void clear() {
        ENTRIES.clear();
        MUTATIONS.clear();
    }

    private static final class Entry {
        final ResourceLocation key;
        final IRecipe recipe;
        final int id;
        final boolean removed;

        Entry(ResourceLocation key, IRecipe recipe, int id, boolean removed) {
            this.key = key;
            this.recipe = recipe;
            this.id = id;
            this.removed = removed;
        }
    }
}
