package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ViewerDef {
    public final ResourceLocation key;
    public final List<Info> info;
    public final List<String> addItems;
    public final List<String> hideItems;
    public final List<String> hideFluids;
    public final List<String> categories;
    @Nullable public final RecipeSelector recipes;
    public final Map<String, List<String>> subtypes;
    public final List<Catalyst> catalysts;

    public ViewerDef(ResourceLocation key, List<Info> info, List<String> addItems, List<String> hideItems, List<String> hideFluids, List<String> categories, @Nullable RecipeSelector recipes, Map<String, List<String>> subtypes, List<Catalyst> catalysts) {
        this.key = key;
        this.info = info;
        this.addItems = addItems;
        this.hideItems = hideItems;
        this.hideFluids = hideFluids;
        this.categories = categories;
        this.recipes = recipes;
        this.subtypes = subtypes;
        this.catalysts = catalysts;
    }

    public boolean empty() { return info.isEmpty() && addItems.isEmpty() && hideItems.isEmpty() && hideFluids.isEmpty() && categories.isEmpty() && recipes == null && subtypes.isEmpty() && catalysts.isEmpty(); }

    public static final class Info {
        public final List<String> items;
        public final String text;

        public Info(List<String> items, String text) {
            this.items = items;
            this.text = text;
        }
    }

    public static final class Catalyst {
        public final String category;
        public final List<String> items;

        public Catalyst(String category, List<String> items) {
            this.category = category;
            this.items = items;
        }
    }
}
