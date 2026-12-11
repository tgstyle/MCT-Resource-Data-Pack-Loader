package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public record ViewerDef(ResourceLocation key, List<Info> info, List<String> addItems, List<String> hideItems, List<String> hideFluids, List<String> categories, @Nullable RecipeSelector recipes, Map<String, List<String>> subtypes, List<Catalyst> catalysts, List<Group> groups) {
    public boolean empty() { return info.isEmpty() && addItems.isEmpty() && hideItems.isEmpty() && hideFluids.isEmpty() && categories.isEmpty() && recipes == null && subtypes.isEmpty() && catalysts.isEmpty() && groups.isEmpty(); }

    public record Group(ResourceLocation id, String name, List<String> items) {}

    public record Info(List<String> items, String text) {}

    public record Catalyst(String category, List<String> items) {}
}
