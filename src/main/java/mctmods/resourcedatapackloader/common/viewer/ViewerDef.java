package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public record ViewerDef(ResourceLocation key, List<Info> info, List<String> addItems, List<String> hideItems, boolean withPlacedForm, List<String> hideFluids, List<String> categories, @Nullable RecipeSelector recipes, Map<String, List<String>> subtypes, List<Catalyst> catalysts, List<Group> groups, Extras extras) {
    public boolean empty() { return info.isEmpty() && addItems.isEmpty() && hideItems.isEmpty() && hideFluids.isEmpty() && categories.isEmpty() && recipes == null && subtypes.isEmpty() && catalysts.isEmpty() && groups.isEmpty() && extras.empty(); }

    public record Group(ResourceLocation id, String name, List<String> items) {}

    public record Info(List<String> items, String text) {}

    public record Catalyst(String category, List<String> items) {}

    public record Typed(String type, List<String> entries) {}

    public record Custom(String id, String title, String icon, List<Row> rows, List<String> catalysts) {}

    public record Row(List<String> inputs, List<String> outputs, String text) {}

    public record Extras(List<Catalyst> removeCatalysts, List<String> hideInfo, List<String> categoryOrder, List<String> addFluids, List<Typed> addIngredients, List<Typed> hideIngredients, List<Custom> custom, boolean anyCategory, boolean drops) {
        public boolean empty() { return removeCatalysts.isEmpty() && hideInfo.isEmpty() && categoryOrder.isEmpty() && addFluids.isEmpty() && addIngredients.isEmpty() && hideIngredients.isEmpty() && custom.isEmpty() && !drops; }
    }
}
