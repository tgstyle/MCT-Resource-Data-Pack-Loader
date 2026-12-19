package mctmods.resourcedatapackloader.core.integration.theaurorian;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

abstract class TheAurorianRecipeList implements AdapterTarget {
    private static final String HANDLERS = "com.shiroroku.theaurorian.Recipes.";
    private final String handler;

    TheAurorianRecipeList(String handler) { this.handler = handler; }

    final List<Object> list() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(HANDLERS + handler), "allRecipes"))); }

    @Nullable static List<ItemStack> matching(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return AdapterJson.fail(where, member + " must be an item or an #ore name"); }
        Ingredient ingredient = AdapterIngredients.ingredient(text, where);
        if (ingredient == null) { return null; }
        List<ItemStack> found = new ArrayList<>(Arrays.asList(ingredient.getMatchingStacks()));
        return found.isEmpty() ? AdapterJson.fail(where, member + " " + text + " matches no item") : found;
    }

    @Override public final List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(list()); }

    @Override public final List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public final int remove(Object entry) throws ReflectiveOperationException {
        List<Object> live = list();
        for (int i = 0; i < live.size(); i++) {
            if (live.get(i) != entry) { continue; }
            live.remove(i);
            return i;
        }
        return -1;
    }

    @Override public final void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> live = list();
        live.add(Math.min(index, live.size()), entry);
    }
}
