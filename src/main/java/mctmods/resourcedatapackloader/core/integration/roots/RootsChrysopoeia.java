package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class RootsChrysopoeia extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.ChrysopoeiaRecipe";
    private static final String INGREDIENT = "epicsquid.roots.util.IngredientWithStack";

    RootsChrysopoeia() { super("chrysopoeiaRecipes", "chrysopoeia", "name", "input", "output"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        Object ingredient = AdapterReflect.call(entry, "getIngredient");
        Object stack = ingredient == null ? null : AdapterReflect.call(ingredient, "getIngredient");
        if (stack != null) { list.add(stack); }
        list.add(nameOf(entry));
        return list;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        Object output = AdapterReflect.call(entry, "getOutput");
        if (output != null) { list.add(output); }
        list.add(nameOf(entry));
        return list;
    }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        ItemStack input = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (input == null || output == null) { return null; }
        Object ingredient = AdapterReflect.create(AdapterReflect.type(INGREDIENT), input.copy());
        Object recipe = AdapterReflect.create(AdapterReflect.type(RECIPE), ingredient, output.copy());
        AdapterReflect.call(recipe, "setRegistryName", name);
        return recipe;
    }
}
