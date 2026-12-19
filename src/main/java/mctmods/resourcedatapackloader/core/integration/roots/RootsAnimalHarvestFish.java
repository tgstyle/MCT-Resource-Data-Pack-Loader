package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class RootsAnimalHarvestFish extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.AnimalHarvestFishRecipe";

    RootsAnimalHarvestFish() { super("fishRecipes", "animal_harvest_fish", "name", "output", "weight"); }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(nameOf(entry)); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getItemStack"); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer weight = AdapterJson.whole(entry, "weight", where, 1, Integer.MAX_VALUE);
        if (output == null || weight == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), name, output.copy(), weight);
    }
}
