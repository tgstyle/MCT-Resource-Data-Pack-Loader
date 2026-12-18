package mctmods.resourcedatapackloader.core.integration.quarryplus;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class QuarryPlusWorkbench implements AdapterTarget {
    private static final String RECIPE = "com.yogpc.qp.recipe.WorkbenchRecipe";
    private static final String MODULE = "com.yogpc.qp.recipe.WorkbenchRecipe$";
    private static final String STORE = "com$yogpc$qp$recipe$WorkbenchRecipe$$recipes";
    private static final String COUNTED = "com.yogpc.qp.utils.IngredientWithCount";
    private static final String MAP_LIKE = "scala.collection.MapLike";
    private static final String MUTABLE_MAP_LIKE = "scala.collection.mutable.MapLike";
    private static final String ITERATOR = "scala.collection.Iterator";
    private static final String DOMAIN = "rdpl";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "output", "energy", "inputs"));

    private static Object store() throws ReflectiveOperationException {
        Class<?> module = AdapterReflect.type(MODULE);
        Object instance = AdapterReflect.field(module, "MODULE$");
        if (instance == null) { throw new IllegalStateException("the QuarryPlus workbench store is not built yet"); }
        return Objects.requireNonNull(AdapterReflect.access(module, STORE).get(instance));
    }

    private static int size() throws ReflectiveOperationException { return ((Number) Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(RECIPE), "recipeSize"))).intValue(); }

    private static String head(String text) {
        int star = text.startsWith("#") ? text.indexOf('*') : -1;
        return star < 0 ? text : text.substring(0, star);
    }

    @Nullable private static Integer count(String text, String where) {
        if (!text.startsWith("#")) {
            ItemStack stack = AdapterJson.itemText(text, where);
            return stack == null ? null : stack.getCount();
        }
        int star = text.indexOf('*');
        if (star < 0) { return 1; }
        try {
            int number = Integer.parseInt(text.substring(star + 1).trim());
            if (number < 1) { return AdapterJson.fail(where, "input " + text + " needs a count of 1 or more"); }
            return number;
        }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, "input " + text + " has a count that is not a number"); }
    }

    @Nullable private static Object slot(String text, String where) throws ReflectiveOperationException {
        String trimmed = text.trim();
        Ingredient ingredient = AdapterIngredients.ingredient(head(trimmed), where);
        Integer count = ingredient == null ? null : count(trimmed, where);
        if (ingredient == null || count == null) { return null; }
        return Collections.singletonList(AdapterReflect.create(AdapterReflect.type(COUNTED), ingredient, count));
    }

    @Nullable private static List<Object> slots(JsonObject entry, String where) throws ReflectiveOperationException {
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "inputs must be a list of one or more items or #ore names"); }
        List<Object> found = new ArrayList<>();
        for (String text : texts) {
            Object slot = slot(text, where);
            if (slot == null) { return null; }
            found.add(slot);
        }
        return found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Object iterator = AdapterReflect.invoke(store(), AdapterReflect.type(MAP_LIKE), "valuesIterator");
        Class<?> type = AdapterReflect.type(ITERATOR);
        List<Object> found = new ArrayList<>();
        while (Boolean.TRUE.equals(AdapterReflect.invoke(iterator, type, "hasNext"))) { found.add(AdapterReflect.invoke(iterator, type, "next")); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<List<Object>> slots = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(entry, "inputsJ")));
        List<Object> found = new ArrayList<>();
        for (List<Object> slot : slots) {
            for (Object counted : slot) { found.add(AdapterReflect.call(counted, "ingredient")); }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.invoke(entry, AdapterReflect.type(RECIPE), "getOutput")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int before = size();
        AdapterReflect.invoke(null, AdapterReflect.type(RECIPE), "removeRecipe", AdapterReflect.call(entry, "location"));
        return size() < before ? 0 : -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { AdapterReflect.invoke(store(), AdapterReflect.type(MUTABLE_MAP_LIKE), "put", AdapterReflect.call(entry, "location"), entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("name"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        Float energy = entry.has("energy") ? Json.number(where, "energy", entry.get("energy"), false) : null;
        if (name == null || name.trim().isEmpty()) {
            AdapterJson.fail(where, "name must be a resource name");
            return;
        }
        if (energy == null || energy == 0.0F) {
            AdapterJson.fail(where, "energy must be a number above 0");
            return;
        }
        List<Object> slots = slots(entry, where);
        if (output == null || slots == null) { return; }
        String trimmed = name.trim();
        ResourceLocation location = trimmed.indexOf(':') >= 0 ? new ResourceLocation(trimmed) : new ResourceLocation(DOMAIN, trimmed);
        Method method = AdapterReflect.type(RECIPE).getMethod("addIngredientRecipe", ResourceLocation.class, ItemStack.class, double.class, List.class, boolean.class);
        method.invoke(null, location, output.copy(), energy.doubleValue(), slots, true);
    }
}
