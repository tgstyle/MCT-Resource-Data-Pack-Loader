package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class RootsRunicShearEntity extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.RunicShearEntityRecipe";
    private static final String CONDITIONAL = "epicsquid.roots.recipe.RunicShearConditionalEntityRecipe";

    RootsRunicShearEntity() { super("runicShearEntityRecipes", "runic_shear_entity", "name", "entity", "output", "cooldown"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Arrays.asList(nameOf(entry), RootsNames.entityName((Class<?>) AdapterReflect.call(entry, "getClazz"))); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Ingredient match = (Ingredient) Objects.requireNonNull(AdapterReflect.call(entry, "getDropMatch"));
        return new ArrayList<>(Arrays.asList(match.getMatchingStacks()));
    }

    @Override void changed() throws ReflectiveOperationException { AdapterReflect.invoke(null, RootsNames.recipes(), "clearGeneratedEntityRecipes"); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        String id = Json.text(entry.get("entity"));
        if (id == null) { return AdapterJson.fail(where, "entity must be an entity id"); }
        Class<? extends EntityLivingBase> type = RootsNames.entityClass(id, where);
        List<ItemStack> outputs = outputsOf(entry, where);
        Integer cooldown = AdapterJson.wholeOr(entry, "cooldown", where, 0, Integer.MAX_VALUE, 0);
        if (type == null || outputs == null || cooldown == null) { return null; }
        if (outputs.size() == 1) { return AdapterReflect.create(AdapterReflect.type(RECIPE), name, outputs.get(0), type, cooldown); }
        Function<EntityLivingBase, ItemStack> pick = living -> outputs.get(living.getRNG().nextInt(outputs.size())).copy();
        return AdapterReflect.create(AdapterReflect.type(CONDITIONAL), name, pick, new HashSet<>(outputs), type, cooldown);
    }

    @Nullable private static List<ItemStack> outputsOf(JsonObject entry, String where) {
        List<ItemStack> stacks = new ArrayList<>();
        for (JsonElement element : RootsPredicates.listed(entry.get("output"))) {
            String text = Json.text(element);
            ItemStack stack = text == null ? AdapterJson.fail(where, "output must be an item or a list of items") : AdapterJson.itemText(text, where);
            if (stack == null) { return null; }
            stacks.add(stack.copy());
        }
        return stacks.isEmpty() ? AdapterJson.fail(where, "output must be an item or a list of items") : stacks;
    }
}
