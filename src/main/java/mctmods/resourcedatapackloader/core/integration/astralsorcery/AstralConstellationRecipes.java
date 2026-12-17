package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;

final class AstralConstellationRecipes {
    private static final String BUILDER = "hellfirepvp.astralsorcery.common.crafting.helper.ShapedRecipe$Builder";
    private static final String ITEMS = "hellfirepvp.astralsorcery.common.lib.ItemsAS";
    private static final String TABLES = "hellfirepvp.astralsorcery.common.lib.RecipesAS";
    private static final String PAPER = "hellfirepvp.astralsorcery.common.crafting.altar.recipes.ConstellationPaperRecipe";
    private static final String CAPE = "hellfirepvp.astralsorcery.common.crafting.altar.recipes.CapeAttunementRecipe";
    private static final String COMPONENT = "hellfirepvp.astralsorcery.common.item.ItemCraftingComponent$MetaType";
    private static final String ORES = "hellfirepvp.astralsorcery.common.util.OreDictAlias";
    private static final String MINOR = "hellfirepvp.astralsorcery.common.constellation.IMinorConstellation";
    private static final String PAPER_TABLE = "paperCraftingRecipes";
    private static final String CAPE_TABLE = "capeCraftingRecipes";
    private static final List<String> TABLE_NAMES = Collections.unmodifiableList(Arrays.asList(PAPER_TABLE, CAPE_TABLE));

    private final Map<Object, Original> originals = new IdentityHashMap<>();

    private static Map<Object, Object> table(String name) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(TABLES), name)); }

    private static List<Object> trait() throws ReflectiveOperationException { return Objects.requireNonNull(AstralAltar.recipes().get(named(AstralAltar.LEVEL, "TRAIT_CRAFT"))); }

    private static Object named(String owner, String name) throws ReflectiveOperationException {
        for (Object each : AdapterReflect.type(owner).getEnumConstants()) {
            if (((Enum<?>) each).name().equals(name)) { return each; }
        }
        throw new NoSuchFieldException(owner + "." + name);
    }

    private static void forget(Object constellation) throws ReflectiveOperationException {
        List<Object> held = trait();
        for (String name : TABLE_NAMES) {
            Object recipe = table(name).remove(constellation);
            if (recipe != null) { held.remove(recipe); }
        }
    }

    void hold(Object constellation) throws ReflectiveOperationException {
        if (originals.containsKey(constellation)) { return; }
        Original original = new Original(AstralConstellationLists.signature(constellation));
        List<Object> left = new ArrayList<>(trait());
        for (int i = 0; i < TABLE_NAMES.size(); i++) {
            original.recipes[i] = table(TABLE_NAMES.get(i)).get(constellation);
            original.at[i] = original.recipes[i] == null ? -1 : left.indexOf(original.recipes[i]);
            if (original.at[i] >= 0) { left.remove(original.at[i]); }
        }
        originals.put(constellation, original);
    }

    private static void putBack(Object constellation, Original original) throws ReflectiveOperationException {
        List<Object> held = trait();
        for (int i = TABLE_NAMES.size() - 1; i >= 0; i--) {
            Object recipe = original.recipes[i];
            if (recipe == null) { continue; }
            table(TABLE_NAMES.get(i)).put(constellation, recipe);
            if (original.at[i] >= 0) { held.add(Math.min(original.at[i], held.size()), recipe); }
        }
    }

    void drop(Object constellation) throws ReflectiveOperationException {
        forget(constellation);
        AstralAltar.compile();
    }

    void refresh(Object constellation) throws ReflectiveOperationException {
        forget(constellation);
        if (AstralConstellationLists.all().contains(constellation)) {
            List<Object> items = AstralConstellationLists.signature(constellation);
            Original original = originals.get(constellation);
            if (original != null && original.items.equals(items)) {
                putBack(constellation, original);
                originals.remove(constellation);
            }
            else if (!items.isEmpty()) {
                paper(constellation, items);
                if (!AdapterReflect.type(MINOR).isInstance(constellation)) { cape(constellation, items); }
            }
        }
        AstralAltar.compile();
    }

    private static Object builder(String prefix, Object constellation, String item) throws ReflectiveOperationException {
        String simple = ((String) Objects.requireNonNull(AdapterReflect.call(constellation, "getSimpleName"))).toLowerCase(Locale.ROOT);
        return AdapterReflect.invoke(null, AdapterReflect.type(BUILDER), "newShapedRecipe", prefix + simple, AdapterReflect.field(AdapterReflect.type(ITEMS), item));
    }

    private static void part(Object builder, Object ingredient, String... slots) throws ReflectiveOperationException {
        Object array = Array.newInstance(AdapterReflect.type(AstralAltar.SLOT), slots.length);
        for (int i = 0; i < slots.length; i++) { Array.set(array, i, named(AstralAltar.SLOT, slots[i])); }
        AdapterReflect.call(builder, "addPart", ingredient, array);
    }

    private static void finish(Object recipe, List<Object> items, Object inner, String table, Object constellation) throws ReflectiveOperationException {
        Object slots = AstralAltarBuilder.slots(AstralAltar.TRAIT).getEnumConstants();
        AdapterReflect.call(recipe, "setInnerTraitItem", inner, slots);
        for (Object handle : items) { AdapterReflect.call(recipe, "addOuterTraitItem", handle); }
        table(table).put(constellation, recipe);
        AdapterReflect.invoke(null, AdapterReflect.type(AstralAltar.REGISTRY), "registerAltarRecipe", recipe);
    }

    private static void paper(Object constellation, List<Object> items) throws ReflectiveOperationException {
        Object builder = builder("internal/altar/constellationpaper/", constellation, "constellationPaper");
        part(builder, AdapterReflect.call(named(COMPONENT, "PARCHMENT"), "asStack"), "CENTER");
        part(builder, Items.FEATHER, "UPPER_CENTER");
        part(builder, AdapterReflect.invoke(null, AdapterReflect.type(ORES), "getDyeOreDict", EnumDyeColor.BLACK), "LOWER_CENTER");
        part(builder, AdapterReflect.field(AdapterReflect.type(ORES), "ITEM_STARMETAL_DUST"), "LEFT", "RIGHT");
        Object shaped = AdapterReflect.call(builder, "unregisteredAccessibleShapedRecipe");
        Object recipe = AdapterReflect.create(AdapterReflect.type(PAPER), shaped, constellation);
        finish(recipe, items, items.get(0), PAPER_TABLE, constellation);
    }

    private static void cape(Object constellation, List<Object> items) throws ReflectiveOperationException {
        Object builder = builder("internal/cape/att/", constellation, "armorImbuedCape");
        part(builder, AdapterReflect.field(AdapterReflect.type(ITEMS), "armorImbuedCape"), "CENTER");
        part(builder, items.get(0), "UPPER_CENTER", "LEFT", "RIGHT", "LOWER_CENTER");
        Object shaped = AdapterReflect.call(builder, "unregisteredAccessibleShapedRecipe");
        Object recipe = AdapterReflect.create(AdapterReflect.type(CAPE), constellation, shaped);
        finish(recipe, items, AdapterReflect.field(AdapterReflect.type(ORES), "ITEM_STARMETAL_DUST"), CAPE_TABLE, constellation);
    }

    private static final class Original {
        private final List<Object> items;
        private final Object[] recipes = new Object[TABLE_NAMES.size()];
        private final int[] at = new int[TABLE_NAMES.size()];

        private Original(List<Object> items) { this.items = new ArrayList<>(items); }
    }
}
