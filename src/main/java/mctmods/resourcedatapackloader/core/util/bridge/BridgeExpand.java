package mctmods.resourcedatapackloader.core.util.bridge;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public final class BridgeExpand {
    private BridgeExpand() {}

    @Nullable public static List<ItemStack> stacks(String text, String where) { return stacks(text, where, text + " matches no items"); }

    @Nullable public static List<ItemStack> stacks(String text, String where, String empty) {
        Ingredient ingredient = AdapterIngredients.ingredient(text, where);
        if (ingredient == null) { return null; }
        List<ItemStack> found = new ArrayList<>();
        for (ItemStack stack : ingredient.getMatchingStacks()) { found.add(stack.copy()); }
        return found.isEmpty() ? AdapterJson.fail(where, empty) : found;
    }

    @Nullable public static List<List<ItemStack>> choices(JsonObject entry, String where) {
        List<List<ItemStack>> found = new ArrayList<>();
        for (String text : Json.strings(entry, "inputs")) {
            List<ItemStack> options = stacks(text, where);
            if (options == null) { return null; }
            found.add(options);
        }
        return found;
    }

    public static <T> List<List<T>> product(List<List<T>> choices, UnaryOperator<T> copier) {
        List<List<T>> found = Collections.singletonList(Collections.emptyList());
        for (List<T> options : choices) {
            List<List<T>> next = new ArrayList<>();
            for (List<T> prefix : found) {
                for (T option : options) {
                    List<T> grown = new ArrayList<>(prefix);
                    grown.add(copier.apply(option));
                    next.add(grown);
                }
            }
            found = next;
        }
        return found;
    }
}
