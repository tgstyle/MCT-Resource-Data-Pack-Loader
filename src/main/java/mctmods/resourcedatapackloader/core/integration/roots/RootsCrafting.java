package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

abstract class RootsCrafting extends RootsMapTarget {
    private static final int SLOTS = 5;
    private final String type;

    RootsCrafting(String field, String prefix, String type, String... extraKeys) {
        super(field, prefix, keys(extraKeys));
        this.type = type;
    }

    private static List<String> keys(String[] extra) {
        List<String> keys = new ArrayList<>(Arrays.asList("name", "output", "xp", "inputs"));
        keys.addAll(Arrays.asList(extra));
        return Collections.unmodifiableList(keys);
    }

    boolean configure(Object recipe, JsonObject entry, String where) throws ReflectiveOperationException { return true; }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return RootsNames.listed(entry, "getIngredients", nameOf(entry)); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return resultOutputs(entry); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer xp = AdapterJson.wholeOr(entry, "xp", where, 0, Integer.MAX_VALUE, 0);
        List<Ingredient> inputs = RootsNames.ingredients(entry, "inputs", SLOTS, SLOTS, where);
        if (output == null || xp == null || inputs == null) { return null; }
        Object recipe = AdapterReflect.create(AdapterReflect.type(type), output.copy(), xp);
        for (Ingredient ingredient : inputs) { AdapterReflect.call(recipe, "addIngredient", ingredient); }
        AdapterReflect.call(recipe, "setName", name.getPath());
        return configure(recipe, entry, where) ? recipe : null;
    }
}
