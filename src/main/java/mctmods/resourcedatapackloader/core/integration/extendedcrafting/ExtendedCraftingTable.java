package mctmods.resourcedatapackloader.core.integration.extendedcrafting;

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

final class ExtendedCraftingTable implements TableKind {
    private static final String SHAPED = "com.blakebr0.extendedcrafting.crafting.table.TableRecipeShaped";
    private static final String SHAPELESS = "com.blakebr0.extendedcrafting.crafting.table.TableRecipeShapeless";
    private static final String TIME = "enderCrafterRecipeTimeRequired";

    private final String manager;
    private final int size;
    private final boolean tiered;
    private final boolean timed;
    private final int buildTier;

    ExtendedCraftingTable(String manager, int size, boolean tiered, boolean timed, int buildTier) {
        this.manager = manager;
        this.size = size;
        this.tiered = tiered;
        this.timed = timed;
        this.buildTier = buildTier;
    }

    @Override public int size() { return size; }

    @Override public boolean tiered() { return tiered; }

    @Override public boolean timed() { return timed; }

    @Override public boolean defaultMirrored() { return false; }

    @Override public List<Object> recipes() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(manager);
        Object instance = AdapterReflect.field(type, "INSTANCE");
        return ReflectionUtil.cast(AdapterReflect.access(type, "recipes").get(instance));
    }

    @Override public int remove(Object recipe) throws ReflectiveOperationException { return TableLists.remove(recipes(), recipe); }

    @Override public void restore(Object recipe, int index) throws ReflectiveOperationException { TableLists.restore(recipes(), recipe, index); }

    @Override public void put(Object recipe) throws ReflectiveOperationException { recipes().add(recipe); }

    @Override public Object build(TableRecipe recipe) throws ReflectiveOperationException {
        int tier = tiered ? recipe.tier : buildTier;
        if (!recipe.shaped) {
            Class<?> loose = AdapterReflect.type(SHAPELESS);
            Object made = AdapterReflect.create(loose, tier, recipe.output.copy(), TableCells.ingredients(recipe.cells).toArray());
            return withTime(loose, made, recipe);
        }
        Class<?> type = AdapterReflect.type(SHAPED);
        Object built = AdapterReflect.create(type, tier, recipe.output.copy(), recipe.width, recipe.height, TableCells.ingredients(recipe.cells));
        AdapterReflect.access(type, "mirrored").setBoolean(built, recipe.mirrored);
        return withTime(type, built, recipe);
    }

    private Object withTime(Class<?> type, Object built, TableRecipe recipe) throws ReflectiveOperationException {
        if (timed && recipe.time > 0) { AdapterReflect.access(type, TIME).setInt(built, recipe.time); }
        return built;
    }

    @Override public ItemStack output(Object recipe) { return ((IRecipe) recipe).getRecipeOutput(); }

    @Override public List<Object> inputs(Object recipe) { return new ArrayList<>(((IRecipe) recipe).getIngredients()); }
}
