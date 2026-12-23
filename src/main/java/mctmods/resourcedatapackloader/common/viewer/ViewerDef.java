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
    public final boolean withPlacedForm;
    public final List<String> hideFluids;
    public final List<String> categories;
    @Nullable public final RecipeSelector recipes;
    public final Map<String, List<String>> subtypes;
    public final List<Catalyst> catalysts;
    public final Extras extras;

    public ViewerDef(ResourceLocation key, List<Info> info, List<String> addItems, List<String> hideItems, boolean withPlacedForm, List<String> hideFluids, List<String> categories, @Nullable RecipeSelector recipes, Map<String, List<String>> subtypes, List<Catalyst> catalysts, Extras extras) {
        this.key = key;
        this.info = info;
        this.addItems = addItems;
        this.hideItems = hideItems;
        this.withPlacedForm = withPlacedForm;
        this.hideFluids = hideFluids;
        this.categories = categories;
        this.recipes = recipes;
        this.subtypes = subtypes;
        this.catalysts = catalysts;
        this.extras = extras;
    }

    public boolean empty() { return info.isEmpty() && addItems.isEmpty() && hideItems.isEmpty() && hideFluids.isEmpty() && categories.isEmpty() && recipes == null && subtypes.isEmpty() && catalysts.isEmpty() && extras.empty(); }

    public static final class Extras {
        public final List<Catalyst> removeCatalysts;
        public final List<String> hideInfo;
        public final List<String> categoryOrder;
        public final List<String> addFluids;
        public final List<Typed> addIngredients;
        public final List<Typed> hideIngredients;
        public final List<Custom> custom;
        public final boolean anyCategory;
        public final boolean drops;

        public Extras(List<Catalyst> removeCatalysts, List<String> hideInfo, List<String> categoryOrder, List<String> addFluids, List<Typed> addIngredients, List<Typed> hideIngredients, List<Custom> custom, boolean anyCategory, boolean drops) {
            this.custom = custom;
            this.anyCategory = anyCategory;
            this.drops = drops;
            this.removeCatalysts = removeCatalysts;
            this.hideInfo = hideInfo;
            this.categoryOrder = categoryOrder;
            this.addFluids = addFluids;
            this.addIngredients = addIngredients;
            this.hideIngredients = hideIngredients;
        }

        public boolean empty() { return removeCatalysts.isEmpty() && hideInfo.isEmpty() && categoryOrder.isEmpty() && addFluids.isEmpty() && addIngredients.isEmpty() && hideIngredients.isEmpty() && custom.isEmpty() && !drops; }
    }

    public static final class Custom {
        public final String id;
        public final String title;
        public final String icon;
        public final List<Row> rows;
        public final List<String> catalysts;

        public Custom(String id, String title, String icon, List<Row> rows, List<String> catalysts) {
            this.id = id;
            this.title = title;
            this.icon = icon;
            this.rows = rows;
            this.catalysts = catalysts;
        }
    }

    public static final class Row {
        public final List<String> inputs;
        public final List<String> outputs;
        public final String text;

        public Row(List<String> inputs, List<String> outputs, String text) {
            this.inputs = inputs;
            this.outputs = outputs;
            this.text = text;
        }
    }

    public static final class Typed {
        public final String type;
        public final List<String> entries;

        public Typed(String type, List<String> entries) {
            this.type = type;
            this.entries = entries;
        }
    }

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
