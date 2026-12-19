package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class RootsFlowerGeneration extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.FlowerRecipe";
    private static final int MOST_SOILS = 64;

    RootsFlowerGeneration() { super("flowerRecipes", "flower_generation", "name", "flower", "allowedSoils"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = RootsNames.listed(entry, "getAllowedSoils", nameOf(entry));
        IBlockState flower = (IBlockState) AdapterReflect.call(entry, "getFlower");
        if (flower != null && flower.getBlock().getRegistryName() != null) { list.add(flower.getBlock().getRegistryName().toString()); }
        return list;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getStack"); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        IBlockState flower = RootsNames.state(entry, "flower", where);
        List<Ingredient> soils = RootsNames.ingredients(entry, "allowedSoils", 0, MOST_SOILS, where);
        if (flower == null || soils == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), name, flower, soils);
    }
}
