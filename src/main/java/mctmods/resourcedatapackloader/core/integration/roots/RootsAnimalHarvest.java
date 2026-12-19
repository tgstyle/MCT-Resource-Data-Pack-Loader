package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

final class RootsAnimalHarvest extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.AnimalHarvestRecipe";

    RootsAnimalHarvest() { super("harvestRecipes", "animal_harvest", "name", "entity"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return classInputs(entry, "getHarvestClass"); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override void changed() throws ReflectiveOperationException { AdapterReflect.invoke(null, RootsNames.recipes(), "removeAnimalHarvestRecipe", new ResourceLocation("roots", "rdpl_refresh")); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        Class<? extends EntityLivingBase> type = RootsNames.livingOf(entry, where);
        return type == null ? null : AdapterReflect.create(AdapterReflect.type(RECIPE), name, type);
    }
}
