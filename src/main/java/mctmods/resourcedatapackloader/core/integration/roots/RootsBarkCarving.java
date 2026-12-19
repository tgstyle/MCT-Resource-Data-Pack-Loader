package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class RootsBarkCarving extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.BarkRecipe";

    RootsBarkCarving() { super("barkRecipes", "bark_carving", "name", "input", "output"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        list.add(nameOf(entry));
        Object block = AdapterReflect.call(entry, "getBlockStack");
        if (block != null) { list.add(block); }
        return list;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        Object item = AdapterReflect.call(entry, "getItem");
        if (item != null) { list.add(item); }
        return list;
    }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        ItemStack block = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (block == null || output == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), name, output.copy(), block.copy());
    }
}
