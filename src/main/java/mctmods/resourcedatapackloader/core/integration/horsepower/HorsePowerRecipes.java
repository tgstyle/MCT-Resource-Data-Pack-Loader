package mctmods.resourcedatapackloader.core.integration.horsepower;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;

public final class HorsePowerRecipes {
    private static final String RECIPES = "se.gory_moon.horsepower.recipes.HPRecipes";
    private static final String CONFIGS = "se.gory_moon.horsepower.Configs";
    private static final String PACKAGE = "se.gory_moon.horsepower.recipes.";
    public static final Object INSTANCE = load(() -> AdapterReflect.invoke(null, AdapterReflect.type(RECIPES), "instance"));
    public static final Map<Object, Object> CHOPPING = map("choppingBlockRecipes");
    public static final Map<Object, Object> GRINDSTONE = map("grindstoneRecipes");
    @SuppressWarnings("unused") public static final Map<Object, Object> MANUAL_CHOPPING = separate("useSeperateChoppingRecipes") ? map("manualChoppingBlockRecipes") : CHOPPING;
    @SuppressWarnings("unused") public static final Map<Object, Object> MANUAL_GRINDSTONE = separate("useSeperateGrindstoneRecipes") ? map("handGrindstoneRecipes") : GRINDSTONE;

    private HorsePowerRecipes() {}

    @SuppressWarnings("unused") public static void addChopping(ItemStack input, ItemStack output, ItemStack secondary, int chance, int time, boolean hand) throws ReflectiveOperationException {
        Object recipe = AdapterReflect.create(AdapterReflect.type(PACKAGE + (hand ? "ManualChoppingBlockRecipe" : "ChoppingBlockRecipe")), input, output, secondary, chance, time);
        AdapterReflect.call(INSTANCE, "addChoppingRecipe", recipe, hand);
    }

    @SuppressWarnings("unused") public static void addGrindstone(ItemStack input, ItemStack output, ItemStack secondary, int chance, int time, boolean hand) throws ReflectiveOperationException {
        Object recipe = AdapterReflect.create(AdapterReflect.type(PACKAGE + (hand ? "HandGrindstoneRecipe" : "GrindstoneRecipe")), input, output, secondary, chance, time);
        AdapterReflect.call(INSTANCE, "addGrindstoneRecipe", recipe, hand);
    }

    private static Map<Object, Object> map(String field) { return load(() -> ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(RECIPES), field).get(INSTANCE))); }

    private static boolean separate(String key) {
        return load(() -> {
            Object recipes = Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(CONFIGS), "recipes"));
            return AdapterReflect.access(recipes.getClass(), key).get(recipes);
        });
    }

    private static <T> T load(Reflected read) {
        try { return ReflectionUtil.cast(read.get()); }
        catch (ReflectiveOperationException ex) { throw new IllegalStateException("HorsePower recipes are not readable: " + ex, ex); }
    }

    private interface Reflected {
        Object get() throws ReflectiveOperationException;
    }
}
