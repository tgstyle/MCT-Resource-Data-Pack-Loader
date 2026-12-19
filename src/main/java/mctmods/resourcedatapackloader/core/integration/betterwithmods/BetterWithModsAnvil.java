package mctmods.resourcedatapackloader.core.integration.betterwithmods;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.TableCells;
import mctmods.resourcedatapackloader.core.util.bridge.TableKind;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.common.crafting.CraftingHelper.ShapedPrimer;

final class BetterWithModsAnvil implements TableKind {
    private static final String MANAGER = "betterwithmods.common.registry.anvil.AnvilCraftingManager";
    private static final String SHAPED = "betterwithmods.common.registry.anvil.ShapedAnvilRecipe";
    private static final String SHAPELESS = "betterwithmods.common.registry.anvil.ShapelessAnvilRecipe";

    private static void forget() throws ReflectiveOperationException { AdapterReflect.access(AdapterReflect.type(MANAGER), "recipe").set(null, null); }

    @Override public int size() { return 4; }

    @Override public boolean tiered() { return false; }

    @Override public boolean defaultMirrored() { return false; }

    @Override public List<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(MANAGER), "ANVIL_CRAFTING")); }

    @Override public int remove(Object recipe) throws ReflectiveOperationException {
        int index = TableLists.remove(recipes(), recipe);
        forget();
        return index;
    }

    @Override public void restore(Object recipe, int index) throws ReflectiveOperationException {
        TableLists.restore(recipes(), recipe, index);
        forget();
    }

    @Override public void put(Object recipe) throws ReflectiveOperationException {
        recipes().add(recipe);
        forget();
    }

    @Override public Object build(TableRecipe recipe) throws ReflectiveOperationException {
        if (!recipe.shaped) { return AdapterReflect.create(AdapterReflect.type(SHAPELESS), null, TableCells.ingredients(recipe.cells), recipe.output.copy()); }
        ShapedPrimer primer = new ShapedPrimer();
        primer.width = recipe.width;
        primer.height = recipe.height;
        primer.mirrored = recipe.mirrored;
        primer.input = TableCells.ingredients(recipe.cells);
        return AdapterReflect.create(AdapterReflect.type(SHAPED), null, recipe.output.copy(), primer);
    }

    @Override public ItemStack output(Object recipe) { return ((IRecipe) recipe).getRecipeOutput(); }

    @Override public List<Object> inputs(Object recipe) { return new ArrayList<>(((IRecipe) recipe).getIngredients()); }
}
