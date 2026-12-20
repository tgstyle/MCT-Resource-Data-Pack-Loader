package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class RootsRunicShearBlock extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.RunicShearRecipe";

    RootsRunicShearBlock() { super("runicShearRecipes", "runic_shear_block", "name", "state", "replacement", "output", "display"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        list.add(nameOf(entry));
        list.add(AdapterReflect.call(entry, "getOptionalDisplayItem"));
        Object predicate = AdapterReflect.access(AdapterReflect.type(RECIPE), "state").get(entry);
        if (predicate != null) { list.addAll(matching(predicate)); }
        return list;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getDrop"); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        if (!entry.has("display") && RootsPredicates.dynamic(entry.get("state"))) { return AdapterJson.fail(where, "display is required when state holds a predicate"); }
        Object predicate = RootsPredicates.state(entry.get("state"), "state", where);
        IBlockState replacement = RootsNames.state(entry, "replacement", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (predicate == null || replacement == null || output == null) { return null; }
        ItemStack display = entry.has("display") ? AdapterJson.item(entry, "display", where) : displayOf(predicate, where);
        if (display == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), name, predicate, replacement, output.copy(), display.copy());
    }

    @Nullable private static ItemStack displayOf(Object predicate, String where) throws ReflectiveOperationException {
        List<Object> items = matching(predicate);
        if (items.isEmpty()) { return AdapterJson.fail(where, "state has no item to display, give display"); }
        return (ItemStack) items.get(0);
    }

    private static List<Object> matching(Object predicate) throws ReflectiveOperationException {
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(predicate, "matchingItems")));
    }
}
