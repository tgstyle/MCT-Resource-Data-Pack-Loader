package mctmods.resourcedatapackloader.core.integration.armorplus;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.TableCells;
import mctmods.resourcedatapackloader.core.util.bridge.TableKind;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class ArmorPlusBench implements TableKind {
    private static final String MANAGER = "com.sofodev.armorplus.api.crafting.base.BaseCraftingManager";
    private static final String SHAPED = "com.sofodev.armorplus.api.crafting.base.BaseShapedOreRecipe";
    private static final String SHAPELESS = "com.sofodev.armorplus.api.crafting.base.BaseShapelessOreRecipe";
    private static final String RECIPE = "com.sofodev.armorplus.api.crafting.IRecipe";
    private static final String OWN = "com.sofodev.armorplus.";
    private final String field;

    ArmorPlusBench(String field) { this.field = field; }

    private static Class<?> own(Object recipe) {
        Class<?> type = recipe.getClass();
        while (type != null && !type.getName().startsWith(OWN)) { type = type.getSuperclass(); }
        return type == null ? recipe.getClass() : type;
    }

    private Object manager() throws ReflectiveOperationException {
        Object value = AdapterReflect.field(AdapterReflect.type(MANAGER), field);
        if (value == null) { throw new IllegalStateException("the ArmorPlus " + field + " is not built yet"); }
        return value;
    }

    @Override public int size() throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(MANAGER), "xy").getInt(manager()); }

    @Override public boolean tiered() { return false; }

    @Override public List<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(MANAGER), "recipes").get(manager())); }

    @Override public int remove(Object recipe) throws ReflectiveOperationException { return TableLists.remove(recipes(), recipe); }

    @Override public void restore(Object recipe, int index) throws ReflectiveOperationException { TableLists.restore(recipes(), recipe, index); }

    @Override public void put(Object recipe) throws ReflectiveOperationException { recipes().add(recipe); }

    @Override public Object build(TableRecipe recipe) throws ReflectiveOperationException {
        List<Object> parts = new ArrayList<>();
        if (!recipe.shaped) {
            for (Object cell : recipe.cells) { parts.add(TableCells.legacy(cell)); }
            return AdapterReflect.create(AdapterReflect.type(SHAPELESS), recipe.output.copy(), parts.toArray());
        }
        List<Object> pairs = new ArrayList<>();
        for (int row = 0; row < recipe.height; row++) {
            StringBuilder line = new StringBuilder();
            for (int column = 0; column < recipe.width; column++) {
                int slot = row * recipe.width + column;
                Object cell = recipe.cells.get(slot);
                char symbol = cell == null ? ' ' : (char) ('A' + slot);
                line.append(symbol);
                if (cell != null) {
                    pairs.add(symbol);
                    pairs.add(TableCells.legacy(cell));
                }
            }
            parts.add(line.toString());
        }
        parts.addAll(pairs);
        return AdapterReflect.create(AdapterReflect.type(SHAPED), size(), recipe.output.copy(), parts.toArray());
    }

    @Override public ItemStack output(Object recipe) throws ReflectiveOperationException { return (ItemStack) AdapterReflect.invoke(recipe, AdapterReflect.type(RECIPE), "getRecipeOutput"); }

    @Override public List<Object> inputs(Object recipe) throws ReflectiveOperationException {
        try { return Collections.singletonList(AdapterReflect.invoke(recipe, own(recipe), "getInput")); }
        catch (NoSuchMethodException ex) { return Collections.emptyList(); }
    }
}
