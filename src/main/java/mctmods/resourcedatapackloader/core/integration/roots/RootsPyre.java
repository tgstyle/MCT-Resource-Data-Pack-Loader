package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;

final class RootsPyre extends RootsCrafting {
    RootsPyre() { super("pyreCraftingRecipes", "pyre", "epicsquid.roots.recipe.PyreCraftingRecipe", "burnTime"); }

    @Override boolean configure(Object recipe, JsonObject entry, String where) throws ReflectiveOperationException {
        Integer burnTime = AdapterJson.wholeOr(entry, "burnTime", where, 0, Integer.MAX_VALUE, 200);
        if (burnTime == null) { return false; }
        AdapterReflect.call(recipe, "setBurnTime", burnTime);
        return true;
    }
}
