package mctmods.resourcedatapackloader.core.integration.mysticalagriculture;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public abstract class StackListTarget extends ListTarget {
    protected abstract Object registry() throws ReflectiveOperationException;

    @Override protected final List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(registry())); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return new ArrayList<>(AdapterReflect.single(entry, "getInput")); }

    @Override public final List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Nullable public static ItemStack[] matching(JsonObject entry, String where) {
        String text = Json.text(entry.get("input"));
        if (text == null) { return AdapterJson.fail(where, "input must be an item or an #ore name"); }
        Ingredient ingredient = AdapterIngredients.ingredient(text, where);
        if (ingredient == null) { return null; }
        ItemStack[] stacks = ingredient.getMatchingStacks();
        return stacks.length == 0 ? AdapterJson.fail(where, "input " + text + " matches no item") : stacks;
    }

}
