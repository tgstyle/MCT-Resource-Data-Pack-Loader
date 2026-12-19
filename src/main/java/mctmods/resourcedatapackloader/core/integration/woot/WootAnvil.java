package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class WootAnvil implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "base", "output", "preserveBase"));
    private static final String MANAGER = "ipsis.woot.crafting.AnvilManager";

    private static Object manager() throws ReflectiveOperationException { return WootNames.woot("anvilManager"); }

    private static List<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(manager(), "getRecipes")); }

    private static void rebuild() throws ReflectiveOperationException {
        List<ItemStack> bases = ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(MANAGER), "validBaseItems").get(manager()));
        bases.clear();
        for (Object recipe : recipes()) {
            ItemStack base = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(recipe, "getBaseItem")));
            if (bases.stream().noneMatch(base::isItemEqual)) { bases.add(base); }
        }
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        return Collections.singletonList(AdapterReflect.call(entry, "getBaseItem"));
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.call(entry, "getCopyOutput")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = recipes().indexOf(entry);
        if (index < 0) { return -1; }
        recipes().remove(index);
        rebuild();
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        TableLists.restore(recipes(), entry, index);
        rebuild();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        ItemStack base = AdapterJson.item(entry, "base", where);
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.isEmpty()) {
            AdapterJson.fail(where, "inputs must be a list of one or more items");
            return;
        }
        if (output == null || base == null) { return; }
        if (base.getCount() != 1) { AdapterJson.fail(where, "base must have a stack size of 1"); return; }
        List<ItemStack> inputs = new ArrayList<>();
        for (String text : texts) {
            ItemStack stack = WootNames.firstStack(text, where);
            if (stack == null) { return; }
            inputs.add(stack);
        }
        AdapterReflect.call(manager(), "addRecipe", output, base, Json.getBoolean(entry, "preserveBase", false), (Object) inputs.toArray());
    }
}
