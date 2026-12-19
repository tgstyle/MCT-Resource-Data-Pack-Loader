package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class RootsSummonCreature extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.SummonCreatureRecipe";

    RootsSummonCreature() { super("summonCreatureRecipes", "summon_creature", "name", "entity", "inputs"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return RootsNames.listed(entry, "getIngredients", nameOf(entry)); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        Object type = AdapterReflect.call(entry, "getClazz");
        if (type != null) { list.add(RootsNames.entityName((Class<?>) type)); }
        list.add(nameOf(entry));
        return list;
    }

    @Override void changed() throws ReflectiveOperationException {
        Map<Object, Object> classes = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(RootsNames.recipes(), "summonCreatureClasses")));
        classes.clear();
        for (Object recipe : RootsNames.recipeMap("summonCreatureRecipes").values()) { classes.put(AdapterReflect.call(recipe, "getClazz"), recipe); }
    }

    @Override void install(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        Object recipe = build(entry, name, where);
        if (recipe != null) { AdapterReflect.invoke(null, RootsNames.recipes(), "addSummonCreatureEntry", recipe); }
    }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        Class<? extends EntityLivingBase> type = RootsNames.livingOf(entry, where);
        List<Ingredient> ingredients = RootsNames.ingredients(entry, "inputs", 1, 10, where);
        if (type == null || ingredients == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), name, type, ingredients);
    }
}
