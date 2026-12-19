package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class RootsRunicShearEntity extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.RunicShearEntityRecipe";

    RootsRunicShearEntity() { super("runicShearEntityRecipes", "runic_shear_entity", "name", "entity", "output", "cooldown"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Arrays.asList(nameOf(entry), RootsNames.entityName((Class<?>) AdapterReflect.call(entry, "getClazz"))); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getDrop"); }

    @Override void changed() throws ReflectiveOperationException { AdapterReflect.invoke(null, RootsNames.recipes(), "clearGeneratedEntityRecipes"); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        String id = Json.text(entry.get("entity"));
        if (id == null) { return AdapterJson.fail(where, "entity must be an entity id"); }
        Class<? extends EntityLivingBase> type = RootsNames.entityClass(id, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer cooldown = AdapterJson.wholeOr(entry, "cooldown", where, 0, Integer.MAX_VALUE, 0);
        if (type == null || output == null || cooldown == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), name, output.copy(), type, cooldown);
    }
}
