package mctmods.resourcedatapackloader.core.integration.randomthings;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class RandomThingsImbuing extends RandomThingsListTarget {
    private static final String RECIPE = "lumien.randomthings.recipes.imbuing.ImbuingRecipe";
    private static final int INGREDIENTS = 3;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("main", "inputs", "output"));

    RandomThingsImbuing() { super("lumien.randomthings.recipes.imbuing.ImbuingRecipeHandler", "imbuingRecipes"); }

    private static Object read(Object entry, String name) throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.access(entry.getClass(), name).get(entry)); }

    private static List<List<ItemStack>> inputs(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.size() != INGREDIENTS || new HashSet<>(texts).size() != INGREDIENTS) { return AdapterJson.fail(where, "inputs must be exactly " + INGREDIENTS + " distinct items or #ore names"); }
        List<List<ItemStack>> found = new ArrayList<>();
        for (String text : texts) {
            List<ItemStack> stacks = RandomThingsStacks.stacks(text, where);
            if (stacks == null) { return null; }
            found.add(stacks);
        }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(read(entry, "toImbue"));
        found.addAll(ReflectionUtil.<List<Object>>cast(read(entry, "ingredients")));
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(read(entry, "result")); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> main = RandomThingsStacks.stacks(entry, "main", where);
        List<List<ItemStack>> inputs = inputs(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (main == null || inputs == null || output == null) { return; }
        List<List<ItemStack>> slots = new ArrayList<>();
        slots.add(main);
        slots.addAll(inputs);
        Class<?> type = AdapterReflect.type(RECIPE);
        for (List<ItemStack> row : RandomThingsStacks.product(slots)) {
            ItemStack[] ingredients = row.subList(1, row.size()).toArray(new ItemStack[0]);
            live().add(AdapterReflect.create(type, row.get(0), output.copy(), ingredients));
        }
    }
}
