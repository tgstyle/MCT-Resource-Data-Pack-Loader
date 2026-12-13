package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class AstralAltar implements AdapterTarget {
    static final String REGISTRY = "hellfirepvp.astralsorcery.common.crafting.altar.AltarRecipeRegistry";
    static final String LEVEL = "hellfirepvp.astralsorcery.common.tile.TileAltar$AltarLevel";
    static final String SLOT = "hellfirepvp.astralsorcery.common.crafting.helper.ShapedRecipeSlot";
    static final String ATTUNEMENT = "hellfirepvp.astralsorcery.common.crafting.altar.recipes.AttunementRecipe";
    static final String CONSTELLATION = "hellfirepvp.astralsorcery.common.crafting.altar.recipes.ConstellationRecipe";
    static final String TRAIT = "hellfirepvp.astralsorcery.common.crafting.altar.recipes.TraitRecipe";

    private static Map<Object, List<Object>> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(REGISTRY), "recipes")); }

    static Object[] levels() throws ReflectiveOperationException { return AdapterReflect.type(LEVEL).getEnumConstants(); }

    private static List<Object> listOf(Object recipe) throws ReflectiveOperationException { return Objects.requireNonNull(recipes().get(AdapterReflect.call(recipe, "getNeededLevel"))); }

    private static void compile() throws ReflectiveOperationException { AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "compileRecipes"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> all = new ArrayList<>();
        Map<Object, List<Object>> map = recipes();
        for (Object level : levels()) {
            List<Object> held = map.get(level);
            if (held != null) { all.addAll(held); }
        }
        return all;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> handles = new ArrayList<>();
        Object nativeRecipe = AdapterReflect.call(entry, "getNativeRecipe");
        for (Object slot : AdapterReflect.type(SLOT).getEnumConstants()) { handles.add(AdapterReflect.call(nativeRecipe, "getExpectedStackHandle", slot)); }
        extraHandles(entry, handles);
        List<Object> items = new ArrayList<>();
        for (Object handle : handles) {
            if (handle == null) { continue; }
            List<ItemStack> applicable = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(handle, "getApplicableItems")));
            items.addAll(applicable);
        }
        return items;
    }

    private static void extraHandles(Object recipe, List<Object> handles) throws ReflectiveOperationException {
        if (AdapterReflect.type(ATTUNEMENT).isInstance(recipe)) { slotHandles(recipe, ATTUNEMENT, "getAttItemHandle", handles); }
        if (AdapterReflect.type(CONSTELLATION).isInstance(recipe)) { slotHandles(recipe, CONSTELLATION, "getCstItemHandle", handles); }
        if (AdapterReflect.type(TRAIT).isInstance(recipe)) {
            slotHandles(recipe, TRAIT, "getInnerTraitItemHandle", handles);
            List<Object> outer = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(recipe, "getTraitItemHandles")));
            handles.addAll(outer);
        }
    }

    private static void slotHandles(Object recipe, String owner, String getter, List<Object> handles) throws ReflectiveOperationException {
        for (Object slot : AstralAltarBuilder.slots(owner).getEnumConstants()) { handles.add(AdapterReflect.call(recipe, getter, slot)); }
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.call(entry, "getOutputForMatching")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> held = listOf(entry);
        int index = held.indexOf(entry);
        if (index < 0) { return -1; }
        held.remove(index);
        compile();
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> held = listOf(entry);
        held.add(Math.min(index, held.size()), entry);
        compile();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Object made = AstralAltarBuilder.build(entry, where, entries());
        if (made != null) { compile(); }
    }
}
