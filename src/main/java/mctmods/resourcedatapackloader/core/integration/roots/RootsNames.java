package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class RootsNames {
    static final String RECIPES = "epicsquid.roots.init.ModRecipes";
    private static final String STATE_PREDICATE = "epicsquid.roots.recipe.transmutation.StatePredicate";

    private RootsNames() {}

    static Class<?> recipes() throws ClassNotFoundException { return AdapterReflect.type(RECIPES); }

    static Map<ResourceLocation, Object> recipeMap(String field) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(recipes(), field))); }

    @Nullable static IBlockState state(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return AdapterJson.fail(where, member + " must be a block state"); }
        return ContentStates.parse(text, where);
    }

    @Nullable static Object value(Class<?> type, JsonElement element, String where) {
        if (!element.isJsonPrimitive()) { return AdapterJson.fail(where, "value must be a number, text or true or false"); }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (type == Boolean.class && primitive.isBoolean()) { return primitive.getAsBoolean(); }
        if (type == String.class && primitive.isString()) { return primitive.getAsString(); }
        if (primitive.isNumber()) {
            if (type == Integer.class && primitive.getAsDouble() == primitive.getAsInt()) { return primitive.getAsInt(); }
            if (type == Float.class) { return primitive.getAsFloat(); }
            if (type == Double.class) { return primitive.getAsDouble(); }
        }
        if (type.isEnum() && primitive.isString()) {
            for (Object constant : type.getEnumConstants()) {
                if (((Enum<?>) constant).name().equalsIgnoreCase(primitive.getAsString())) { return constant; }
            }
        }
        return AdapterJson.fail(where, "value " + element + " does not fit " + type.getSimpleName());
    }

    static Object predicate(IBlockState state) throws ReflectiveOperationException { return AdapterReflect.create(AdapterReflect.type(STATE_PREDICATE), state); }

    @Nullable static Class<? extends Entity> anyEntityClass(String id, String where) {
        EntityEntry entry = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(id.trim()));
        return entry == null ? AdapterJson.fail(where, "entity " + id + " is unknown") : entry.getEntityClass();
    }

    @Nullable static Class<? extends EntityLivingBase> entityClass(String id, String where) {
        Class<? extends Entity> type = anyEntityClass(id, where);
        if (type == null) { return null; }
        if (!EntityLivingBase.class.isAssignableFrom(type)) { return AdapterJson.fail(where, "entity " + id + " is not a living entity"); }
        return type.asSubclass(EntityLivingBase.class);
    }

    @Nullable static Class<? extends EntityLivingBase> livingOf(JsonObject entry, String where) {
        String id = Json.text(entry.get("entity"));
        return id == null ? AdapterJson.fail(where, "entity must be an entity id") : entityClass(id, where);
    }

    @Nullable static Class<? extends Entity> entityOf(JsonObject entry, String where) {
        String id = Json.text(entry.get("entity"));
        return id == null ? AdapterJson.fail(where, "entity must be an entity id") : anyEntityClass(id, where);
    }

    @Nullable static List<Ingredient> ingredients(JsonObject entry, String member, int least, int most, String where) {
        List<String> texts = Json.strings(entry, member);
        if (texts.size() < least || texts.size() > most) { return AdapterJson.fail(where, member + " must hold " + (least == most ? String.valueOf(least) : least + " to " + most) + " items"); }
        List<Ingredient> list = new ArrayList<>();
        for (String text : texts) {
            Ingredient ingredient = AdapterIngredients.ingredient(text, where);
            if (ingredient == null) { return null; }
            list.add(ingredient);
        }
        return list;
    }

    static List<Object> listed(Object entry, String getter, String name) throws ReflectiveOperationException {
        List<Object> result = new ArrayList<>();
        List<Object> items = ReflectionUtil.cast(AdapterReflect.call(entry, getter));
        if (items != null) {
            for (Object item : items) {
                if (item != null) { result.add(item); }
            }
        }
        result.add(name);
        return result;
    }

    static String entityName(Class<?> type) {
        for (EntityEntry entry : ForgeRegistries.ENTITIES.getValuesCollection()) {
            if (entry.getEntityClass() == type && entry.getRegistryName() != null) { return entry.getRegistryName().toString(); }
        }
        return type.getName();
    }
}
