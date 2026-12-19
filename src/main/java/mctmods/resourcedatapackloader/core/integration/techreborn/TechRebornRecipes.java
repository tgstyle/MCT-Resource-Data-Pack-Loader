package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

final class TechRebornRecipes extends TechRebornHandlerTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "time", "perTick"));
    private final int leastInputs;
    private final int mostInputs;
    private final int mostOutputs;

    TechRebornRecipes(String field, int leastInputs, int mostInputs, int mostOutputs) {
        super(TechRebornNativeAdapter.RECIPES, field, "getRecipes", "removeRecipe");
        this.leastInputs = leastInputs;
        this.mostInputs = mostInputs;
        this.mostOutputs = mostOutputs;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return sources(entry); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>(Arrays.asList(ReflectionUtil.<ItemStack[]>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getItemOutputs")))));
        found.addAll(Arrays.asList(ReflectionUtil.<FluidStack[]>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getFluidOutputs")))));
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<Object> inputs = inputs(entry, where);
        List<ItemStack> outputs = outputs(entry, where);
        Integer time = AdapterJson.whole(entry, "time", where, 1, Integer.MAX_VALUE);
        Integer perTick = AdapterJson.whole(entry, "perTick", where, 1, Integer.MAX_VALUE);
        if (inputs == null || outputs == null || time == null || perTick == null) { return; }
        Object recipe = AdapterReflect.call(handler(), "createRecipe");
        AdapterReflect.call(recipe, "withInput", inputs);
        for (ItemStack output : outputs) { AdapterReflect.call(recipe, "withOutput", output); }
        AdapterReflect.call(recipe, "withEnergyCostPerTick", perTick);
        AdapterReflect.call(recipe, "withOperationDuration", time);
        AdapterReflect.call(recipe, "register");
    }

    @Nullable private List<Object> inputs(JsonObject entry, String where) throws ReflectiveOperationException {
        List<String> texts = Json.strings(entry, "input");
        if (texts.size() < leastInputs || texts.size() > mostInputs) { return AdapterJson.fail(where, "input must list " + leastInputs + " to " + mostInputs + " entries"); }
        List<Object> found = new ArrayList<>();
        for (String text : texts) {
            Object ingredient = TechRebornJson.input(text, where);
            if (ingredient == null) { return null; }
            found.add(ingredient);
        }
        return found;
    }

    @Nullable private List<ItemStack> outputs(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "output");
        if (texts.isEmpty() || texts.size() > mostOutputs) { return AdapterJson.fail(where, "output must list 1 to " + mostOutputs + " items"); }
        List<ItemStack> found = new ArrayList<>();
        for (String text : texts) {
            ItemStack stack = AdapterJson.itemText(text, where);
            if (stack == null) { return null; }
            found.add(stack);
        }
        return found;
    }
}
