package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class RootsTransmutation extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.TransmutationRecipe";

    RootsTransmutation() { super("transmutationRecipes", "transmutation", "name", "start", "state", "output", "condition"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object predicate = Objects.requireNonNull(AdapterReflect.call(entry, "getStartPredicate"));
        List<Object> items = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(predicate, "matchingItems")));
        List<Object> list = new ArrayList<>();
        list.add(nameOf(entry));
        list.addAll(items);
        return list;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        ItemStack stack = (ItemStack) Objects.requireNonNull(AdapterReflect.call(entry, "getStack"));
        if (!stack.isEmpty()) { return Collections.singletonList(stack); }
        Optional<IBlockState> state = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(entry, "getState")));
        return state.<List<Object>>map(found -> Collections.singletonList(new ItemStack(found.getBlock(), 1, found.getBlock().getMetaFromState(found)))).orElse(Collections.emptyList());
    }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        if (entry.has("state") == entry.has("output")) { return AdapterJson.fail(where, "exactly one of state and output is required"); }
        Object start = RootsPredicates.state(entry.get("start"), "start", where);
        Object condition = entry.has("condition") ? RootsPredicates.condition(entry.get("condition"), where) : null;
        if (start == null || entry.has("condition") && condition == null) { return null; }
        Object recipe = AdapterReflect.create(AdapterReflect.type(RECIPE), start);
        AdapterReflect.call(recipe, "setRegistryName", name);
        if (condition != null) { AdapterReflect.call(recipe, "condition", condition); }
        if (entry.has("state")) {
            IBlockState result = RootsNames.state(entry, "state", where);
            if (result == null) { return null; }
            AdapterReflect.call(recipe, "state", result);
            return recipe;
        }
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (output == null) { return null; }
        AdapterReflect.call(recipe, "item", output.copy());
        return recipe;
    }
}
