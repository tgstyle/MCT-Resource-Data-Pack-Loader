package mctmods.resourcedatapackloader.core.integration.botaniatweaks;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public final class BotaniaTweaksAgglomeration implements AdapterTarget {
    private static final String RECIPES = "quaternary.botaniatweaks.modules.botania.recipe.AgglomerationRecipes";
    private final AdapterIssued issued = new AdapterIssued();

    private static List<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(RECIPES), "recipes")); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        recipes().forEach(recipe -> fresh.add(new AdapterEntry(recipe)));
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        List<Object> inputs = AdapterReflect.copyOf(recipe, "getRecipeStacks");
        inputs.addAll(AdapterReflect.copyOf(recipe, "getRecipeOreKeys"));
        return inputs;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(((AdapterEntry) entry).key, "getRecipeOutputCopy"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> recipes = recipes();
        Object recipe = ((AdapterEntry) entry).key;
        for (int i = 0; i < recipes.size(); i++) {
            if (recipes.get(i) == recipe) {
                recipes.remove(i);
                return i;
            }
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> recipes = recipes();
        recipes.add(Math.min(index, recipes.size()), ((AdapterEntry) entry).key);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, AgglomerationBuilder.KEYS);
        Object recipe = AgglomerationBuilder.recipe(entry, where);
        if (recipe != null) { recipes().add(recipe); }
    }
}
