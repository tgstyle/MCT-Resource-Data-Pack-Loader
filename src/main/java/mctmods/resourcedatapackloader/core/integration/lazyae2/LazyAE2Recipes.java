package mctmods.resourcedatapackloader.core.integration.lazyae2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class LazyAE2Recipes implements AdapterTarget {
    private static final String PACKAGE = "io.github.phantamanta44.threng.recipe.";
    private static final String LIBNINE = "io.github.phantamanta44.libnine.LibNine";
    private final LazyAE2Machine machine;

    LazyAE2Recipes(LazyAE2Machine machine) { this.machine = machine; }

    private Object recipeList() throws ReflectiveOperationException {
        Object proxy = Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(LIBNINE), "PROXY"));
        Object manager = Objects.requireNonNull(AdapterReflect.call(proxy, "getRecipeManager"));
        return Objects.requireNonNull(AdapterReflect.call(manager, "getRecipeList", AdapterReflect.type(PACKAGE + machine.recipe)));
    }

    private Collection<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(recipeList(), "recipes"))); }

    @Nullable private static Object matcher(JsonObject entry, String member, String where) throws ReflectiveOperationException {
        String text = Json.text(entry.get(member));
        if (text == null) { return AdapterJson.fail(where, member + " must be an item or #oredict name"); }
        Ingredient ingredient = AdapterIngredients.ingredient(text, where);
        return ingredient == null ? null : LazyAE2Matchers.of(ingredient);
    }

    @Nullable private static Object optionalMatcher(JsonObject entry, String member, String where) throws ReflectiveOperationException { return entry.has(member) ? matcher(entry, member, where) : LazyAE2Matchers.empty(); }

    @Nullable private static List<Object> matchers(JsonObject entry, String where) throws ReflectiveOperationException {
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.isEmpty() || texts.size() > 3) { return AdapterJson.fail(where, "inputs must be a list of one to three items or #oredict names"); }
        List<Object> found = new ArrayList<>();
        for (String text : texts) {
            Ingredient ingredient = AdapterIngredients.ingredient(text, where);
            if (ingredient == null) { return null; }
            found.add(LazyAE2Matchers.of(ingredient));
        }
        return found;
    }

    @Nullable private Object recipe(JsonObject entry, String where, ItemStack output) throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(PACKAGE + machine.recipe);
        switch (machine) {
            case AGGREGATOR: {
                List<Object> inputs = matchers(entry, where);
                return inputs == null ? null : AdapterReflect.create(type, inputs, output);
            }
            case ENERGIZER: {
                Object input = matcher(entry, "input", where);
                Integer energy = AdapterJson.whole(entry, "energy", where, 1, Integer.MAX_VALUE);
                return input == null || energy == null ? null : AdapterReflect.create(type, input, energy, output);
            }
            case ETCHER: {
                Object middle = matcher(entry, "input", where);
                Object top = optionalMatcher(entry, "top", where);
                Object bottom = optionalMatcher(entry, "bottom", where);
                return middle == null || top == null || bottom == null ? null : AdapterReflect.create(type, top, bottom, middle, output);
            }
            default: {
                Object input = matcher(entry, "input", where);
                return input == null ? null : AdapterReflect.create(type, input, output);
            }
        }
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object input = Objects.requireNonNull(AdapterReflect.call(entry, "input"));
        List<Object> found = new ArrayList<>();
        if (machine == LazyAE2Machine.AGGREGATOR || machine == LazyAE2Machine.ETCHER) {
            Collection<Object> matchers = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(input, "getInputs")));
            for (Object each : matchers) { LazyAE2Matchers.visuals(each, found); }
            return found;
        }
        LazyAE2Matchers.visuals(Objects.requireNonNull(AdapterReflect.call(input, "getMatcher")), found);
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object output = Objects.requireNonNull(AdapterReflect.call(entry, "getOutput"));
        return AdapterReflect.single(output, "getOutput");
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return recipes().remove(entry) ? 0 : -1; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { AdapterReflect.call(recipeList(), "add", entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, machine.keys);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (output == null) { return; }
        Object recipe = recipe(entry, where, output.copy());
        if (recipe != null) { AdapterReflect.call(recipeList(), "add", recipe); }
    }
}
