package mctmods.resourcedatapackloader.core.integration.naturesaura;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class NaturesAuraSpawning extends NaturesAuraMapTarget {
    NaturesAuraSpawning() { super("spawning", "ANIMAL_SPAWNER_RECIPES", "de.ellpeck.naturesaura.api.recipes.AnimalSpawnerRecipe", "name", "entity", "aura", "time", "input"); }

    @Override List<Object> inputsOf(Object recipe) throws ReflectiveOperationException { return new ArrayList<>(Arrays.asList((Object[]) member(recipe, "ingredients"))); }

    @Override List<Object> outputsOf(Object recipe) throws ReflectiveOperationException { return Collections.singletonList(member(recipe, "entity").toString()); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation id, String where) throws ReflectiveOperationException {
        String entity = Json.text(entry.get("entity"));
        Integer aura = AdapterJson.whole(entry, "aura", where, 1, Integer.MAX_VALUE);
        Integer time = AdapterJson.whole(entry, "time", where, 1, Integer.MAX_VALUE);
        if (entity == null) { return AdapterJson.fail(where, "entity must be an entity id"); }
        ResourceLocation type = new ResourceLocation(entity.trim());
        if (!ForgeRegistries.ENTITIES.containsKey(type)) { return AdapterJson.fail(where, "entity " + entity + " is unknown"); }
        Ingredient[] fed = ingredients(entry, where, Integer.MAX_VALUE);
        if (aura == null || time == null || fed == null) { return null; }
        return AdapterReflect.create(recipeType(), id, type, aura, time, fed);
    }
}
