package mctmods.resourcedatapackloader.core.integration.factorytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class FactoryTechArrayRecipes extends ListTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "outputs", "bad"));
    private final String field;

    FactoryTechArrayRecipes(String field) { this.field = field; }

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(FactoryTechNativeAdapter.RECIPES), field))); }

    @Nullable private static ItemStack[] stacks(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "outputs");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "outputs must be a list of one or more items"); }
        ItemStack[] found = new ItemStack[texts.size()];
        for (int i = 0; i < found.length; i++) {
            ItemStack stack = AdapterJson.itemText(texts.get(i), where);
            if (stack == null) { return null; }
            found[i] = stack;
        }
        return found;
    }

    @Nullable static Boolean bad(JsonObject entry, String where) {
        JsonElement value = entry.get("bad");
        if (value == null) { return Boolean.FALSE; }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isBoolean()) { return AdapterJson.fail(where, "bad must be true or false"); }
        return value.getAsBoolean();
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "input"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return new ArrayList<>(Arrays.asList((ItemStack[]) Objects.requireNonNull(AdapterReflect.call(entry, "output")))); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        List<ItemStack> inputs = text == null ? AdapterJson.fail(where, "input must be an item or an #ore name") : BridgeExpand.stacks(text, where);
        ItemStack[] outputs = stacks(entry, where);
        Boolean bad = bad(entry, where);
        if (inputs == null || outputs == null || bad == null) { return; }
        for (ItemStack input : inputs) { live().add(AdapterReflect.create(AdapterReflect.type(FactoryTechNativeAdapter.RECIPE), input, outputs.clone(), bad)); }
    }
}
