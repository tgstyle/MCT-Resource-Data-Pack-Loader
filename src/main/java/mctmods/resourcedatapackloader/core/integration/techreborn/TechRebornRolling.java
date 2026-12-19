package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.TableCells;
import mctmods.resourcedatapackloader.core.util.bridge.TableKind;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.CraftingHelper.ShapedPrimer;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;

final class TechRebornRolling implements TableKind {
    private static final String ROLLING = "techreborn.api.RollingMachineRecipe";
    private static final String DOMAIN = "rdpl";
    private static final String NAME = "rolling_";
    private static final Map<Object, ResourceLocation> REMOVED = new IdentityHashMap<>();

    private static Map<ResourceLocation, IRecipe> map() throws ReflectiveOperationException {
        Object instance = Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(ROLLING), "instance"));
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(instance, "getRecipeList")));
    }

    @Override public int size() { return 3; }

    @Override public boolean tiered() { return false; }

    @Override public boolean defaultMirrored() { return false; }

    @Override public List<Object> recipes() throws ReflectiveOperationException { return new ArrayList<>(map().values()); }

    @Override public int remove(Object recipe) throws ReflectiveOperationException {
        for (Map.Entry<ResourceLocation, IRecipe> each : map().entrySet()) {
            if (each.getValue() != recipe) { continue; }
            REMOVED.put(recipe, each.getKey());
            map().remove(each.getKey());
            return 0;
        }
        return -1;
    }

    @Override public void restore(Object recipe, int index) throws ReflectiveOperationException {
        ResourceLocation name = REMOVED.remove(recipe);
        if (name == null) {
            put(recipe);
            return;
        }
        map().put(name, (IRecipe) recipe);
    }

    @Override public void put(Object recipe) throws ReflectiveOperationException {
        Map<ResourceLocation, IRecipe> map = map();
        int number = map.size();
        ResourceLocation name = new ResourceLocation(DOMAIN, NAME + number);
        while (map.containsKey(name)) { name = new ResourceLocation(DOMAIN, NAME + ++number); }
        map.put(name, (IRecipe) recipe);
    }

    @Override public Object build(TableRecipe recipe) {
        if (!recipe.shaped) { return new ShapelessOreRecipe(null, TableCells.ingredients(recipe.cells), recipe.output.copy()); }
        ShapedPrimer primer = new ShapedPrimer();
        primer.width = recipe.width;
        primer.height = recipe.height;
        primer.mirrored = recipe.mirrored;
        primer.input = TableCells.ingredients(recipe.cells);
        return new ShapedOreRecipe(null, recipe.output.copy(), primer);
    }

    @Override public ItemStack output(Object recipe) { return ((IRecipe) recipe).getRecipeOutput(); }

    @Override public List<Object> inputs(Object recipe) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>(((IRecipe) recipe).getIngredients());
        for (Map.Entry<ResourceLocation, IRecipe> each : map().entrySet()) {
            if (each.getValue() != recipe) { continue; }
            found.add(each.getKey().toString());
            break;
        }
        return found;
    }
}
