package mctmods.resourcedatapackloader.core.integration.avaritia;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.TableCells;
import mctmods.resourcedatapackloader.core.util.bridge.TableKind;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.CraftingHelper.ShapedPrimer;
import net.minecraftforge.registries.IForgeRegistryEntry;

final class AvaritiaExtremeTable implements TableKind {
    private static final String MANAGER = "morph.avaritia.recipe.AvaritiaRecipeManager";
    private static final String SHAPED = "morph.avaritia.recipe.extreme.ExtremeShapedRecipe";
    private static final String SHAPELESS = "morph.avaritia.recipe.extreme.ExtremeShapelessRecipe";
    private static final String RECIPE = "morph.avaritia.recipe.extreme.IExtremeRecipe";
    private static final String DOMAIN = "rdpl";
    private static final String NAME = "extreme_";

    private static Map<ResourceLocation, Object> map() throws ReflectiveOperationException {
        Object value = AdapterReflect.field(AdapterReflect.type(MANAGER), "EXTREME_RECIPES");
        if (value == null) { throw new IllegalStateException("the Avaritia extreme store is not built yet"); }
        return ReflectionUtil.cast(value);
    }

    @Override public int size() { return 9; }

    @Override public boolean tiered() { return false; }

    @Override public boolean defaultMirrored() { return false; }

    @Override public List<Object> recipes() throws ReflectiveOperationException { return new ArrayList<>(map().values()); }

    @Override public int remove(Object recipe) throws ReflectiveOperationException { return map().values().removeIf(each -> each == recipe) ? 0 : -1; }

    @Override public void restore(Object recipe, int index) throws ReflectiveOperationException {
        ResourceLocation name = ((IForgeRegistryEntry<?>) recipe).getRegistryName();
        if (name == null) { throw new IllegalStateException("an Avaritia recipe without a registry name cannot be put back"); }
        map().put(name, recipe);
    }

    @Override public void put(Object recipe) throws ReflectiveOperationException {
        Map<ResourceLocation, Object> map = map();
        int number = map.size();
        ResourceLocation name = new ResourceLocation(DOMAIN, NAME + number);
        while (map.containsKey(name)) { name = new ResourceLocation(DOMAIN, NAME + ++number); }
        AdapterReflect.access(IForgeRegistryEntry.Impl.class, "registryName").set(recipe, name);
        map.put(name, recipe);
    }

    @Override public Object build(TableRecipe recipe) throws ReflectiveOperationException {
        if (!recipe.shaped) { return AdapterReflect.create(AdapterReflect.type(SHAPELESS), TableCells.ingredients(recipe.cells), recipe.output.copy()); }
        ShapedPrimer primer = new ShapedPrimer();
        primer.width = recipe.width;
        primer.height = recipe.height;
        primer.mirrored = recipe.mirrored;
        primer.input = TableCells.ingredients(recipe.cells);
        return AdapterReflect.create(AdapterReflect.type(SHAPED), recipe.output.copy(), primer);
    }

    @Override public ItemStack output(Object recipe) throws ReflectiveOperationException { return AdapterReflect.recipeOutput(recipe, RECIPE); }

    @Override public List<Object> inputs(Object recipe) throws ReflectiveOperationException { return new ArrayList<>((Collection<?>) AdapterReflect.invoke(recipe, AdapterReflect.type(RECIPE), "getIngredients")); }
}
